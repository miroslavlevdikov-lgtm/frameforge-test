package com.frameforge.test.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.frameforge.test.data.repository.FrameForgeTestRepository
import com.frameforge.test.data.repository.FrameForgeTestFRFGServiceRepository
import com.frameforge.test.ui.state.FrameForgeTestUiState
import com.frameforge.test.ui.state.FrameForgeTestFRFGDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

class FrameForgeTestViewModel(
    private val bookingRepository: FrameForgeTestRepository,
    private val serviceRepository: FrameForgeTestFRFGServiceRepository,
) : ViewModel() {
    private val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")

    private val _bookingsState =
        MutableStateFlow<FrameForgeTestFRFGDataUiState<List<FrameForgeTestUiState>>>(FrameForgeTestFRFGDataUiState.Initial)
    val bookingsState: StateFlow<FrameForgeTestFRFGDataUiState<List<FrameForgeTestUiState>>>
        get() = _bookingsState.asStateFlow()

    init {
        observeBookings()
    }

    private fun observeBookings() {
        viewModelScope.launch {
            bookingRepository.observeAll().collect { bookings ->
                val mapped = bookings.mapNotNull { booking ->
                    serviceRepository.getById(booking.serviceId)?.let { service ->
                        FrameForgeTestUiState(
                            serviceName = service.name,
                            bookingNumber = booking.bookingNumber,
                            customerFirstName = booking.customerFirstName,
                            customerLastName = booking.customerLastName,
                            timestamp = booking.timestamp.format(formatter)
                        )
                    }
                }

                _bookingsState.update {
                    FrameForgeTestFRFGDataUiState.from(mapped)
                }
            }
        }
    }

    fun cancelBooking(bookingNumber: String){
        viewModelScope.launch {
            bookingRepository.deleteByBookingNumber(bookingNumber)
        }
    }
}