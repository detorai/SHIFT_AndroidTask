package com.example.shift_androidtask.domain.repository

import com.example.shift_androidtask.domain.entities.UserAbout
import com.example.shift_androidtask.domain.entities.UserResponse

interface UsersRepository {
    suspend fun getUsers(): List<UserAbout?>
    suspend fun getLocalUsers(): List<UserAbout?>
}