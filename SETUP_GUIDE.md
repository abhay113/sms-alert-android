# Auto Missed Call SMS Reply - Setup Guide

This project is a complete Android Application built with Kotlin and Jetpack Compose.

## 1. Prerequisites
- **Android Studio Iguana** or later.
- **JDK 17**.
- An Android device (v10.0+) or Emulator with SIM capability.

## 2. Importing the Project
1. Open Android Studio.
2. Select **File > New > Import Project**.
3. Navigate to the root directory where you generated these files.
4. Let Gradle sync and download dependencies.

## 3. Important Permissions
The app requires several sensitive permissions to function:
- `READ_PHONE_STATE`: To know when a call is incoming.
- `SEND_SMS`: To send the auto-reply.
- `READ_CALL_LOG`: To verify the call was actually missed (avoids replying to answered calls).
- `READ_CONTACTS`: For number exclusion/inclusion logic.

**Note:** On Android 13+, you must also allow **Notifications** to see the background service status.

## 4. Battery Optimization (CRITICAL)
Android's battery saver often kills background services. For reliable performance:
1. Open **Settings** on your phone.
2. Go to **Apps > Auto Missed Call SMS**.
3. Select **Battery**.
4. Set to **Unrestricted**.

## 5. How it Works
1. `PhoneStateReceiver` detects a state change (Ringing -> Idle).
2. `CallDetectionService` wakes up.
3. `SmsReplyManager` waits for the configured delay (e.g., 30s).
4. Logic queries the `CallLog` to ensure the call type is `MISSED`.
5. Logic checks user settings (Exclusions/Whitelist).
6. SMS is sent via `SmsManager`.
7. Event is logged in the **History** screen.

## 6. Testing Instructions
1. Install the app on a phone with an active SIM.
2. Grant all permissions via the app UI.
3. Enable the service using the Home toggle.
4. Use another phone to call the device.
5. **Do NOT answer** the call. Let it ring out or reject it (it counts as missed).
## 7. GitHub Integration Setup
To enable the "Sync to GitHub" feature:
1. Go to [GitHub Developer Settings](https://github.com/settings/developers).
2. Create a new **OAuth App**.
3. Set **Homepage URL** to your App URL.
4. Set **Authorization callback URL** to `<Your App URL>/auth/callback`.
5. Copy the **Client ID** and **Client Secret** into the AI Studio Secrets panel as `GITHUB_CLIENT_ID` and `GITHUB_CLIENT_SECRET`.
6. Users can then click "Connect with GitHub" on the web dashboard to link their account.

## 8. Development URLs
- **Development URL:** `https://ais-dev-vmrzsadgkw4n2lerncg6dr-318804153065.asia-east1.run.app/auth/callback`
- **Shared App URL:** `https://ais-pre-vmrzsadgkw4n2lerncg6dr-318804153065.asia-east1.run.app/auth/callback`
