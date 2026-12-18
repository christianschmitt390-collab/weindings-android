package com.example.weindings.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weindings.data.repository.AuthRepository
import com.example.weindings.data.repository.AuthResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class AuthUiState {
    data object Idle : AuthUiState()
    data object Loading : AuthUiState()
    data object Success : AuthUiState()
    data class Error(val message: String) : AuthUiState()
}

data class AuthFormState(
    val email: String = "",
    val password: String = "",
    val emailError: String? = null,
    val passwordError: String? = null,
    val isFormValid: Boolean = false
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _formState = MutableStateFlow(AuthFormState())
    val formState: StateFlow<AuthFormState> = _formState.asStateFlow()

    fun onEmailChanged(email: String) {
        _formState.update { it.copy(email = email) }
        validateForm()
    }

    fun onPasswordChanged(password: String) {
        _formState.update { it.copy(password = password) }
        validateForm()
    }

    fun register() {
        val currentState = _formState.value
        if (!currentState.isFormValid) return

        _uiState.value = AuthUiState.Loading

        viewModelScope.launch {
            when (val result = authRepository.register(currentState.email, currentState.password)) {
                is AuthResult.Success -> _uiState.value = AuthUiState.Success
                is AuthResult.Error -> _uiState.value = AuthUiState.Error(result.message)
            }
        }
    }

    fun login() {
        val currentState = _formState.value
        if (!currentState.isFormValid) return

        _uiState.value = AuthUiState.Loading

        viewModelScope.launch {
            when (val result = authRepository.login(currentState.email, currentState.password)) {
                is AuthResult.Success -> _uiState.value = AuthUiState.Success
                is AuthResult.Error -> _uiState.value = AuthUiState.Error(result.message)
            }
        }
    }

    fun resetUiState() {
        _uiState.value = AuthUiState.Idle
    }

    private fun validateForm() {
        val currentState = _formState.value
        val emailError = when {
            currentState.email.isBlank() -> "E-Mail ist erforderlich"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(currentState.email).matches() -> "Ungültige E-Mail-Adresse"
            else -> null
        }
        val passwordError = when {
            currentState.password.isBlank() -> "Passwort ist erforderlich"
            currentState.password.length < 8 -> "Passwort muss mindestens 8 Zeichen haben"
            else -> null
        }

        _formState.update {
            it.copy(
                emailError = emailError,
                passwordError = passwordError,
                isFormValid = emailError == null && passwordError == null
            )
        }
    }
}
