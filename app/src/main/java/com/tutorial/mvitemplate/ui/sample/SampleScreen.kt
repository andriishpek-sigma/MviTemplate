package com.tutorial.mvitemplate.ui.sample

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import com.tutorial.mvitemplate.core.arch.ConsumeEffects
import com.tutorial.mvitemplate.ui.sample.ui.SampleScreenContent

@Composable
fun SampleScreen(
    modifier: Modifier = Modifier,
) {
    val viewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current) {
        "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
    }

    val viewModel = remember {
        ViewModelProvider(viewModelStoreOwner)[SampleViewModel::class.java]
    }

    val context = LocalContext.current

    viewModel.ConsumeEffects { effect ->
        when (effect) {
            is SampleEffect.NotifyCounterIncremented -> {
                Toast.makeText(context, "Counter incremented!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    val state by viewModel.observeState().collectAsStateWithLifecycle()

    SampleScreenContent(
        modifier = modifier,
        state = state,
        dispatch = viewModel::dispatch,
    )
}
