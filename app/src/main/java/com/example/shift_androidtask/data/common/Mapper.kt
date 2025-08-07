package com.example.shift_androidtask.data.common

import com.example.shift_androidtask.data.common.dto.InfoResponseDto
import com.example.shift_androidtask.data.common.dto.LocationCoordinatesDto
import com.example.shift_androidtask.data.common.dto.LocationStreetDto
import com.example.shift_androidtask.data.common.dto.LocationTimezoneDto
import com.example.shift_androidtask.data.common.dto.UserDobDto
import com.example.shift_androidtask.data.common.dto.UserIdDto
import com.example.shift_androidtask.data.common.dto.UserLocationDto
import com.example.shift_androidtask.data.common.dto.UserLoginDto
import com.example.shift_androidtask.data.common.dto.UserNameDto
import com.example.shift_androidtask.data.common.dto.UserPictureDto
import com.example.shift_androidtask.data.common.dto.UserRegisteredDto
import com.example.shift_androidtask.data.common.dto.UserResponseDto
import com.example.shift_androidtask.data.common.dto.UsersResponseDto
import com.example.shift_androidtask.data.local.LocalUser
import com.example.shift_androidtask.domain.entities.InfoResponse
import com.example.shift_androidtask.domain.entities.LocationCoordinates
import com.example.shift_androidtask.domain.entities.LocationStreet
import com.example.shift_androidtask.domain.entities.LocationTimezone
import com.example.shift_androidtask.domain.entities.UserAbout
import com.example.shift_androidtask.domain.entities.UserDob
import com.example.shift_androidtask.domain.entities.UserId
import com.example.shift_androidtask.domain.entities.UserLocation
import com.example.shift_androidtask.domain.entities.UserLogin
import com.example.shift_androidtask.domain.entities.UserName
import com.example.shift_androidtask.domain.entities.UserPicture
import com.example.shift_androidtask.domain.entities.UserRegistered
import com.example.shift_androidtask.domain.entities.UserResponse
import kotlin.uuid.ExperimentalUuidApi


fun UserResponseDto.toEntity(): UserResponse = UserResponse(
    gender = gender,
    name = name.toEntity(),
    location = location.toEntity(),
    email = email,
    login = login.toEntity(),
    dob = dob.toEntity(),
    registered = registered.toEntity(),
    phone = phone,
    cell = cell,
    id = id.toEntity(),
    picture = picture.toEntity(),
    nat = nat
)

//UserName
fun UserNameDto.toEntity(): UserName = UserName(
    title = title,
    first = first,
    last = last
)

//UserLocation
fun UserLocationDto.toEntity(): UserLocation = UserLocation(
    street = street.toEntity(),
    city = city,
    state = state,
    country = country,
    postcode = postcode,
    coordinates = coordinates.toEntity(),
    timezone = timezone.toEntity()
)


//Location
fun LocationStreetDto.toEntity(): LocationStreet = LocationStreet(
    number = number,
    name = name
)

fun LocationCoordinatesDto.toEntity(): LocationCoordinates = LocationCoordinates(
    latitude = latitude,
    longitude = longitude
)

fun LocationTimezoneDto.toEntity(): LocationTimezone = LocationTimezone(
    offset = offset,
    description = description
)

//UserLogin
@OptIn(ExperimentalUuidApi::class)
fun UserLoginDto.toEntity(): UserLogin = UserLogin(
    uuid = uuid,
    username = username,
    password = password,
    salt = salt,
    md5 = md5,
    sha1 = sha1,
    sha256 = sha256
)

//UserDob
fun UserDobDto.toEntity(): UserDob = UserDob(
    date = date,
    age = age
)

//UserRegister
fun UserRegisteredDto.toEntity(): UserRegistered = UserRegistered(
    date = date,
    age = age
)

//UserId
fun UserIdDto.toEntity(): UserId = UserId(
    name = name,
    value = value
)

//UserPicture
fun UserPictureDto.toEntity(): UserPicture = UserPicture(
    large = large,
    medium = medium,
    thumbnail = thumbnail
)

//Info
fun InfoResponseDto.toEntity(): InfoResponse = InfoResponse(
    seed = seed,
    results = results,
    page = page,
    version = version
)

//LocalUser
fun UserResponseDto.toLocalEntity(): LocalUser = LocalUser(
    gender = gender,
    nameTitle = name.title,
    firstName = name.first,
    lastName = name.last,
    streetName = location.street.name,
    streetNumber = location.street.number,
    city = location.city,
    state = location.state,
    country = location.country,
    postcode = location.postcode,
    email = email,
    username = login.username,
    dobDate = dob.date,
    dobAge = dob.age,
    phone = phone,
    cell = cell,
    idValue = id.value,
    idName = id.name,
    nat = nat,
    pictureLarge = picture.large
)

fun LocalUser.toEntity(): UserAbout = UserAbout(
    gender = gender,
    nameTitle = nameTitle,
    firstName = firstName,
    lastName = lastName,
    streetNumber = streetNumber,
    streetName = streetName,
    state = state,
    city = city,
    country = country,
    postcode = postcode,
    email = email,
    username = username,
    dobAge = dobAge,
    dobDate = dobDate,
    phone = phone,
    cell = cell,
    idName = idName,
    idValue = idValue,
    nat = nat,
    pictureLarge = pictureLarge
)

