package com.example.smartparking.data.model

data class Reservation(

    val id: String = "",

    val userId: String = "",

    val parkingId: String = "",

    val parkingName: String = "",

    val date: String = "",

    val status: String = "Active"
)