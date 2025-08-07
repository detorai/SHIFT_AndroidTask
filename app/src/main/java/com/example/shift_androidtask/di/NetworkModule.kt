package com.example.shift_androidtask.di

import android.content.Context
import androidx.room.Room
import com.example.shift_androidtask.data.local.AppDatabase
import com.example.shift_androidtask.data.remote.api.UsersApi
import com.example.shift_androidtask.data.remote.impl.UsersApiImpl
import com.example.shift_androidtask.data.remote.network.SHIFTService
import com.example.shift_androidtask.data.repository.UsersRemoteRepository
import com.example.shift_androidtask.domain.repository.UsersRepository
import com.example.shift_androidtask.domain.usecases.UsersUseCase
import com.example.shift_androidtask.ui.feature.about.AboutScreenModel
import com.example.shift_androidtask.ui.feature.main.MainScreenModel
import org.koin.dsl.module

fun provideAppDatabase(context: Context): AppDatabase {
    return Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "app_database.db"
    ).build()
}

val appModule = module {
    single { provideAppDatabase(context = get()) }
    single { get<AppDatabase>().UserDao() }
    single<UsersApi> { SHIFTService.service }
    single { UsersApiImpl(get()) }
    single<UsersRepository> { UsersRemoteRepository(get(), get() ) }
    single { UsersUseCase(get()) }
    factory { MainScreenModel(get()) }
    factory { parameters ->
        AboutScreenModel(parameters.get())
    }
}