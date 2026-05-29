package com.example.smartparking.data.repository

import com.example.smartparking.data.model.Reservation
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ReservationRepository {

    private val db = FirebaseFirestore.getInstance()

    private val auth = FirebaseAuth.getInstance()

    suspend fun createReservation(
        parkingId: String,
        parkingName: String
    ): Result<Unit> {

        return try {

            val userId = auth.currentUser?.uid ?: ""

            val reservation = hashMapOf(

                "userId" to userId,

                "parkingId" to parkingId,

                "parkingName" to parkingName,

                "date" to System.currentTimeMillis().toString(),

                "status" to "Active"
            )

            db.collection("reservations")
                .add(reservation)
                .await()

            Result.success(Unit)

        } catch (e: Exception) {

            Result.failure(e)
        }
    }

    suspend fun getMyReservations():
            List<Reservation> {

        return try {

            val userId =
                auth.currentUser?.uid ?: ""

            val snapshot = db.collection("reservations")
                .whereEqualTo("userId", userId)
                .get()
                .await()

            snapshot.documents.map {

                Reservation(

                    id = it.id,

                    userId = it.getString("userId") ?: "",

                    parkingId =
                    it.getString("parkingId") ?: "",

                    parkingName =
                    it.getString("parkingName") ?: "",

                    date = it.getString("date") ?: "",

                    status =
                    it.getString("status") ?: ""
                )
            }

        } catch (e: Exception) {

            emptyList()
        }
    }
}