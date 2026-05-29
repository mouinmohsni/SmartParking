package com.example.smartparking.data.remote

import com.example.smartparking.data.model.Parking
import retrofit2.http.GET

interface ApiService {

    @GET("parkings")
    suspend fun getParkings():List<Parking>
}