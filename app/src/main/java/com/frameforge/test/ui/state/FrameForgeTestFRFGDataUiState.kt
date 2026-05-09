package com.frameforge.test.ui.state

sealed class FrameForgeTestFRFGDataUiState<out T> {

    object Initial : FrameForgeTestFRFGDataUiState<Nothing>()
    object Empty : FrameForgeTestFRFGDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : FrameForgeTestFRFGDataUiState<T>()

    companion object {
        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): FrameForgeTestFRFGDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}