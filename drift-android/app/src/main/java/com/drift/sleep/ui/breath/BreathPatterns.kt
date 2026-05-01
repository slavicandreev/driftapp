package com.drift.sleep.ui.breath

enum class Phase { INHALE, HOLD, EXHALE }

data class BreathStep(val phase: Phase, val text: String, val durationMs: Long)

typealias BreathPattern = List<BreathStep>

object BreathPatterns {
    val Resonance: BreathPattern = listOf(
        BreathStep(Phase.INHALE, "in",  5000),
        BreathStep(Phase.EXHALE, "out", 5000)
    )
    val Pattern478: BreathPattern = listOf(
        BreathStep(Phase.INHALE, "in",   4000),
        BreathStep(Phase.HOLD,   "hold", 7000),
        BreathStep(Phase.EXHALE, "out",  8000)
    )
    val Box: BreathPattern = listOf(
        BreathStep(Phase.INHALE, "in",   4000),
        BreathStep(Phase.HOLD,   "hold", 4000),
        BreathStep(Phase.EXHALE, "out",  4000),
        BreathStep(Phase.HOLD,   "hold", 4000)
    )
}
