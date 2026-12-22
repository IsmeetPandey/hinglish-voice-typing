/*
 * FlowVoice (based on Wispr by Deepu Gupta)
 * Copyright 2026 Deepu Gupta (original Wispr).
 * Licensed under the Apache License, Version 2.0 (see LICENSE).
 * SPDX-License-Identifier: Apache-2.0
 */
package com.deepugupta.wispr

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader

/**
 * Draws a crisp, scalable Itachi Mangekyou Sharingan eye on Canvas
 * (glowing crimson halo, deep-black outer ring, radial crimson iris,
 * 3 sweeping curved black pinwheel blades, crimson pupil dot, and subtle glass highlight).
 */
object SharinganIcon {
    private val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val irisPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val blackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.BLACK }
    private val pupilPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0xFFFF2424.toInt() }
    private val rimPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.BLACK
    }
    private val outerGlowRim = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = 0xFFFF2424.toInt()
    }
    private val innerRing = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = 0x99000000.toInt()
    }
    private val highlightPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
    }
    private val bladePath = Path()
    private val oval = RectF()
    private var lastKey = ""

    fun draw(c: Canvas, cx: Float, cy: Float, r: Float, rotationDeg: Float, alpha: Float = 1f) {
        val a255 = (255f * alpha).toInt().coerceIn(0, 255)
        val key = "$cx|$cy|$r"
        if (key != lastKey) {
            lastKey = key
            glowPaint.shader = RadialGradient(
                cx, cy, r * 1.28f,
                intArrayOf(0x00E00000, 0x00E00000, 0x99E50914.toInt(), 0x33FF1E1E, 0x00FF1E1E),
                floatArrayOf(0f, 0.70f, 0.80f, 0.90f, 1f),
                Shader.TileMode.CLAMP
            )
            irisPaint.shader = RadialGradient(
                cx, cy, r,
                intArrayOf(0xFFFF1F1F.toInt(), 0xFFD10000.toInt(), 0xFF8C0000.toInt(), 0xFF2B0000.toInt()),
                floatArrayOf(0f, 0.48f, 0.82f, 1f),
                Shader.TileMode.CLAMP
            )
        }

        // Soft crimson aura halo
        glowPaint.alpha = a255
        c.drawCircle(cx, cy, r * 1.28f, glowPaint)

        // Crimson radial iris body
        irisPaint.alpha = a255
        c.drawCircle(cx, cy, r, irisPaint)

        // Rotating Itachi 3-blade Mangekyou pattern clipped inside the iris
        c.save()
        bladePath.reset()
        bladePath.addCircle(cx, cy, r * 0.97f, Path.Direction.CW)
        c.clipPath(bladePath)
        c.rotate(rotationDeg, cx, cy)

        // Iconic 3 sleek curved black blades (Itachi Mangekyou pinwheel)
        blackPaint.alpha = a255
        for (i in 0 until 3) {
            c.save()
            c.rotate(i * 120f, cx, cy)
            bladePath.reset()
            bladePath.moveTo(cx - r * 0.10f, cy - r * 0.16f)
            bladePath.cubicTo(
                cx + r * 0.20f, cy - r * 0.42f,
                cx + r * 0.58f, cy - r * 0.66f,
                cx + r * 0.94f, cy - r * 0.30f
            )
            bladePath.cubicTo(
                cx + r * 0.66f, cy - r * 0.30f,
                cx + r * 0.36f, cy - r * 0.14f,
                cx + r * 0.16f, cy + r * 0.10f
            )
            bladePath.close()
            c.drawPath(bladePath, blackPaint)
            c.restore()
        }

        // Solid dark central core + crisp crimson pupil dot
        c.drawCircle(cx, cy, r * 0.24f, blackPaint)
        pupilPaint.alpha = a255
        c.drawCircle(cx, cy, r * 0.09f, pupilPaint)
        c.restore()

        // Glossy top-left eye specular reflection so it pops over light or dark keyboards
        highlightPaint.alpha = (72 * alpha).toInt().coerceIn(0, 255)
        oval.set(cx - r * 0.50f, cy - r * 0.53f, cx - r * 0.18f, cy - r * 0.35f)
        c.save()
        c.rotate(-35f, oval.centerX(), oval.centerY())
        c.drawOval(oval, highlightPaint)
        c.restore()

        // Crisp black limbal ring + thin crimson outer highlight
        rimPaint.strokeWidth = r * 0.10f
        rimPaint.alpha = a255
        c.drawCircle(cx, cy, r * 0.95f, rimPaint)

        outerGlowRim.strokeWidth = r * 0.035f
        outerGlowRim.alpha = (170 * alpha).toInt().coerceIn(0, 255)
        c.drawCircle(cx, cy, r * 1.00f, outerGlowRim)
    }
}
