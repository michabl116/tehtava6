package com.example.eduskunta.data.model

data class Mp(
    val personNumber: Int,
    val seatNumber: Int?,
    val lastname: String,
    val firstname: String,
    val party: String,
    val constituency: String,
    val twitter: String?,
    val bornYear: Int
) {
    val fullName: String get() = "$firstname $lastname"
}