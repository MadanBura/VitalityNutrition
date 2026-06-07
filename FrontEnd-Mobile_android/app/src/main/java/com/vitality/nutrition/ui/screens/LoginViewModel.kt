package com.vitality.nutrition.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vitality.nutrition.data.AuthRepository
import com.vitality.nutrition.data.remote.dto.LoginResponse
import com.vitality.nutrition.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow<NetworkResult<LoginResponse>?>(null)
    val loginState: StateFlow<NetworkResult<LoginResponse>?> = _loginState.asStateFlow()

    fun login(email: String, password: String) {
        _loginState.value = NetworkResult.Loading
        viewModelScope.launch {
            val result = authRepository.login(email, password)
            _loginState.value = result
        }
    }

    fun clearState() {
        _loginState.value = null
    }
}
