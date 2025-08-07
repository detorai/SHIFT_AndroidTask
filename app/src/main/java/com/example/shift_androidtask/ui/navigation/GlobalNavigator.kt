package com.example.shift_androidtask.ui.navigation

import cafe.adriel.voyager.navigator.Navigator

class GlobalNavigator(private val navigator: Navigator): AppNavigator {
    override fun executeCommand(command: NavigationCommand) {
        when (command) {
            is NavigationCommand.PopBack -> navigator.pop()
            is NavigationCommand.NavigateToAboutScreen -> navigator.push(Screens.AboutScreen(command.userAbout))
        }
    }
}