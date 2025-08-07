package com.example.shift_androidtask.ui.navigation

import com.example.shift_androidtask.domain.entities.UserAbout

sealed class NavigationCommand {
    data object PopBack : NavigationCommand()
    data class NavigateToAboutScreen(val userAbout: UserAbout?) :  NavigationCommand()
}