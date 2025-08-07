package com.example.shift_androidtask.data.remote.api

import com.example.shift_androidtask.data.common.dto.UsersResponseDto
import retrofit2.http.GET

interface UsersApi {
    @GET ("?results=50")
    suspend fun getUsers(): UsersResponseDto
}