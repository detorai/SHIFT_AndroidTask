package com.example.shift_androidtask.domain.entities

data class UserAbout(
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
) {
    fun toDisplayList(): List<Pair<String, String>> {
        return listOf(
            "Gender" to gender,
            "Name" to "$nameTitle, $firstName, $lastName",
            "Street" to "$streetNumber $streetName",
            "City" to city,
            "State" to state,
            "Country" to country,
            "Postcode" to postcode,
            "Email" to email,
            "Username" to username,
            "Dob" to dobDate,
            "Age" to dobAge,
            "Phone" to phone,
            "Cell" to cell,
            "ID" to "$idName, $idValue",
            "Nationality" to nat
        )
    }
}
