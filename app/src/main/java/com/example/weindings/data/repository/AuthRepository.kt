package com.example.weindings.data.repository

import com.example.weindings.data.local.TokenManager
import com.example.weindings.data.remote.AuthApi
import com.example.weindings.data.remote.LoginRequest
import com.example.weindings.data.remote.RegisterRequest
import javax.inject.Inject
import javax.inject.Singleton

sealed class AuthResult<out T> {
    data class Success<T>(val data: T) : AuthResult<T>()
    data class Error(val message: String) : AuthResult<Nothing>()
}

@Singleton
class AuthRepository @Inject constructor(
    private val authApi: AuthApi,
    private val tokenManager: TokenManager
) {

    suspend fun register(email: String, password: String): AuthResult<Unit> {
        return try {
            val response = authApi.register(RegisterRequest(email, password))
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.token != null) {
                    tokenManager.saveToken(body.token)
                    AuthResult.Success(Unit)
                } else {
                    AuthResult.Error("Ungültige Antwort vom Server")
                }
            } else {
                val errorBody = response.errorBody()?.string()
                AuthResult.Error(parseErrorMessage(errorBody, response.code()))
            }
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Ein unbekannter Fehler ist aufgetreten")
        }
    }

    suspend fun login(email: String, password: String): AuthResult<Unit> {
        return try {
            val response = authApi.login(LoginRequest(email, password))
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.token != null) {
                    tokenManager.saveToken(body.token)
                    AuthResult.Success(Unit)
                } else {
                    AuthResult.Error("Ungültige Antwort vom Server")
                }
            } else {
                val errorBody = response.errorBody()?.string()
                AuthResult.Error(parseLoginErrorMessage(errorBody, response.code()))
            }
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Ein unbekannter Fehler ist aufgetreten")
        }
    }

    fun logout() {
        tokenManager.clearAllSessionData()
    }

    fun isLoggedIn(): Boolean = tokenManager.isLoggedIn()

    private fun parseErrorMessage(errorBody: String?, code: Int): String {
        return when (code) {
            409 -> "E-Mail ist bereits registriert"
            400 -> "Ungültige Eingaben"
            500 -> "Serverfehler – bitte später erneut versuchen"
            else -> errorBody ?: "Fehler bei der Registrierung"
        }
    }

    private fun parseLoginErrorMessage(errorBody: String?, code: Int): String {
        return when (code) {
            401 -> "E-Mail oder Passwort ist falsch"
            400 -> "Ungültige Eingaben"
            500 -> "Serverfehler – bitte später erneut versuchen"
            else -> errorBody ?: "Fehler bei der Anmeldung"
        }
    }
}
