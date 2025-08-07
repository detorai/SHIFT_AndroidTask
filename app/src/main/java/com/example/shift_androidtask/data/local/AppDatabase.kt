package com.example.shift_androidtask.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [LocalUser::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun UserDao(): UserDao
}