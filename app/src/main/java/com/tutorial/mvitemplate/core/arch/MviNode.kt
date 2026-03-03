package com.tutorial.mvitemplate.core.arch

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * A base reusable node implementation for MVI design pattern.
 *
 * @see Store
 * @see MviStoreDelegate
 */
abstract class MviNode<State : UiState, Intent : UiIntent, Effect : UiEffect>(
    coroutineScope: CoroutineScope,
    initialState: State,
) : Store<State, Intent, Effect>,
    Reducer<State, Intent> {

    protected val state
        get() = delegate.state

    private val delegate = MviStoreDelegate<State, Intent, Effect>(
        coroutineScope = coroutineScope,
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
