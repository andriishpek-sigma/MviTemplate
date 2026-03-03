package com.tutorial.mvitemplate.ui.sample.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import com.tutorial.mvitemplate.ui.sample.SampleIntent
import com.tutorial.mvitemplate.ui.sample.SampleState
import com.tutorial.mvitemplate.ui.sample.preview.SampleStateProvider

@Composable
fun SampleScreenContent(
    state: SampleState,
    dispatch: (SampleIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CounterText(
            counter = state.counter,
        )

        IncrementButtonOrLoader(
            isLoading = state.isLoading,
            onIncrement = { dispatch(SampleIntent.RequestIncrementCounter) },
        )
    }
}

@Composable
private fun CounterText(
    counter: Int,
    modifier: Modifier = Modifier,
) {
    Text(
        modifier = modifier,
        text = "Counter: $counter",
    )
}

@Composable
private fun IncrementButtonOrLoader(
    isLoading: Boolean,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier,
    ) {
        if (isLoading) {
            CircularProgressIndicator()
            return
        }

        IncrementButton(
            onClick = onIncrement,
        )
    }
}

@Composable
private fun IncrementButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        modifier = modifier,
        onClick = onClick,
    ) {
        Text(text = "Increment")
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview(
    @PreviewParameter(SampleStateProvider::class)
    state: SampleState,
) {
    MaterialTheme {
        SampleScreenContent(
            state = state,
            dispatch = {},
        )
    }
}
