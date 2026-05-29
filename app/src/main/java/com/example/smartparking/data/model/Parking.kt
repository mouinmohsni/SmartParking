package com.example.smartparking.data.model

data class Parking(

    val id: String = "",

    val name: String = "",

    val location: String = "",

    val totalPlaces: Int = 0,

    val availablePlaces: Int = 0,

    val latitude: Double = 0.0,

    val longitude: Double = 0.0
)