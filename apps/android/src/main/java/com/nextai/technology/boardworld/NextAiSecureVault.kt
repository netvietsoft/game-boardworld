package com.nextai.technology.boardworld

import java.security.MessageDigest

object NextAiSecureVault {
    private const val HMAC_SALT = "nextai-boardworld-2026-vault-salt"

    fun calculateNewElo(currentElo: Int, difficulty: Int, outcome: String): Int {
        val delta = when (outcome) {
            "WIN" -> 10 + (difficulty * 5)
            "LOSS" -> -(12 - (difficulty * 2)).coerceAtLeast(3)
            else -> 4
        }
        return (currentElo + delta).coerceIn(800, 2600)
    }

    fun signTokenState(deviceId: String, tokens: number): String {
        val raw = "$deviceId:$tokens:$HMAC_SALT"
        val bytes = MessageDigest.getInstance("SHA-256").digest(raw.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
typealias number = Int
