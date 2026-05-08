package com.automissedcall.smsreply.service

import android.app.Notification
import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.telephony.TelephonyManager
import androidx.core.app.NotificationCompat
import com.automissedcall.smsreply.R
import com.automissedcall.smsreply.logic.SmsReplyManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class CallDetectionService : Service() {

    @Inject
    lateinit var smsReplyManager: SmsReplyManager

    companion object {
        private const val NOTIFICATION_ID = 1
        private var lastState = TelephonyManager.EXTRA_STATE_IDLE
        private var ringNumber: String? = null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(NOTIFICATION_ID, createNotification())

        val state = intent?.getStringExtra("state")
        val number = intent?.getStringExtra("number")

        if (state != null) {
            handleStateChange(state, number)
        }

        return START_STICKY
    }

    private fun handleStateChange(state: String, number: String?) {
        when (state) {
            TelephonyManager.EXTRA_STATE_RINGING -> {
                ringNumber = number
            }
            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                // Call was answered or placed
                ringNumber = null 
            }
            TelephonyManager.EXTRA_STATE_IDLE -> {
                // If it was ringing and now it's idle without offhook, it's potentially a missed call
                if (lastState == TelephonyManager.EXTRA_STATE_RINGING && ringNumber != null) {
                    smsReplyManager.handlePotentialMissedCall(ringNumber!!)
                }
                ringNumber = null
            }
        }
        lastState = state
    }

    private fun createNotification(): Notification {
        return NotificationCompat.Builder(this, "SERVICE_CHANNEL")
            .setContentTitle("Auto SMS Reply Active")
            .setContentText("Monitoring for missed calls...")
            .setSmallIcon(android.R.drawable.stat_notify_chat)
            .build()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
