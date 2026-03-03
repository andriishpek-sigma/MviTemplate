package com.tutorial.mvitemplate.core.arch

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

/**
 * A [Store] implementation delegate to be used in final MVI entities (e.g. view model).
 *
 * @param coroutineScope coroutine scope of this store to process intents and effects
 * @param reducer [Reducer] to update [State]
 * @param initialState initial ui state populated for [observeState]
 */
internal class MviStoreDelegate<State : UiState, Intent : UiIntent, Effect : UiEffect>(
    private val coroutineScope: CoroutineScope,
    private val reducer: Reducer<State, Intent>,
    initialState: State,
) : Store<State, Intent, Effect> {

    val state
        get() = stateFlow.value

    private val stateFlow = MutableStateFlow(initialState)

    private val effectChannel = Channel<Effect>()

    private val intentFlow = MutableSharedFlow<Intent>()

    init {
        observeIntents()
    }

    override fun observeState(): StateFlow<State> {
        return stateFlow.asStateFlow()
    }

    override fun receiveEffects(): Flow<Effect> {
        return effectChannel.receiveAsFlow()
    }

    override fun dispatch(intent: Intent) {
        coroutineScope.launch {
            intentFlow.emit(intent)
        }
    }

    fun setEffect(effect: Effect) {
        coroutineScope.launch { effectChannel.send(effect) }
    }

    private fun observeIntents() {
        coroutineScope.launch {
            intentFlow.collect { intent ->
                val newState = reducer.reduce(state, intent)
                stateFlow.value = newState
            }
        }
    }
}
