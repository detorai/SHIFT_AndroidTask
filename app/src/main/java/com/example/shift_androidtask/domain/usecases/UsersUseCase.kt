package com.example.shift_androidtask.domain.usecases

import com.example.shift_androidtask.domain.common.Either
import com.example.shift_androidtask.domain.entities.UserAbout
import com.example.shift_androidtask.domain.entities.UserResponse
import com.example.shift_androidtask.domain.repository.UsersRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class UsersUseCase(private val usersRepository: UsersRepository) {
    fun getLocalUsers(): Flow<Either<Throwable, List<UserAbout?>>> = flow<Either<Throwable, List<UserAbout?>>> {
        val result = usersRepository.getLocalUsers()
        emit(Either.Right(result))
    }
        .catch {emit(Either.Left(it))}
        .flowOn(Dispatchers.IO)

    fun getNewUsers(): Flow<Either<Throwable, List<UserAbout?>>> = flow<Either<Throwable, List<UserAbout?>>> {
        val result = usersRepository.getUsers()
        emit(Either.Right(result))
    }
        .catch {emit(Either.Left(it))}
        .flowOn(Dispatchers.IO)
}