package com.example.smartparking.data.repository

import com.example.smartparking.data.model.Parking
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ParkingRepository {

    private val db = FirebaseFirestore.getInstance()

    suspend fun getParkings(): List<Parking> {

        return try {

            val snapshot = db
                .collection("parkings")
                .get()
                .await()

            snapshot.documents.map {

                Parking(
                    id = it.id,
                    name = it.getString("name") ?: "",
                    location = it.getString("location") ?: "",
                    totalPlaces = it.getLong("totalPlaces")?.toInt() ?: 0,
                    availablePlaces = it.getLong("availablePlaces")?.toInt() ?: 0,
                    latitude = it.getDouble("latitude") ?: 0.0,
                    longitude = it.getDouble("longitude") ?: 0.0
                )
            }

        } catch (e: Exception) {

            emptyList()
        }
    }
}