package com.example.shopapp.notifications

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import android.util.Log

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(message: RemoteMessage) {
        Log.d("FCM", "Message: ${message.notification?.body}")
    }

    override fun onNewToken(token: String) {
        Log.d("FCM", "New token: $token")
    }
}
