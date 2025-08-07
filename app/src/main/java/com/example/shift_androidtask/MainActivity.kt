package com.example.shift_androidtask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.room.Room
import cafe.adriel.voyager.navigator.CurrentScreen
import cafe.adriel.voyager.navigator.Navigator
import com.example.shift_androidtask.data.local.AppDatabase
import com.example.shift_androidtask.di.LocalAppNavigator
import com.example.shift_androidtask.di.appModule
import com.example.shift_androidtask.ui.navigation.GlobalNavigator
import com.example.shift_androidtask.ui.navigation.Screens
import com.example.shift_androidtask.ui.theme.SHIFT_AndroidTaskTheme
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.logger.Level
import org.koin.core.logger.PrintLogger

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        startKoin {
            logger(PrintLogger(Level.DEBUG))
            androidContext(applicationContext)
            modules(appModule)
        }

        setContent {
            SHIFT_AndroidTaskTheme {
                Navigator(Screens.MainScreen){navigator ->
                    CompositionLocalProvider(
                        LocalAppNavigator provides GlobalNavigator(navigator)
                    ){
                        CurrentScreen()
                    }
                }
            }
        }
    }
}

