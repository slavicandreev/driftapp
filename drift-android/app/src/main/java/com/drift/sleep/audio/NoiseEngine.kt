package com.drift.sleep.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack

class NoiseEngine {

    private val sampleRate = 44100
    private val bufferBytes = AudioTrack.getMinBufferSize(
        sampleRate,
        AudioFormat.CHANNEL_OUT_MONO,
        AudioFormat.ENCODING_PCM_FLOAT
    ).coerceAtLeast(4096)
    private val bufferSamples = bufferBytes / 4

    @Volatile private var running = false
    private var audioTrack: AudioTrack? = null
    private var genThread: Thread? = null

    fun start(type: SoundType) {
        stop()
        if (type == SoundType.OFF) return

        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_FLOAT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(bufferBytes)
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build()
        track.play()
        audioTrack = track

        val pink  = PinkNoiseGenerator()
        val brown = BrownNoiseGenerator()
        val rain  = RainNoiseGenerator()

        running = true
        genThread = Thread({
            val buf = FloatArray(bufferSamples)
            while (running) {
                when (type) {
                    SoundType.PINK  -> pink.fillBuffer(buf)
                    SoundType.BROWN -> brown.fillBuffer(buf)
                    SoundType.RAIN  -> rain.fillBuffer(buf)
                    SoundType.OFF   -> {}
                }
                if (running) {
                    audioTrack?.write(buf, 0, buf.size, AudioTrack.WRITE_BLOCKING)
                }
            }
        }, "drift-noise").also {
            it.priority = Thread.NORM_PRIORITY + 2
            it.start()
        }
    }

    fun setVolume(v: Float) {
        audioTrack?.setVolume(v.coerceIn(0f, 1f))
    }

    fun stop() {
        running = false
        // Stop the track first to unblock any pending write() calls
        audioTrack?.let { t ->
            try { t.pause(); t.flush(); t.stop() } catch (_: Exception) {}
        }
        genThread?.join(500)
        genThread = null
        audioTrack?.release()
        audioTrack = null
    }

    fun release() = stop()
}
