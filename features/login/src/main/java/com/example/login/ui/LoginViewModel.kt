package com.example.features.login.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.domain.usecase.LoginUseCase
import com.example.core.domain.usecase.ValidateEmailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val validateEmailUseCase: ValidateEmailUseCase
) : ViewModel() {

    private val _email = MutableLiveData("")
    val email: LiveData<String> = _email

    private val _password = MutableLiveData("")
    val password: LiveData<String> = _password

    private val _isLoginEnabled = MutableLiveData(false)
    val isLoginEnabled: LiveData<Boolean> = _isLoginEnabled

    private val _loginState = MutableLiveData<LoginState>(LoginState.Idle)
    val loginState: LiveData<LoginState> = _loginState

    private val _navigateToMain = MutableLiveData(false)
    val navigateToMain: LiveData<Boolean> = _navigateToMain

    fun updateEmail(input: String) {
        _email.value = input
        validateForm()
    }

    fun updatePassword(input: String) {
        _password.value = input
        validateForm()
    }

    private fun validateForm() {
        val emailText = _email.value.orEmpty()
        val passwordText = _password.value.orEmpty()

        val isEmailValid = validateEmailUseCase(emailText)
        val isPasswordValid = passwordText.isNotEmpty()

        _isLoginEnabled.value = isEmailValid && isPasswordValid
    }

    fun onLoginClick() {
        val emailText = _email.value.orEmpty()
        val passwordText = _password.value.orEmpty()

        if (_isLoginEnabled.value == true) {
            viewModelScope.launch {
                _loginState.value = LoginState.Loading
                val result = loginUseCase(emailText, passwordText)
                result.onSuccess {
                    _loginState.value = LoginState.Success("Вход выполнен")
                    _navigateToMain.value = true
                }.onFailure { error ->
                    _loginState.value = LoginState.Error(error.message ?: "Ошибка входа")
                }
            }
        }
    }

    fun onNavigationHandled() {
        _navigateToMain.value = false
    }
}