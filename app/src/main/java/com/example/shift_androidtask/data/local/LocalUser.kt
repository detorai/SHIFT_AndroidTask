package com.example.shift_androidtask.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query

@Entity
data class LocalUser(
    @PrimaryKey (autoGenerate = true) val id: Long = 0,
    val gender: String,
    val nameTitle: String,
    val firstName: String,
    val lastName: String,
    val streetName: String,
    val streetNumber: String,
    val city: String,
    val state: String,
    val country: String,
    val postcode: String,
    val email: String,
    val username: String,
    val dobDate: String,
    val dobAge: String,
    val phone: String,
    val cell: String,
    val idValue: String?,
    val idName: String,
    val nat: String,
    val pictureLarge: String,
)

@Dao
interface UserDao {

    //all
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(users: List<LocalUser>)

    @Query("SELECT * FROM LocalUser")
    suspend fun checkDatabase(): List<LocalUser?>

    @Query("DELETE FROM LocalUser")
    suspend fun removeAll()

}