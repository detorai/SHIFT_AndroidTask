package com.example.shift_androidtask.ui.feature.main

import com.example.shift_androidtask.domain.entities.User
import com.example.shift_androidtask.domain.entities.UserAbout
import com.example.shift_androidtask.ui.base.ViewEvent
import com.example.shift_androidtask.ui.base.ViewSideEffect
import com.example.shift_androidtask.ui.base.ViewState

class MainContract {

    sealed class Event: ViewEvent {
        data class SelectUser(val userAbout: UserAbout?): Event()
        data object UpdateUserList : Event()
    }

    data class State(
        val error: String? = null,
        val users: List<User> = emptyList(),
        val userAbout: List<UserAbout?> = emptyList()
    ) : ViewState

    sealed class  Effect: ViewSideEffect {
        sealed class Navigation : Effect() {
            data class ToAboutScreen(val userAbout: UserAbout?) : Navigation()
        }
        data class ShowError(val message: String?) : Effect()
    }
}