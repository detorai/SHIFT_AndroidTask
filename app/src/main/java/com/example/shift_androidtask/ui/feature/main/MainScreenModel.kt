package com.example.shift_androidtask.ui.feature.main

import cafe.adriel.voyager.core.model.screenModelScope
import com.example.shift_androidtask.domain.common.Either
import com.example.shift_androidtask.domain.entities.User
import com.example.shift_androidtask.domain.usecases.UsersUseCase
import com.example.shift_androidtask.ui.base.BaseViewModel
import kotlinx.coroutines.launch

class MainScreenModel(
    private val usersUseCase: UsersUseCase
): BaseViewModel<MainContract.Event, MainContract.State, MainContract.Effect>() {

    init {
        getLocalUsers()
    }

    override fun setInitialState(): MainContract.State = MainContract.State()

    override fun handleEvents(event: MainContract.Event) {
        when(event) {
            is MainContract.Event.SelectUser -> {
                setEffect { MainContract.Effect.Navigation.ToAboutScreen(event.userAbout)}
            }
            is MainContract.Event.UpdateUserList -> {
                getNewUsers()
            }
        }
    }

    private fun getLocalUsers(){
        screenModelScope.launch {
            val result = usersUseCase.getLocalUsers()
            result.collect {res ->
                when (res) {
                    is Either.Right -> {
                        setState {
                            copy(
                                users = res.value.map {
                                    User(
                                        nameTitle = it?.nameTitle,
                                        firstName = it?.firstName,
                                        lastName = it?.lastName,
                                        country = it?.country,
                                        state = it?.state,
                                        city = it?.city,
                                        streetNumber = it?.streetNumber,
                                        streetName = it?.streetName,
                                        phone = it?.phone,
                                        picture = it?.pictureLarge
                                    )
                                },
                                userAbout = res.value
                            )
                        }
                    }
                    is Either.Left -> {
                        setState {
                            copy(
                                error = res.value.message
                            )
                        }
                    }
                }
            }
        }
    }
    private fun getNewUsers(){
        screenModelScope.launch {
            val result = usersUseCase.getNewUsers()
            result.collect {res ->
                when (res) {
                    is Either.Right -> {
                        setState {
                            copy(
                                users = res.value.map {
                                    User(
                                        nameTitle = it?.nameTitle,
                                        firstName = it?.firstName,
                                        lastName = it?.lastName,
                                        country = it?.country,
                                        state = it?.state,
                                        city = it?.city,
                                        streetNumber = it?.streetNumber,
                                        streetName = it?.streetName,
                                        phone = it?.phone,
                                        picture = it?.pictureLarge
                                    )
                                },
                                userAbout = res.value
                            )
                        }
                    }
                    is Either.Left -> {
                        setEffect { MainContract.Effect.ShowError(res.value.message) }
                    }
                }
            }
        }
    }
}

