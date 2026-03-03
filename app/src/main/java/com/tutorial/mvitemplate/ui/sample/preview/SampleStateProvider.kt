package com.tutorial.mvitemplate.ui.sample.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.tutorial.mvitemplate.ui.sample.SampleState

class SampleStateProvider : PreviewParameterProvider<SampleState> {

    companion object {

        fun default() = SampleState()

        fun loading() = SampleState(
            counter = 3,
            isLoading = true,
        )
    }

    override val values: Sequence<SampleState> = sequenceOf(
        default(),
        loading(),
    )
}
