package com.example.smartparking.viewmodel

import UiState
import androidx.lifecycle.*
import com.example.smartparking.data.model.Parking
import com.example.smartparking.data.repository.ParkingRepository

import kotlinx.coroutines.launch

class ParkingViewModel : ViewModel() {

    private val repository = ParkingRepository()

    private val _parkingState =
        MutableLiveData<UiState<List<Parking>>>()

    val parkingState:
            LiveData<UiState<List<Parking>>>
            = _parkingState

    fun loadParkings() {

        _parkingState.value = UiState.Loading

        viewModelScope.launch {

            try {

                val data = repository.getParkings()

                _parkingState.value =
                    UiState.Success(data)

            } catch (e: Exception) {

                _parkingState.value =
                    UiState.Error(
                        e.message ?: "Erreur"
                    )
            }
        }
    }
}