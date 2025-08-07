package com.example.shift_androidtask.ui.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.koin.koinScreenModel
import com.example.shift_androidtask.di.LocalAppNavigator
import com.example.shift_androidtask.domain.entities.UserAbout
import com.example.shift_androidtask.ui.feature.about.AboutContract
import com.example.shift_androidtask.ui.feature.about.AboutScreenModel
import com.example.shift_androidtask.ui.feature.about.components.About
import com.example.shift_androidtask.ui.feature.main.MainContract
import com.example.shift_androidtask.ui.feature.main.MainScreenModel
import com.example.shift_androidtask.ui.feature.main.components.Main
import org.koin.core.parameter.parametersOf

sealed class Screens(): Screen {
    data object MainScreen : Screens() {
        @Composable
        override fun Content() {
            val viewModel: MainScreenModel = koinScreenModel()
            val state = viewModel.viewState.collectAsState().value
            val snackbarHostState = remember { SnackbarHostState() }
            val navigator = LocalAppNavigator.current
            Main(
                viewModel,
                state,
                viewModel.effect,
                snackbarHostState,
                onNavigationRequested = {navigation ->
                    if (navigation is MainContract.Effect.Navigation.ToAboutScreen) {
                        navigator.executeCommand(NavigationCommand.NavigateToAboutScreen(navigation.userAbout))
                    }
                },
                onEventSent = {event -> viewModel.setEvent(event)}
            )
        }
    }
    data class AboutScreen(private val userAbout: UserAbout?) : Screens() {
        @Composable
        override fun Content() {
            val viewModel = koinScreenModel<AboutScreenModel> { parametersOf(userAbout)}
            val state = viewModel.viewState.collectAsState().value
            val snackbarHostState = remember { SnackbarHostState() }
            val navigator = LocalAppNavigator.current
            About (
                viewModel,
                state,
                viewModel.effect,
                snackbarHostState,
                onNavigationRequested = {navigation ->
                    if (navigation is AboutContract.Effect.Navigation.ToBack) {
                        navigator.executeCommand(NavigationCommand.PopBack)
                    }
                },
                onEventSent = {event -> viewModel.setEvent(event)}
            )
        }
    }
}