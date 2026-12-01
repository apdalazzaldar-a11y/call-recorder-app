package com.example.callrecorder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.telephony.TelephonyManager
import android.util.Log

class CallStateReceiver : BroadcastReceiver() {

    companion object {
        private const val TAG = "CallStateReceiver"
        var lastState: String = TelephonyManager.EXTRA_STATE_IDLE
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == TelephonyManager.ACTION_PHONE_STATE_CHANGED) {
            val stateStr = intent.getStringExtra(TelephonyManager.EXTRA_STATE)
            val incomingNumber = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)
            Log.d(TAG, "Phone state changed: $stateStr, Number: $incomingNumber")

            if (stateStr == null) return

            if (stateStr == TelephonyManager.EXTRA_STATE_OFFHOOK) {
                // Call is active (started)
                if (lastState != TelephonyManager.EXTRA_STATE_OFFHOOK) {
                    lastState = stateStr
                    startRecordingService(context, incomingNumber ?: "Unknown")
                }
            } else if (stateStr == TelephonyManager.EXTRA_STATE_IDLE) {
                // Call ended
                if (lastState != TelephonyManager.EXTRA_STATE_IDLE) {
                    lastState = stateStr
                    stopRecordingService(context)
                }
            } else if (stateStr == TelephonyManager.EXTRA_STATE_RINGING) {
                lastState = stateStr
            }
        }
    }

    private fun startRecordingService(context: Context, phoneNumber: String) {
        val intent = Intent(context, CallRecordingService::class.java).apply {
            action = "ACTION_START_RECORDING"
            putExtra("PHONE_NUMBER", phoneNumber)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
    }

    private fun stopRecordingService(context: Context) {
        val intent = Intent(context, CallRecordingService::class.java).apply {
            action = "ACTION_STOP_RECORDING"
        }
        context.startService(intent)
    }
}
