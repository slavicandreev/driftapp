package com.drift.sleep.audio

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

class BiquadLowpass(sampleRate: Int, cutoffHz: Float) {
    private val b0: Double
    private val b1: Double
    private val b2: Double
    private val a1: Double
    private val a2: Double
    private var x1 = 0.0
    private var x2 = 0.0
    private var y1 = 0.0
    private var y2 = 0.0

    init {
        val w0 = 2.0 * PI * cutoffHz / sampleRate
        val cosW0 = cos(w0)
        val sinW0 = sin(w0)
        val q = 0.7071067811865476
        val alpha = sinW0 / (2.0 * q)
        val a0inv = 1.0 / (1.0 + alpha)
        b0 = ((1.0 - cosW0) / 2.0) * a0inv
        b1 = (1.0 - cosW0) * a0inv
        b2 = b0
        a1 = (-2.0 * cosW0) * a0inv
        a2 = (1.0 - alpha) * a0inv
    }

    fun process(x: Float): Float {
        val xd = x.toDouble()
        val y = b0 * xd + b1 * x1 + b2 * x2 - a1 * y1 - a2 * y2
        x2 = x1; x1 = xd
        y2 = y1; y1 = y
        return y.toFloat()
    }
}

class PinkNoiseGenerator {
    private var b0 = 0.0; private var b1 = 0.0; private var b2 = 0.0
    private var b3 = 0.0; private var b4 = 0.0; private var b5 = 0.0; private var b6 = 0.0

    fun fillBuffer(buf: FloatArray) {
        for (i in buf.indices) {
            val white = Random.nextFloat() * 2f - 1f
            b0 = 0.99886 * b0 + white * 0.0555179
            b1 = 0.99332 * b1 + white * 0.0750759
            b2 = 0.96900 * b2 + white * 0.1538520
            b3 = 0.86650 * b3 + white * 0.3104856
            b4 = 0.55000 * b4 + white * 0.5329522
            b5 = -0.7616 * b5 - white * 0.0168980
            val pink = b0 + b1 + b2 + b3 + b4 + b5 + b6 + white * 0.5362
            b6 = white * 0.115926
            buf[i] = (pink * 0.11f).toFloat().coerceIn(-1f, 1f)
        }
    }
}

class BrownNoiseGenerator {
    private var lastOut = 0.0
    private val lpf = BiquadLowpass(44100, 800f)

    fun fillBuffer(buf: FloatArray) {
        for (i in buf.indices) {
            val white = Random.nextFloat() * 2f - 1f
            lastOut = (lastOut + 0.02 * white) * 0.999
            val brown = (lastOut * 3.5).toFloat().coerceIn(-1f, 1f)
            buf[i] = lpf.process(brown)
        }
    }
}

class RainNoiseGenerator {
    private val pinkGen = PinkNoiseGenerator()
    private val lpf = BiquadLowpass(44100, 2000f)

    fun fillBuffer(buf: FloatArray) {
        pinkGen.fillBuffer(buf)
        for (i in buf.indices) {
            var sample = buf[i] * 0.7f
            if (Random.nextFloat() < 0.0008f) {
                sample += (Random.nextFloat() * 2f - 1f) * 0.4f
            }
            buf[i] = lpf.process(sample).coerceIn(-1f, 1f)
        }
    }
}
