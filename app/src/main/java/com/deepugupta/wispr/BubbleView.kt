/*
 * Wispr by Deepu Gupta
 * Copyright 2026 Deepu Gupta
 * Licensed under the Apache License, Version 2.0 (see LICENSE).
 * SPDX-License-Identifier: Apache-2.0
 */
package com.deepugupta.wispr

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.os.SystemClock
import android.view.View
import android.view.animation.DecelerateInterpolator
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/**
 * Compact, sleek floating bubble & recording pill (Wispr orange-on-dark palette):
 *  - Idle: refined 48dp dark-glass orange orb.
 *  - Recording: compact 164x40dp dark pill [X] [11-bar waveform] [✓].
 *  - Writing: subtle orbiting amber arc around the compact orb.
 */
class BubbleView(ctx: Context) : View(ctx) {

    enum class Mode { IDLE, REC, WORK, RETRY, PASTE }
    enum class Zone { ORB, CANCEL, WAVE, DONE }

    private val dp = resources.displayMetrics.density
    private fun d(v: Float) = v * dp

    var mode: Mode = Mode.IDLE
        private set
    private var expanded = false
    private var reveal = 1f
    private var revealAnim: ValueAnimator? = null
    private var phase = 0f
    private var lastT = 0L
    private var level = 0f
    private val barCount = 11
    private val barHeights = FloatArray(barCount)

    // Sleek, compact dimensions (does not cover the app's input bar)
    private val orbBox get() = d(48f)
    private val pillW get() = d(164f)
    private val pillH get() = d(40f)

    private val glow = Paint(Paint.ANTI_ALIAS_FLAG)
    private val body = Paint(Paint.ANTI_ALIAS_FLAG)
    private val rim = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val dot = Paint(Paint.ANTI_ALIAS_FLAG)
    private val line = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND }
    private val arc = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND }
    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE; strokeCap = Paint.Cap.ROUND; strokeJoin = Paint.Join.ROUND }
    private val bar = Paint(Paint.ANTI_ALIAS_FLAG)
    private val path = Path()
    private val rect = RectF()
    private var shaderKey = ""

    private val retryIcon = ctx.getDrawable(R.drawable.ic_b_retry)?.mutate()?.apply { setTint(Color.WHITE) }
    private val pasteIcon = ctx.getDrawable(R.drawable.ic_b_paste)?.mutate()?.apply { setTint(Color.WHITE) }

    init {
        contentDescription = "Start FlowVoice dictation"
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        lastT = 0L
        invalidate()
    }

    fun setMode(m: Mode) {
        if (m == mode) return
        val wasExpanded = expanded
        mode = m
        expanded = m == Mode.REC
        if (m == Mode.REC) {
            barHeights.fill(0f)
            level = 0f
            noiseFloorDB = -55f
            peakCeilingDB = -37f
        }
        contentDescription = when (m) {
            Mode.IDLE -> "Start FlowVoice dictation"
            Mode.REC -> "Listening. Tap the tick to type it, or the cross to cancel"
            Mode.WORK -> "Writing"
            Mode.RETRY -> "Retry dictation"
            Mode.PASTE -> "Paste text"
        }
        if (wasExpanded != expanded) {
            requestLayout()
            revealAnim?.cancel()
            reveal = 0f
            revealAnim = ValueAnimator.ofFloat(0f, 1f).apply {
                duration = 200
                interpolator = DecelerateInterpolator(1.8f)
                addUpdateListener { reveal = it.animatedValue as Float; invalidate() }
                start()
            }
        }
        invalidate()
    }

    // Adaptive audio level normalizer: adaptive noise-floor & peak-ceiling in dB
    private var noiseFloorDB = -55f
    private var peakCeilingDB = -37f

    /** Raw mic amplitude 0..1, fed ~every 50 ms while recording. */
    fun pushLevel(raw: Float) {
        val rms = max(raw, 0.00001f)
        val levelDB = 20f * kotlin.math.log10(rms)
        val ceilingLimited = min(levelDB, peakCeilingDB - 18f)
        if (ceilingLimited <= noiseFloorDB) {
            noiseFloorDB += (ceilingLimited - noiseFloorDB) * 0.12f
        } else if (ceilingLimited <= noiseFloorDB + 4f) {
            noiseFloorDB += (ceilingLimited - noiseFloorDB) * 0.02f
        }
        val minCeiling = noiseFloorDB + 18f
        peakCeilingDB = if (levelDB >= peakCeilingDB) {
            peakCeilingDB + (levelDB - peakCeilingDB) * 0.55f
        } else {
            peakCeilingDB + (max(levelDB, minCeiling) - peakCeilingDB) * 0.04f
        }
        peakCeilingDB = max(peakCeilingDB, minCeiling)
        val dynamicSpan = max((peakCeilingDB + 8f) - noiseFloorDB, 26f)
        var norm = ((levelDB - noiseFloorDB) / dynamicSpan).coerceIn(0f, 1f)
        val activeSpeech = levelDB >= noiseFloorDB + 3f
        if (norm < 0.06f && !activeSpeech) norm = 0f
        else if (activeSpeech) norm = max(norm, 0.12f)
        val blend = if (norm > level) 0.45f else 0.12f
        level += (norm - level) * blend
    }

    fun zoneAt(x: Float): Zone {
        if (!expanded) return Zone.ORB
        val hitW = pillH + d(4f)
        return when {
            x < hitW -> Zone.CANCEL
            x > width - hitW -> Zone.DONE
            else -> Zone.WAVE
        }
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        if (expanded) setMeasuredDimension(pillW.toInt(), pillH.toInt())
        else setMeasuredDimension(orbBox.toInt(), orbBox.toInt())
    }

    override fun onDraw(canvas: Canvas) {
        val now = SystemClock.uptimeMillis()
        val dt = if (lastT == 0L) 0f else min(0.08f, (now - lastT) / 1000f)
        lastT = now
        val speed = when (mode) { Mode.REC -> 1.0f; Mode.WORK -> 5.0f; else -> 1.0f }
        phase = ((phase + dt * speed) % (2f * PI.toFloat() * 1000f))

        if (expanded) drawPill(canvas, dt) else drawOrbBox(canvas)

        if (isAttachedToWindow && visibility == VISIBLE) {
            if (mode == Mode.IDLE || mode == Mode.RETRY || mode == Mode.PASTE) postInvalidateDelayed(42) else postInvalidateOnAnimation()
        }
    }

    private fun drawOrbBox(c: Canvas) {
        val cx = width / 2f
        val cy = height / 2f
        val a = if (reveal < 1f) reveal else 1f
        val r = d(18f) * (0.94f + 0.06f * a)
        val amp = when (mode) { Mode.WORK -> 1.2f; else -> 0.9f }
        drawOrb(c, cx, cy, r, amp, a)
        if (mode == Mode.WORK) {
            arc.strokeWidth = d(2.0f)
            arc.color = 0xFFFF4B4B.toInt()
            arc.alpha = (240 * a).toInt()
            val start = (phase * 57.3f * 1.6f) % 360f
            rect.set(cx - r - d(2.5f), cy - r - d(2.5f), cx + r + d(2.5f), cy + r + d(2.5f))
            c.drawArc(rect, start, 85f, false, arc)
        }
        val icon = when (mode) { Mode.RETRY -> retryIcon; Mode.PASTE -> pasteIcon; else -> null }
        if (icon != null) {
            val br = d(8f)
            val bx = cx + r * 0.72f
            val by = cy + r * 0.72f
            fill.shader = null
            fill.color = if (mode == Mode.RETRY) 0xFFB91C1C.toInt() else 0xFFDC2626.toInt()
            c.drawCircle(bx, by, br, fill)
            stroke.shader = null; stroke.color = 0xFF1A0404.toInt(); stroke.strokeWidth = d(1.2f)
            c.drawCircle(bx, by, br, stroke)
            val s = d(5.5f)
            icon.setBounds((bx - s).toInt(), (by - s).toInt(), (bx + s).toInt(), (by + s).toInt())
            icon.draw(c)
        }
    }

    private fun drawOrb(c: Canvas, cx: Float, cy: Float, r: Float, amp: Float, alpha: Float) {
        val rotSpeed = if (mode == Mode.WORK) 60f else 18f
        val rotDeg = (phase * rotSpeed) % 360f
        SharinganIcon.draw(c, cx, cy, r, rotDeg, alpha)
    }

    /**
     * Compact waveform bar amplitude model:
     * Flat calm dots when silent; smooth traveling wave + shimmer when speaking.
     */
    private fun waveBarAmplitude(rawLevel: Float, multiplier: Float, index: Int, pulseTime: Double): Float {
        val lvl = if (rawLevel.isFinite()) max(rawLevel, 0f) else 0f
        val base = min(lvl * multiplier, 1f)
        val travelingWave = (0.5 + 0.5 * sin(pulseTime * 6.2 - index * 0.78)).toFloat()
        val shimmer = (0.5 + 0.5 * sin(pulseTime * 3.1 + index * 0.5)).toFloat()
        val pulse = travelingWave * 0.22f + shimmer * 0.06f
        val saturationRelief = base * (0.74f + pulse)
        val activity = min(lvl / 0.10f, 1f)
        val quietPulse = (1f - base) * (0.04f + pulse * 0.28f) * activity
        return min(saturationRelief + quietPulse, 1f)
    }

    private fun drawPill(c: Canvas, dt: Float) {
        val w = width.toFloat()
        val h = height.toFloat()
        val t = reveal
        val cw = h + (w - h) * t
        val left = (w - cw) / 2f
        val rad = h / 2f
        rect.set(left + d(1f), d(1f), left + cw - d(1f), h - d(1f))
        fill.shader = null
        fill.color = 0xF512080A.toInt()
        c.drawRoundRect(rect, rad, rad, fill)
        stroke.shader = null
        stroke.color = 0xFFE50914.toInt(); stroke.alpha = 128; stroke.strokeWidth = d(1.0f)
        c.drawRoundRect(rect, rad, rad, stroke)
        if (t < 0.35f) return
        val ca = ((t - 0.35f) / 0.65f).coerceIn(0f, 1f)

        // Compact X (cancel)
        val bR = d(13.5f)
        val xL = left + d(5.5f) + bR
        val cy = h / 2f
        fill.color = 0xFF26191B.toInt(); fill.alpha = (255 * ca).toInt()
        c.drawCircle(xL, cy, bR, fill)
        stroke.color = Color.WHITE; stroke.alpha = (225 * ca).toInt(); stroke.strokeWidth = d(1.8f)
        val s = d(4.4f)
        c.drawLine(xL - s, cy - s, xL + s, cy + s, stroke)
        c.drawLine(xL + s, cy - s, xL - s, cy + s, stroke)

        // Compact ✓ (done)
        val xR = left + cw - d(5.5f) - bR
        fill.shader = LinearGradient(xR, cy - bR, xR, cy + bR, 0xFFFF3B4A.toInt(), 0xFFB91C1C.toInt(), Shader.TileMode.CLAMP)
        fill.alpha = (255 * ca).toInt()
        c.drawCircle(xR, cy, bR, fill)
        fill.shader = null
        stroke.color = Color.WHITE; stroke.alpha = (255 * ca).toInt(); stroke.strokeWidth = d(2.0f)
        path.reset()
        path.moveTo(xR - d(4.8f), cy + d(0.4f))
        path.lineTo(xR - d(1.4f), cy + d(3.8f))
        path.lineTo(xR + d(5.2f), cy - d(3.4f))
        c.drawPath(path, stroke)

        // Sleek 11-bar waveform in Wispr orange palette
        val wl = xL + bR + d(8f)
        val wr = xR - bR - d(8f)
        val gap = (wr - wl) / barCount
        val bw = max(d(2.0f), gap * 0.44f)
        val maxH = h * 0.56f
        val minH = d(3.0f)
        val pulseTime = SystemClock.uptimeMillis() / 1000.0
        val smooth = 1f - kotlin.math.exp(-dt * 18f)

        bar.shader = LinearGradient(0f, cy - maxH / 2f, 0f, cy + maxH / 2f,
            intArrayOf(0xFFFFD0D4.toInt(), 0xFFFF2A3A.toInt(), 0xFFB91C1C.toInt()), null, Shader.TileMode.CLAMP)
        bar.alpha = (255 * ca).toInt()
        for (i in 0 until barCount) {
            val env = 0.45f + 0.55f * sin(PI.toFloat() * (i + 0.5f) / barCount)
            val target = waveBarAmplitude(level, env * 1.15f, i, pulseTime)
            barHeights[i] += (target - barHeights[i]) * smooth
            val bh = minH + (maxH - minH) * barHeights[i].coerceIn(0f, 1f)
            val x = wl + gap * i + (gap - bw) / 2f
            rect.set(x, cy - bh / 2f, x + bw, cy + bh / 2f)
            c.drawRoundRect(rect, bw / 2f, bw / 2f, bar)
        }
        bar.shader = null
    }

    override fun onDetachedFromWindow() {
        revealAnim?.cancel()
        lastT = 0L
        super.onDetachedFromWindow()
    }
}
