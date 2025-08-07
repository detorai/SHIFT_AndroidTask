package com.example.shift_androidtask.data.common.dto

import kotlinx.serialization.Serializable
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Serializable
data class UsersResponseDto(
    val results: List<UserResponseDto>,
    val info: InfoResponseDto
)

@Serializable
data class UserResponseDto(
    val gender: String,
    val name: UserNameDto,
    val location: UserLocationDto,
    val email: String,
    val login: UserLoginDto,
    val dob: UserDobDto,
    val registered: UserRegisteredDto,
    val phone: String,
    val cell: String,
    val id: UserIdDto,
    val picture: UserPictureDto,
    val nat: String,
)

@Serializable
data class UserNameDto(
    val title: String,
    val first: String,
    val last: String,
)

@Serializable
data class UserLocationDto(
    val street: LocationStreetDto,
    val city: String,
    val state: String,
    val country: String,
    val postcode: String,
    val coordinates: LocationCoordinatesDto,
    val timezone: LocationTimezoneDto,
)

@Serializable
data class LocationStreetDto(
    val number: String,
    val name: String
)

@Serializable
data class LocationCoordinatesDto(
    val latitude: Double,
    val longitude: Double
)

@Serializable
data class LocationTimezoneDto(
    val offset: String,
    val description: String
)

@Serializable
data class UserLoginDto(
    val uuid: String,
    val username: String,
    val password: String,
    val salt: String,
    val md5: String,
    val sha1: String,
    val sha256: String,
)

@Serializable
data class UserDobDto(
    val date: String,
    val age: String,
)

@Serializable
data class UserRegisteredDto(
    val date: String,
    val age: String,
)

@Serializable
data class UserIdDto(
    val name: String,
    val value: String,
)

@Serializable
data class UserPictureDto(
    val large: String,
    val medium: String,
    val thumbnail: String,
)

@Serializable
data class InfoResponseDto(
    val seed: String,
    val results: Int,
    val page: Int,
    val version: Float
)