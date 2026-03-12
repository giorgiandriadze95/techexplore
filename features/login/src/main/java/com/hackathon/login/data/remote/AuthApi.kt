package com.hackathon.login.data.remote

import com.hackathon.login.data.remote.model.LoginRequest
import com.hackathon.login.data.remote.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
}