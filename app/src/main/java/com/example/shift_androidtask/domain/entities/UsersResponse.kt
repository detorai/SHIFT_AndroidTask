package com.example.shift_androidtask.domain.entities



data class UserResponse(
    val gender: String,
    val name: UserName,
    val location: UserLocation,
    val email: String,
    val login: UserLogin,
    val dob: UserDob,
    val registered: UserRegistered,
    val phone: String,
    val cell: String,
    val id: UserId,
    val picture: UserPicture,
    val nat: String,
)

data class UserName(
    val title: String,
    val first: String,
    val last: String,
)

data class UserLocation(
    val street: LocationStreet,
    val city: String,
    val state: String,
    val country: String,
    val postcode: String,
    val coordinates: LocationCoordinates,
    val timezone: LocationTimezone,
)

data class LocationStreet(
    val number: String,
    val name: String
)


data class LocationCoordinates(
    val latitude: Double,
    val longitude: Double
)

data class LocationTimezone(
    val offset: String,
    val description: String
)

data class UserLogin(
    val uuid: String,
    val username: String,
    val password: String,
    val salt: String,
    val md5: String,
    val sha1: String,
    val sha256: String,
)

data class UserDob(
    val date: String,
    val age: String,
)

data class UserRegistered(
    val date: String,
    val age: String,
)

data class UserId(
    val name: String,
    val value: String?,
)

data class UserPicture(
    val large: String,
    val medium: String,
    val thumbnail: String,
)

data class InfoResponse(
    val seed: String,
    val results: Int,
    val page: Int,
    val version: Float
)