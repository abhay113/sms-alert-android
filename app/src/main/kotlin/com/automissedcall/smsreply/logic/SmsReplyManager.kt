package com.automissedcall.smsreply.logic

import android.content.Context
import android.provider.CallLog
import android.telephony.SmsManager
import com.automissedcall.smsreply.data.CallHistoryDao
import com.automissedcall.smsreply.data.CallHistoryEntry
import com.automissedcall.smsreply.data.SettingsManager
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SmsReplyManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val settingsManager: SettingsManager,
    private val callHistoryDao: CallHistoryDao
) {
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    fun handlePotentialMissedCall(number: String) {
        scope.launch {
            val settings = settingsManager.settingsFlow.first()
            if (!settings.enabled) return@launch

            // Apply delay
            if (settings.delayMinutes > 0) {
                delay(settings.delayMinutes * 60 * 1000L)
            }

            // Verify if call is truly missed from CallLog
            if (isMissedCall(number)) {
                if (shouldSendSms(number, settings)) {
                    sendSms(number, settings.message)
                }
            }
        }
    }

    private fun isMissedCall(number: String): Boolean {
        return try {
            val projection = arrayOf(CallLog.Calls.TYPE, CallLog.Calls.NUMBER)
            val selection = "${CallLog.Calls.NUMBER} = ? AND ${CallLog.Calls.TYPE} = ${CallLog.Calls.MISSED_TYPE}"
            val cursor = context.contentResolver.query(
                CallLog.Calls.CONTENT_URI,
                projection,
                selection,
                arrayOf(number),
                "${CallLog.Calls.DATE} DESC LIMIT 1"
            )
            val isMissed = (cursor?.count ?: 0) > 0
            cursor?.close()
            isMissed
        } catch (e: Exception) {
            // Permission might be denied or log not yet updated
            true // Fallback to send anyway if log query fails
        }
    }

    private fun shouldSendSms(number: String, settings: com.automissedcall.smsreply.data.AppSettings): Boolean {
        if (settings.whitelist.contains(number)) return true
        if (settings.excludeUnknown && !isContactSaved(number)) return false
        if (settings.excludeContacts && isContactSaved(number)) return false
        return true
    }

    private fun isContactSaved(number: String): Boolean {
        // Implement contact lookup logic here
        return false // Placeholder
    }

    private fun sendSms(number: String, message: String) {
        try {
            val smsManager = context.getSystemService(SmsManager::class.java)
            smsManager.sendTextMessage(number, null, message, null, null)
            saveHistory(number, message, "SENT")
        } catch (e: Exception) {
            saveHistory(number, message, "FAILED: ${e.message}")
        }
    }

    private fun saveHistory(number: String, message: String, status: String) {
        scope.launch {
            callHistoryDao.insert(
                CallHistoryEntry(
                    phoneNumber = number,
                    timestamp = System.currentTimeMillis(),
                    status = status,
                    messageContent = message
                )
            )
        }
    }
}
