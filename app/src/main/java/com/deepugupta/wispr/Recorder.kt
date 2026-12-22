/*
 * Wispr by Deepu Gupta
 * Copyright 2026 Deepu Gupta
 * Licensed under the Apache License, Version 2.0 (see LICENSE).
 * SPDX-License-Identifier: Apache-2.0
 */
package com.deepugupta.wispr

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaRecorder
import android.os.Build
import android.os.SystemClock
import java.io.File

/**
 * Mono AAC tuned for speech recognition while blocking internal media/video bleed:
 *  - Requests transient AudioFocus while recording so YouTube, Reels, Spotify, and video players
 *    pause/silence automatically during dictation and resume when you finish or cancel.
 *  - When media is active, switches primary source to VOICE_COMMUNICATION so Android engages
 *    hardware Acoustic Echo Cancellation (AEC) & Noise Suppression against speaker playback;
 *    otherwise uses VOICE_RECOGNITION for cleanest consonant clarity (32 kHz / 64 kbps AAC).
 *  - Falls back cleanly to VOICE_RECOGNITION / MIC if a device rejects the preferred source.
 */
class Recorder(private val ctx: Context) {
    private var mr: MediaRecorder? = null
    private var file: File? = null
    private var t0 = 0L
    private var focusReq: AudioFocusRequest? = null
    private val am: AudioManager? = ctx.getSystemService(Context.AUDIO_SERVICE) as? AudioManager

    val isRecording: Boolean get() = mr != null

    @Suppress("DEPRECATION")
    private fun newRecorder(): MediaRecorder = if (Build.VERSION.SDK_INT >= 31) MediaRecorder(ctx) else MediaRecorder()

    private class Cfg(val source: Int, val rate: Int, val bits: Int)

    private fun configsForCurrentAudio(): List<Cfg> {
        val mediaPlaying = runCatching { am?.isMusicActive == true }.getOrDefault(false)
        return if (mediaPlaying) {
            listOf(
                Cfg(MediaRecorder.AudioSource.VOICE_COMMUNICATION, 16000, 48000),
                Cfg(MediaRecorder.AudioSource.VOICE_COMMUNICATION, 32000, 64000),
                Cfg(MediaRecorder.AudioSource.VOICE_RECOGNITION, 32000, 64000),
                Cfg(MediaRecorder.AudioSource.MIC, 16000, 32000)
            )
        } else {
            listOf(
                Cfg(MediaRecorder.AudioSource.VOICE_RECOGNITION, 32000, 64000),
                Cfg(MediaRecorder.AudioSource.VOICE_COMMUNICATION, 16000, 48000),
                Cfg(MediaRecorder.AudioSource.MIC, 32000, 64000),
                Cfg(MediaRecorder.AudioSource.MIC, 16000, 32000)
            )
        }
    }

    private fun requestFocus() {
        val m = am ?: return
        runCatching {
            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_VOICE_COMMUNICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
            val req = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE)
                .setAudioAttributes(attrs)
                .setAcceptsDelayedFocusGain(false)
                .setOnAudioFocusChangeListener { }
                .build()
            focusReq = req
            m.requestAudioFocus(req)
        }
    }

    private fun abandonFocus() {
        val m = am ?: return
        val req = focusReq ?: return
        focusReq = null
        runCatching { m.abandonAudioFocusRequest(req) }
    }

    @Synchronized
    fun start(): Boolean {
        if (mr != null) return true
        val cfgs = configsForCurrentAudio()
        requestFocus()
        for (c in cfgs) if (tryStart(c)) return true
        abandonFocus()
        return false
    }

    private fun tryStart(c: Cfg): Boolean {
        val f = File(ctx.cacheDir, "rec_${System.currentTimeMillis()}.m4a")
        val r = newRecorder()
        return try {
            r.setAudioSource(c.source)
            r.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            r.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            r.setAudioChannels(1)
            r.setAudioSamplingRate(c.rate)
            r.setAudioEncodingBitRate(c.bits)
            r.setOutputFile(f.absolutePath)
            r.prepare()
            r.start()
            mr = r
            file = f
            t0 = SystemClock.elapsedRealtime()
            true
        } catch (e: Exception) {
            runCatching { r.release() }
            f.delete()
            false
        }
    }

    fun level(): Float {
        val r = mr ?: return 0f
        return try { r.maxAmplitude / 32767f } catch (e: Exception) { 0f }
    }

    @Synchronized
    fun stop(): File? {
        val r = mr ?: run { abandonFocus(); return null }
        mr = null
        val dur = SystemClock.elapsedRealtime() - t0
        val ok = try { r.stop(); true } catch (e: Exception) { false }
        runCatching { r.release() }
        abandonFocus()
        val f = file
        file = null
        if (!ok || dur < 700 || f == null || f.length() < 1200) {
            f?.delete()
            return null
        }
        return f
    }

    @Synchronized
    fun cancel() {
        val r = mr ?: run { abandonFocus(); return }
        mr = null
        runCatching { r.stop() }
        runCatching { r.release() }
        abandonFocus()
        file?.delete()
        file = null
    }
}
