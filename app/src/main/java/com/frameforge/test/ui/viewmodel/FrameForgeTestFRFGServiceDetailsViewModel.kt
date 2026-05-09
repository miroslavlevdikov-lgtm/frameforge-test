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

class FrameForgeTestFRFGServiceDetailsViewModel(
    private val serviceRepository: FrameForgeTestFRFGServiceRepository,
) : ViewModel() {
    private val _serviceState = MutableStateFlow<FrameForgeTestFRFGDataUiState<ServiceModel>>(FrameForgeTestFRFGDataUiState.Initial)
    val serviceState: StateFlow<FrameForgeTestFRFGDataUiState<ServiceModel>>
        get() = _serviceState.asStateFlow()

    fun observeServiceById(id: Int){
        viewModelScope.launch {
            serviceRepository.observeById(id).collect { service ->
                _serviceState.update {
                    FrameForgeTestFRFGDataUiState.from(service)
                }
            }
        }
    }
}