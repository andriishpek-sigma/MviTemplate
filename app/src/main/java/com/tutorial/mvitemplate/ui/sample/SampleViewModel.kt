package com.tutorial.mvitemplate.ui.sample

import androidx.lifecycle.viewModelScope
import com.tutorial.mvitemplate.core.arch.MviViewModel
import kotlin.time.Duration.Companion.seconds
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SampleViewModel : MviViewModel<SampleState, SampleIntent, SampleEffect>(
    initialState = SampleState(),
) {

    private var incrementJob: Job? = null

    override fun reduce(
        state: SampleState,
        intent: SampleIntent,
    ): SampleState = when (intent) {
        SampleIntent.RequestIncrementCounter -> incrementCounter()

        SampleIntent.PerformIncrementCounter -> state.copy(
            counter = state.counter + 1,
            isLoading = false,
        ).also {
            setEffect(SampleEffect.NotifyCounterIncremented)
        }
    }

    private fun incrementCounter(): SampleState {
        if (state.isLoading) {
            return state
        }

        performIncrementCounter()

        return state.copy(
            isLoading = true,
        )
    }

    private fun performIncrementCounter() {
        incrementJob = viewModelScope.launch {
            delay(1.seconds)

            dispatch(SampleIntent.PerformIncrementCounter)
        }
    }
}
