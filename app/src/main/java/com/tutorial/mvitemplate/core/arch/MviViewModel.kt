package com.tutorial.mvitemplate.core.arch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * A base [ViewModel] implementation for MVI design pattern.
 *
 * @see Store
 * @see MviStoreDelegate
 */
abstract class MviViewModel<State : UiState, Intent : UiIntent, Effect : UiEffect>(
    initialState: State,
) : ViewModel(),
    Store<State, Intent, Effect>,
    Reducer<State, Intent> {

    protected val state
        get() = delegate.state

    private val delegate = MviStoreDelegate<State, Intent, Effect>(
        coroutineScope = viewModelScope,
        reducer = this,
        initialState = initialState,
    )

    override fun observeState(): StateFlow<State> = delegate.observeState()

    override fun receiveEffects(): Flow<Effect> = delegate.receiveEffects()

    override fun dispatch(intent: Intent) = delegate.dispatch(intent)

    protected inline fun setEffect(build: () -> Effect) {
        setEffect(build())
    }

    protected fun setEffect(effect: Effect) = delegate.setEffect(effect)
}
