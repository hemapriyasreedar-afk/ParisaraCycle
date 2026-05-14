package com.example.parisaracycle.repository

import android.app.Activity
import com.example.parisaracycle.model.*
import com.google.firebase.FirebaseException
import com.google.firebase.Timestamp
import com.google.firebase.auth.*
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.GeoPoint
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MainRepository @Inject constructor() {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    // --- Auth ---
    fun getCurrentUser(): FirebaseUser? = auth.currentUser

    suspend fun signIn(email: String, pass: String) {
        auth.signInWithEmailAndPassword(email, pass).await()
    }

    suspend fun signUp(email: String, pass: String, name: String) {
        val result = auth.createUserWithEmailAndPassword(email, pass).await()
        val user = User(
            uid = result.user?.uid ?: "",
            name = name,
            email = email,
            createdAt = Timestamp.now()
        )
        updateUserProfile(user)
    }

    fun signOut() {
        auth.signOut()
    }

    // --- Phone Auth ---
    fun sendOtp(
        phoneNumber: String,
        activity: Activity,
        callbacks: PhoneAuthProvider.OnVerificationStateChangedCallbacks
    ) {
        val options = PhoneAuthOptions.newBuilder(auth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()
        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    suspend fun signInWithPhoneCredential(credential: PhoneAuthCredential) {
        auth.signInWithCredential(credential).await()
    }

    // --- Users ---
    suspend fun getUserProfile(uid: String): User? {
        return db.collection("users").document(uid).get().await().toObject(User::class.java)
    }

    suspend fun updateUserProfile(user: User) {
        db.collection("users").document(user.uid).set(user).await()
    }

    // --- Rides ---
    suspend fun startRide(ride: Ride) {
        db.collection("rides").document(ride.rideId).set(ride).await()
    }

    suspend fun finishRide(ride: Ride) {
        db.collection("rides").document(ride.rideId).set(ride).await()
    }

    fun getRecentRides(userId: String): Flow<List<Ride>> = callbackFlow {
        val subscription = db.collection("rides")
            .whereEqualTo("userId", userId)
            .orderBy("startedAt", Query.Direction.DESCENDING)
            .limit(10)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    trySend(snapshot.toObjects(Ride::class.java))
                }
            }
        awaitClose { subscription.remove() }
    }

    // --- Danger Reports ---
    suspend fun reportDanger(report: DangerReport) {
        db.collection("danger_reports").document(report.reportId).set(report).await()
    }

    fun getDangerReports(): Flow<List<DangerReport>> = callbackFlow {
        val subscription = db.collection("danger_reports")
            .whereEqualTo("status", "pending")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    trySend(snapshot.toObjects(DangerReport::class.java))
                }
            }
        awaitClose { subscription.remove() }
    }

    // --- Ride Buddies ---
    suspend fun updateBuddyStatus(buddy: RideBuddy) {
        db.collection("ride_buddies").document(buddy.userId).set(buddy).await()
    }

    suspend fun updateLocation(userLocation: UserLocation) {
        val buddy = RideBuddy(
            userId = userLocation.userId,
            currentCoordinates = GeoPoint(userLocation.latitude, userLocation.longitude),
            lastUpdated = Timestamp.now()
        )
        updateBuddyStatus(buddy)
    }

    fun getNearbyBuddies(): Flow<List<RideBuddy>> = callbackFlow {
        val subscription = db.collection("ride_buddies")
            .whereEqualTo("availabilityStatus", "Available")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    trySend(snapshot.toObjects(RideBuddy::class.java))
                }
            }
        awaitClose { subscription.remove() }
    }

    suspend fun reportHazard(hazard: Hazard) {
        val report = DangerReport(
            reportId = "HRD_" + System.currentTimeMillis(),
            type = hazard.type,
            description = hazard.description,
            coordinates = GeoPoint(hazard.latitude, hazard.longitude),
            createdAt = Timestamp.now()
        )
        reportDanger(report)
    }

    fun getHazards(): Flow<List<Hazard>> = getDangerReports().map { reports ->
        reports.map { report ->
            Hazard(
                latitude = report.coordinates?.latitude ?: 0.0,
                longitude = report.coordinates?.longitude ?: 0.0,
                type = report.type,
                description = report.description
            )
        }
    }

    // --- Activity Feed ---
    fun getActivityFeed(): Flow<List<ActivityFeedItem>> = callbackFlow {
        val subscription = db.collection("activity_feed")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .limit(20)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    trySend(snapshot.toObjects(ActivityFeedItem::class.java))
                }
            }
        awaitClose { subscription.remove() }
    }

    // --- Pit Stops ---
    suspend fun getNearbyPitStops(): List<PitStop> {
        return db.collection("pit_stops")
            .get()
            .await()
            .toObjects(PitStop::class.java)
    }

    // --- Eco Stats ---
    fun getEcoStats(userId: String): Flow<EcoStats?> = callbackFlow {
        val subscription = db.collection("eco_stats").document(userId)
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    trySend(snapshot.toObject(EcoStats::class.java))
                }
            }
        awaitClose { subscription.remove() }
    }

    suspend fun saveEcoStats(stats: EcoStats) {
        db.collection("daily_stats").add(stats).await()
    }

    suspend fun getDailyStats(date: String): List<EcoStats> {
        return db.collection("daily_stats")
            .whereEqualTo("date", date)
            .get()
            .await()
            .toObjects(EcoStats::class.java)
    }

    fun getSafetyTips(): List<String> {
        return listOf(
            "Always wear a helmet while cycling.",
            "Use hand signals when turning.",
            "Keep a safe distance from parked cars.",
            "Check your tire pressure regularly.",
            "Ride in the direction of traffic."
        )
    }
}
