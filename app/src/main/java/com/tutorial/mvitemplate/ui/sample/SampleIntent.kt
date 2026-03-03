package com.tutorial.mvitemplate.ui.sample

import com.tutorial.mvitemplate.core.arch.UiIntent

sealed class SampleIntent : UiIntent {

    data object RequestIncrementCounter : SampleIntent()

    data object PerformIncrementCounter : SampleIntent()
}