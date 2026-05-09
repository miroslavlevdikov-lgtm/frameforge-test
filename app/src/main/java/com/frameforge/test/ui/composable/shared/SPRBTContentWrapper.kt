package com.frameforge.test.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.frameforge.test.ui.state.FrameForgeTestFRFGDataUiState

@Composable
fun <T> SPRBTContentWrapper(
    modifier: Modifier = Modifier,
    dataState: FrameForgeTestFRFGDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is FrameForgeTestFRFGDataUiState.Populated -> {
                dataPopulated()
            }

            FrameForgeTestFRFGDataUiState.Empty -> {
                dataEmpty()
            }

            FrameForgeTestFRFGDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}