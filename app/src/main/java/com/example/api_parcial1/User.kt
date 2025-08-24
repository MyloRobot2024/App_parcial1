package com.example.apiparcial1 // O el paquete que estés usando

// import android.os.Parcelable // Si decides hacerlo Parcelable
// import kotlinx.parcelize.Parcelize // Si decides hacerlo Parcelable

// @Parcelize // Descomenta si haces User Parcelable
data class User(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val address: Address,
    val phone: String,
    val website: String,
    val company: Company
) // : Parcelable // Descomenta si haces User Parcelable

// @Parcelize // Descomenta si haces Address Parcelable
data class Address(
    val street: String,
    val suite: String,
    val city: String,
    val zipcode: String,
    val geo: Geo
) // : Parcelable // Descomenta si haces Address Parcelable

// @Parcelize // Descomenta si haces Geo Parcelable
data class Geo(
    val lat: String,
    val lng: String
) // : Parcelable // Descomenta si haces Geo Parcelable

// @Parcelize // Descomenta si haces Company Parcelable
data class Company(
    val name: String,
    val catchPhrase: String,
    val bs: String
) // : Parcelable // Descomenta si haces Company Parcelable