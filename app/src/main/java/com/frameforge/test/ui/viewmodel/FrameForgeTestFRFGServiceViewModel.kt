package com.frameforge.test.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.frameforge.test.data.model.ServiceModel
import com.frameforge.test.data.repository.FrameForgeTestFRFGServiceRepository
import com.frameforge.test.ui.state.FrameForgeTestFRFGDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FrameForgeTestFRFGServiceViewModel(
    private val serviceRepository: FrameForgeTestFRFGServiceRepository
) : ViewModel() {
    private val _servicesState =
        MutableStateFlow<FrameForgeTestFRFGDataUiState<List<ServiceModel>>>(FrameForgeTestFRFGDataUiState.Initial)
    val servicesState: StateFlow<FrameForgeTestFRFGDataUiState<List<ServiceModel>>>
        get() = _servicesState.asStateFlow()

    init {
        observeServices()
    }

    private fun observeServices() {
        viewModelScope.launch {
            serviceRepository.observeAll().collect { services ->
                _servicesState.update {
                    FrameForgeTestFRFGDataUiState.from(services)
                }
            }
        }
    }
}