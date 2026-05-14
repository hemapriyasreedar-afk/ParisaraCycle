import * as functions from "firebase-functions";
import * as admin from "firebase-admin";

admin.initializeApp();

const db = admin.firestore();

/**
 * Triggered when a new ride is completed.
 * Updates the user's lifetime eco stats.
 */
export const onRideCompleted = functions.firestore
    .document("rides/{rideId}")
    .onCreate(async (snapshot, context) => {
      const rideData = snapshot.data();
      const userId = rideData.userId;
      const distance = rideData.distance || 0;
      const co2Saved = rideData.CO2Saved || 0;
      const calories = rideData.caloriesBurned || 0;

      const userStatsRef = db.collection("eco_stats").doc(userId);

      return db.runTransaction(async (transaction) => {
        const statsDoc = await transaction.get(userStatsRef);
        const stats = statsDoc.data() || {
          lifetimeDistance: 0,
          lifetimeCO2: 0,
          totalCaloriesBurned: 0,
          treesEquivalent: 0,
        };

        const newDistance = stats.lifetimeDistance + distance;
        const newCO2 = stats.lifetimeCO2 + co2Saved;
        const newCalories = stats.totalCaloriesBurned + calories;
        // Approx 20kg CO2 per tree per year
        const newTrees = newCO2 / 20;

        transaction.set(userStatsRef, {
          lifetimeDistance: newDistance,
          lifetimeCO2: newCO2,
          totalCaloriesBurned: newCalories,
          treesEquivalent: newTrees,
          updatedAt: admin.firestore.FieldValue.serverTimestamp(),
        }, {merge: true});

        // Also update the main user document
        transaction.update(db.collection("users").doc(userId), {
          totalDistance: newDistance,
          totalCO2Saved: newCO2,
          treesSavedEquivalent: newTrees,
          updatedAt: admin.firestore.FieldValue.serverTimestamp(),
        });

        // Add to activity feed
        const activityRef = db.collection("activity_feed").doc();
        transaction.set(activityRef, {
          type: "new_ride",
          userId: userId,
          message: `Finished a ${distance}km ride! Saved ${co2Saved}kg CO2.`,
          timestamp: admin.firestore.FieldValue.serverTimestamp(),
        });
      });
    });

/**
 * Triggered when a new danger report is created.
 * Sends notifications to nearby cyclists.
 */
export const onDangerReportCreated = functions.firestore
    .document("danger_reports/{reportId}")
    .onCreate(async (snapshot, context) => {
      const reportData = snapshot.data();
      const type = reportData.type;
      const severity = reportData.severity;

      // In a real app, you'd use geo-queries to find nearby users.
      // For now, we'll send a topic notification or broadcast.
      const payload = {
        notification: {
          title: `New Hazard: ${type}`,
          body: `A ${severity} severity ${type} has been reported nearby!`,
          clickAction: "FLUTTER_NOTIFICATION_CLICK", // Or Android equivalent
        },
        topic: "hazards",
      };

      return admin.messaging().send(payload);
    });

/**
 * Scheduled cleanup of expired or resolved reports.
 */
export const cleanupReports = functions.pubsub
    .schedule("every 24 hours")
    .onRun(async (context) => {
      const now = Date.now();
      const expiredThreshold = now - (7 * 24 * 60 * 60 * 1000); // 7 days

      const expiredReports = await db.collection("danger_reports")
          .where("createdAt", "<", admin.firestore.Timestamp.fromMillis(expiredThreshold))
          .where("status", "==", "resolved")
          .get();

      const batch = db.batch();
      expiredReports.forEach((doc) => {
        batch.delete(doc.ref);
      });

      return batch.commit();
    });
