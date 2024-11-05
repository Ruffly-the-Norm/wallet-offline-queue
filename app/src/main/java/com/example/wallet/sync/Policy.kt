package com.example.wallet.sync

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Wallet login: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.85f
    const val LIVENESS = 0.65f
    const val COOLDOWN_SEC = 20
    const val MAX_FAILS = 3
    const val FRAME_GAP_MS = 600L
    const val NOUN = "user"
    const val ID_LABEL = "wallet id"

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
