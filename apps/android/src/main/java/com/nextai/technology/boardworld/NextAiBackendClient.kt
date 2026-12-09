package com.nextai.technology.boardworld

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

object NextAiBackendClient {
    private const val BASE_URL = "http://127.0.0.1:4590"

    suspend fun postMatchTelemetry(
        gameId: String,
        mode: String,
        difficulty: Int,
        outcome: String,
        durationSec: Int
    ): Boolean = withContext(Dispatchers.IO) {
        try {
            val url = URL("$BASE_URL/api/v1/telemetry/session")
            val conn = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = 1200
                readTimeout = 1200
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=utf-8")
            }
            val jsonPayload = """
                {
                    "game_id": "$gameId",
                    "mode": "$mode",
                    "difficulty": $difficulty,
                    "outcome": "$outcome",
                    "duration_sec": $durationSec,
                    "country_iso": "VN"
                }
            """.trimIndent()

            OutputStreamWriter(conn.outputStream).use { it.write(jsonPayload) }
            conn.responseCode in 200..299
        } catch (_: Exception) {
            false
        }
    }
}
