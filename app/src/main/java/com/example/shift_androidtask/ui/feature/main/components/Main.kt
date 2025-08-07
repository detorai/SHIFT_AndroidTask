package com.example.shift_androidtask.ui.feature.main.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.shift_androidtask.ui.base.SIDE_EFFECTS_KEY
import com.example.shift_androidtask.ui.feature.main.MainContract
import com.example.shift_androidtask.ui.feature.main.MainScreenModel
import kotlinx.coroutines.flow.Flow

@Composable
fun Main(
    viewModel: MainScreenModel,
    state: MainContract.State,
    effectFlow: Flow<MainContract.Effect>,
    snackbarState: SnackbarHostState,
    onEventSent: (event: MainContract.Event) -> Unit,
    onNavigationRequested: (MainContract.Effect.Navigation) -> Unit
){
    LaunchedEffect(SIDE_EFFECTS_KEY) {
        effectFlow.collect { effect ->
            when (effect) {
                is MainContract.Effect.Navigation.ToAboutScreen ->
                {
                    onNavigationRequested(effect)
                }
                is MainContract.Effect.ShowError -> {
                    snackbarState.showSnackbar(
                        message = effect.message!!,
                        duration = SnackbarDuration.Short
                    )
                }
            }
        }
    }
    Scaffold(
        topBar = {
            MainTopBar(top = 10)
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarState
            )
        },
        bottomBar = {
            MainBottomBar(onClick = {onEventSent(MainContract.Event.UpdateUserList)})
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(it)
                .padding(horizontal = 20.dp)
            ,
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(state.users) { user->
                    UserCard(user, onClick = {
                        onEventSent(MainContract.Event.SelectUser(state.userAbout.find { it?.phone == user.phone }))
                    })
                    Spacer(modifier = Modifier.height(10.dp ))
                }
            }
        }
    }
}