package com.example.shift_androidtask.data.remote.impl

import com.example.shift_androidtask.data.common.dto.UsersResponseDto
import com.example.shift_androidtask.data.remote.api.UsersApi

class UsersApiImpl(private val usersApi: UsersApi) {
    suspend fun getUsers(): UsersResponseDto = usersApi.getUsers()
}