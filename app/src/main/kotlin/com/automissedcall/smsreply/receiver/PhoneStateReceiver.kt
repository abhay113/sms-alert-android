package com.automissedcall.smsreply.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import com.automissedcall.smsreply.service.CallDetectionService
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PhoneStateReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == TelephonyManager.ACTION_PHONE_STATE_CHANGED) {
            val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE)
            val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)

            // We start the service to handle the state transition and logic
            val serviceIntent = Intent(context, CallDetectionService::class.java).apply {
                putExtra("state", state)
                putExtra("number", incomingNumber)
            }
            context.startForegroundService(serviceIntent)
        }
    }
}
