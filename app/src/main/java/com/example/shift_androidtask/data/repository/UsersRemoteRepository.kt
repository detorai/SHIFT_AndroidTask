package com.example.shift_androidtask.data.repository

import com.example.shift_androidtask.data.common.toEntity
import com.example.shift_androidtask.data.common.toLocalEntity
import com.example.shift_androidtask.data.local.UserDao
import com.example.shift_androidtask.data.remote.impl.UsersApiImpl
import com.example.shift_androidtask.domain.entities.UserAbout
import com.example.shift_androidtask.domain.entities.UserResponse
import com.example.shift_androidtask.domain.repository.UsersRepository

class UsersRemoteRepository(
    private val usersApiImpl: UsersApiImpl,
    private val userDao: UserDao
): UsersRepository {

    override suspend fun getUsers(): List<UserAbout?> {
        val result = usersApiImpl.getUsers()
        val users = userDao.checkDatabase()

        userDao.removeAll()
        userDao.insertAll(
            result.results.map { it.toLocalEntity() }
        )

        return users.map { it?.toEntity() }
    }

    override suspend fun getLocalUsers(): List<UserAbout?> {
        val result = userDao.checkDatabase()
        if (result.isEmpty()) {
            getUsers()
        }
        return result.map { it?.toEntity() }
    }
}