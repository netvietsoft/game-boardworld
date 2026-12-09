package com.nextai.technology.boardworld

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.concurrent.thread
import kotlin.math.sin

object NextAiAudioSynthesizer {
    var isMuted: Boolean = false

    private fun synthesizeTone(frequencyHz: Double, durationMs: Int, volume: Float = 0.5f) {
        if (isMuted) return
        thread(start = true, isDaemon = true) {
            try {
                val sampleRate = 44100
                val numSamples = (sampleRate * (durationMs / 1000.0)).toInt()
                val buffer = ShortArray(numSamples)
                for (i in 0 until numSamples) {
                    val angle = 2.0 * Math.PI * i / (sampleRate / frequencyHz)
                    val envelope = when {
                        i < numSamples * 0.1 -> i / (numSamples * 0.1)
                        i > numSamples * 0.8 -> (numSamples - i) / (numSamples * 0.2)
                        else -> 1.0
                    }
                    buffer[i] = (sin(angle) * 32767 * volume * envelope).toInt().toShort()
                }

                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_GAME)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(buffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(buffer, 0, buffer.size)
                track.play()
                Thread.sleep(durationMs.toLong() + 20)
                track.release()
            } catch (_: Exception) {
            }
        }
    }

    fun playClick() = synthesizeTone(880.0, 45, 0.4f)
    fun playMove() = synthesizeTone(520.0, 60, 0.45f)
    fun playHint() = synthesizeTone(1100.0, 90, 0.5f)
    fun playWin() {
        synthesizeTone(659.25, 80, 0.5f)
        synthesizeTone(880.0, 140, 0.6f)
    }
    fun playLose() {
        synthesizeTone(329.63, 100, 0.5f)
        synthesizeTone(220.0, 160, 0.5f)
    }
}
