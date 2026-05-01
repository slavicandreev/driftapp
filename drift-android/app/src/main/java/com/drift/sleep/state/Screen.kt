package com.drift.sleep.state

sealed class Screen {
    object Intro   : Screen()
    object Drift   : Screen()
    object Shuffle : Screen()
    object Breath  : Screen()
    object Body    : Screen()
    object Info    : Screen()
}
