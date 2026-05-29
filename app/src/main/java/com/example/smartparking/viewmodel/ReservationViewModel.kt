package com.example.smartparking.viewmodel

import UiState
import androidx.lifecycle.*
import com.example.smartparking.data.model.Reservation
import com.example.smartparking.data.repository.ReservationRepository

import kotlinx.coroutines.launch

class ReservationViewModel : ViewModel() {

    private val repository =
        ReservationRepository()

    private val _reservationState =
        MutableLiveData<UiState<Unit>>()

    val reservationState:
            LiveData<UiState<Unit>>
            = _reservationState

    private val _myReservations =
        MutableLiveData<List<Reservation>>()

    val myReservations:
            LiveData<List<Reservation>>
            = _myReservations

    fun reserveParking(
        parkingId: String,
        parkingName: String
    ) {

        _reservationState.value =
            UiState.Loading

        viewModelScope.launch {

            val result =
                repository.createReservation(
                    parkingId,
                    parkingName
                )

            _reservationState.value =

                if (result.isSuccess) {

                    UiState.Success(Unit)

                } else {

                    UiState.Error(
                        result.exceptionOrNull()?.message
                            ?: "Erreur"
                    )
                }
        }
    }

    fun loadReservations() {

        viewModelScope.launch {

            _myReservations.value =
                repository.getMyReservations()
        }
    }
}