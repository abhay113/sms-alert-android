package com.automissedcall.smsreply.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.automissedcall.smsreply.service.CallDetectionService

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val serviceIntent = Intent(context, CallDetectionService::class.java)
            context.startForegroundService(serviceIntent)
        }
    }
}
