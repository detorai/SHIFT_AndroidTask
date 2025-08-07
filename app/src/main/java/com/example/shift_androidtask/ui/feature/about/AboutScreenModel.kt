package com.example.shift_androidtask.ui.feature.about

import com.example.shift_androidtask.domain.entities.UserAbout
import com.example.shift_androidtask.ui.base.BaseViewModel

class AboutScreenModel (
    private val userAbout: UserAbout?
): BaseViewModel<AboutContract.Event, AboutContract.State, AboutContract.Effect>() {

    init {
        setState {
            copy(
                user = userAbout
            )
        }
    }

    override fun setInitialState(): AboutContract.State = AboutContract.State()
    override fun handleEvents(event: AboutContract.Event) {
        when(event) {
            is AboutContract.Event.ButtonBack -> {
                setEffect {
                    AboutContract.Effect.Navigation.ToBack
                }
            }
        }
    }
}