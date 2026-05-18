package com.budakattu.sante.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.telephony.SmsManager
import androidx.core.app.NotificationCompat
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationHelper @Inject constructor(@ApplicationContext context: Context) {
    private val appContext = context.applicationContext
    private val channelId = "order_updates"
    private val channelName = "Order Updates"
    private val notificationManager by lazy { 
        appContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager 
    }

    init {
        createNotificationChannel()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Notifications for order status and OTPs"
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun showNotification(title: String, message: String) {
        val builder = NotificationCompat.Builder(appContext, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setAutoCancel(true)

        notificationManager.notify((System.currentTimeMillis() % Int.MAX_VALUE).toInt(), builder.build())
    }

    fun sendOrderConfirmation(orderId: String, productName: String) {
        val amazonStyleMessage = "Messages: Budakattu Sante - Thank you for shopping with us. Your order #$orderId for $productName is confirmed. Track your package in the app."
        showNotification("Budakattu Sante", amazonStyleMessage)
    }

    fun sendOTPNotification(otp: String) {
        val otpMessage = "Messages: $otp is your login OTP for Budakattu Sante. Do not share it with anyone."
        showNotification("Login Verification", otpMessage)
    }

    fun sendSMS(phoneNumber: String, message: String) {
        try {
            val smsManager: SmsManager? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                appContext.getSystemService(SmsManager::class.java)
            } else {
                @Suppress("DEPRECATION")
                SmsManager.getDefault()
            }
            
            if (smsManager == null) {
                Log.e("NotificationHelper", "SmsManager is null. Cannot send SMS.")
                return
            }

            // Divide message if it's too long
            val parts = smsManager.divideMessage(message)
            if (parts.size > 1) {
                smsManager.sendMultipartTextMessage(phoneNumber, null, parts, null, null)
                Log.d("NotificationHelper", "Multipart SMS sent to $phoneNumber")
            } else {
                smsManager.sendTextMessage(phoneNumber, null, message, null, null)
                Log.d("NotificationHelper", "SMS sent to $phoneNumber")
            }
        } catch (e: Exception) {
            Log.e("NotificationHelper", "Failed to send SMS to $phoneNumber", e)
        }
    }
}
