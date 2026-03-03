package com.tutorial.mvitemplate.ui.sample

import com.tutorial.mvitemplate.core.arch.UiState

data class SampleState(
    val counter: Int = 0,
    val isLoading: Boolean = false,
) : UiState
