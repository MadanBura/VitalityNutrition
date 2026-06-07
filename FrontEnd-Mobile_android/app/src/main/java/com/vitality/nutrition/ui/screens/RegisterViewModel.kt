package com.vitality.nutrition.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vitality.nutrition.data.AuthRepository
import com.vitality.nutrition.data.remote.dto.RegisterRequest
import com.vitality.nutrition.data.remote.dto.RegisterResponse
import com.vitality.nutrition.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _registerState = MutableStateFlow<NetworkResult<RegisterResponse>?>(null)
    val registerState: StateFlow<NetworkResult<RegisterResponse>?> = _registerState.asStateFlow()

    fun register(request: RegisterRequest) {
        _registerState.value = NetworkResult.Loading
        viewModelScope.launch {
            val result = authRepository.register(request)
            _registerState.value = result
        }
    }

    fun clearState() {
        _registerState.value = null
    }
}
