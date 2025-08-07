package com.example.shift_androidtask.ui.feature.about.components

import android.icu.text.IDNA.Info
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.shift_androidtask.ui.base.SIDE_EFFECTS_KEY
import com.example.shift_androidtask.ui.feature.about.AboutContract
import com.example.shift_androidtask.ui.feature.about.AboutScreenModel
import com.example.shift_androidtask.ui.feature.main.MainContract
import com.example.shift_androidtask.ui.feature.main.MainScreenModel
import kotlinx.coroutines.flow.Flow

@Composable
fun About(
    viewModel: AboutScreenModel,
    state: AboutContract.State,
    effectFlow: Flow<AboutContract.Effect>,
    snackbarState: SnackbarHostState,
    onEventSent: (event: AboutContract.Event) -> Unit,
    onNavigationRequested: (AboutContract.Effect.Navigation) -> Unit
){
    val userFields = remember { state.user?.toDisplayList() }
    LaunchedEffect(SIDE_EFFECTS_KEY) {
        effectFlow.collect { effect ->
            when (effect) {
                is AboutContract.Effect.Navigation.ToBack ->
                {
                    onNavigationRequested(effect)
                }
                is AboutContract.Effect.ShowError -> {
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
            AboutTopBar(
                top = 10,
                onClick = {
                    onEventSent(AboutContract.Event.ButtonBack)
                },
                picture = state.user?.pictureLarge
            )
        }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(Color.White).padding(it).padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {

            items(count = userFields?.size!!){ index ->
                val (key, value) = userFields[index]
                InfoCard(
                    title = key,
                    value = value,
                    onClick = {}
                )
                Spacer(modifier = Modifier.height(5.dp))
            }
        }
    }
}