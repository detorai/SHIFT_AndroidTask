package com.example.shift_androidtask.data.remote.network

import com.example.shift_androidtask.data.local.AppDatabase
import com.example.shift_androidtask.data.remote.api.UsersApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SHIFTService {
    val retrofit = Retrofit.Builder()
        .baseUrl("https://randomuser.me/api/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    val service = retrofit.create(UsersApi::class.java)
}