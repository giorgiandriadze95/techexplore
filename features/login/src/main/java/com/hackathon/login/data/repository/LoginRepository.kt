package com.hackathon.login.data.repository

import com.hackathon.login.data.remote.AuthApi
import com.hackathon.login.data.remote.model.LoginRequest
import com.hackathon.login.data.remote.model.LoginResponse
import retrofit2.Response
import javax.inject.Inject

class LoginRepository @Inject constructor(
    private val authApi: AuthApi
) {
    suspend fun login(request: LoginRequest): Response<LoginResponse> {
        return authApi.login(request)
    }
}