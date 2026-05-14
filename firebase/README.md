# Parisara-Cycle Backend Architecture

This folder contains the Firebase backend configuration and Cloud Functions for the Parisara-Cycle platform.

## Architecture Overview

- **Firestore**: Primary NoSQL database for real-time data.
- **Cloud Functions**: Handles server-side logic, data aggregation, and background tasks.
- **Cloud Messaging (FCM)**: Real-time notifications for hazards and community updates.
- **Cloud Storage**: Stores user-generated content (images, ride snapshots).
- **Authentication**: Email/Password, Google, and Phone OTP support.

## Collections Schema

### `users`
- Tracks user profiles, eco-scores, and lifetime stats.

### `rides`
- Stores individual ride sessions, paths, and immediate impact (CO2, calories).

### `eco_stats`
- Aggregated statistics (Daily, Weekly, Monthly, Lifetime).
- Updated automatically via Cloud Functions when a ride is completed.

### `danger_reports`
- Community-sourced hazard reports with severity and verification status.

### `activity_feed`
- Global/Local feed of community activities (new rides, reports, milestones).

### `ride_buddies`
- Real-time location and status of users looking for a riding partner.

## Cloud Functions

1. `onRideCompleted`: Updates `eco_stats` and `users` collections. Triggers achievement logic.
2. `onDangerReportCreated`: Broadcasts notifications to nearby cyclists via FCM.
3. `cleanupReports`: Scheduled job to archive old resolved hazards.

## Security Rules

- **Firestore**: User-based access control. Public read for hazards and pit-stops.
- **Storage**: Authenticated uploads with owner-only write access to personal folders.

## Setup Instructions

1. Install Firebase CLI: `npm install -g firebase-tools`
2. Login: `firebase login`
3. Initialize: `firebase init` (Select Firestore, Functions, Storage)
4. Deploy: `firebase deploy`
