package com.drift.sleep.ui.body

data class BodyStep(val text: String, val durationMs: Long)

val bodyScript = listOf(
    BodyStep("find a comfortable position.\nlet your eyes close.", 6000),
    BodyStep("start with your feet.\ncurl your toes tightly.\nhold.", 5000),
    BodyStep("release.\nfeel the warmth spread through your feet.", 6000),
    BodyStep("now your calves.\ntense the muscles.\nhold.", 5000),
    BodyStep("let go.\nnotice the difference.", 6000),
    BodyStep("your thighs.\nsqueeze them together.\nhold.", 5000),
    BodyStep("release.\nfeel them sink into the surface below.", 6000),
    BodyStep("clench your hands into fists.\nhold.", 5000),
    BodyStep("open your hands.\nlet your fingers fall open.", 6000),
    BodyStep("bend your arms,\ntense your biceps.\nhold.", 5000),
    BodyStep("release.\narms heavy.", 6000),
    BodyStep("pull your shoulders up toward your ears.\nhold.", 5000),
    BodyStep("drop them.\nfeel the weight fall away.", 6000),
    BodyStep("press your head back gently.\ntense your neck.\nhold.", 5000),
    BodyStep("release.\nyour neck is long and loose.", 6000),
    BodyStep("clench your jaw.\npress your tongue to the roof of your mouth.\nhold.", 5000),
    BodyStep("let your jaw drop slightly.\nyour lips barely touching.", 6000),
    BodyStep("squeeze your eyes shut.\nwrinkle your forehead.\nhold.", 5000),
    BodyStep("let your face go completely smooth.\neverything soft.\neverything still.", 12000)
)
