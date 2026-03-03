package com.tutorial.mvitemplate.core.arch

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState

/**
 * Observes one-time effects from the store and handles them in your UI.
 *
 * Use this to respond to side effects like showing toasts, navigating to another screen,
 * or displaying dialogs. Each effect is delivered exactly once and won't be re-triggered
 * on recomposition.
 *
 * Example:
 * ```
 * store.ConsumeEffects { effect ->
 *     when (effect) {
 *         is LoginEffect.ShowError -> showToast(effect.message)
 *         is LoginEffect.NavigateToHome -> navController.navigate("home")
 *     }
 * }
 * ```
 *
 * @param block Called for each effect produced by the store. Handle the effect here.
 */
@SuppressLint("ComposeUnstableReceiver")
@Composable
fun <Effect : UiEffect> Store<*, *, Effect>.ConsumeEffects(
    block: (effect: Effect) -> Unit,
) {
    val currentBlock by rememberUpdatedState(block)

    LaunchedEffect(this) {
        receiveEffects().collect {
            currentBlock(it)
        }
    }
}
