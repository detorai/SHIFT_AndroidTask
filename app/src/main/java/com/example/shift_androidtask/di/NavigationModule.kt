package com.example.shift_androidtask.di

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.shift_androidtask.ui.navigation.AppNavigator


val LocalAppNavigator = staticCompositionLocalOf<AppNavigator> {
    error("AppNavigator not provided. Did you forget to setup navigation?")
}