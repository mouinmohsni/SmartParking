package com.example.smartparking.viewmodel

import UiState
import androidx.lifecycle.*
import com.example.smartparking.data.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _loginState =
        MutableLiveData<UiState<Unit>>(UiState.Idle)

    val loginState: LiveData<UiState<Unit>>
            = _loginState

    private val _registerState =
        MutableLiveData<UiState<Unit>>(UiState.Idle)

    val registerState: LiveData<UiState<Unit>>
            = _registerState

    fun login(
        email: String,
        password: String
    ) {

        _loginState.value = UiState.Loading

        viewModelScope.launch {

            val result = repository.login(
                email,
                password
            )

            _loginState.value =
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

    fun register(
        email: String,
        password: String
    ) {

        _registerState.value = UiState.Loading

        viewModelScope.launch {

            val result = repository.register(
                email,
                password
            )

            _registerState.value =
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
}