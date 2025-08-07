package com.example.shift_androidtask.ui.feature.about

import com.example.shift_androidtask.domain.entities.User
import com.example.shift_androidtask.domain.entities.UserAbout
import com.example.shift_androidtask.domain.entities.UserResponse
import com.example.shift_androidtask.ui.base.ViewEvent
import com.example.shift_androidtask.ui.base.ViewSideEffect
import com.example.shift_androidtask.ui.base.ViewState

class AboutContract {

    sealed class Event: ViewEvent {
        data object ButtonBack: Event()
    }

    data class State(
        val error: String? = null,
        val user: UserAbout? = null
    ) : ViewState

    sealed class  Effect: ViewSideEffect {
        sealed class Navigation : Effect() {
            data object ToBack : Navigation()
        }
        data class ShowError(val message: String?) : Effect()
    }
}