package com.tutorial.mvitemplate.ui.sample

import com.tutorial.mvitemplate.core.arch.UiEffect

sealed class SampleEffect : UiEffect {

    data object NotifyCounterIncremented : SampleEffect()
}
