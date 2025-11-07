//package com.example.tasklist.presentation.ui
//
//import android.app.PendingIntent
//import android.content.BroadcastReceiver
//import android.content.Context
//import android.content.Intent
//import android.content.pm.PackageManager
//import androidx.core.app.ActivityCompat
//import androidx.core.app.NotificationCompat
//import androidx.core.app.NotificationManagerCompat
//import android.Manifest
//import android.R
//import com.example.tasklist.MainActivity
//
////показывает уведомление с текстом задачи.
//class AlarmReceiver : BroadcastReceiver() {
//    override fun onReceive(context: Context, intent: Intent) {
//        val taskTitle = intent.getStringExtra("taskTitle") ?: "Задача"
//        sendNotification(context, taskTitle)
//    }
//
//    private fun sendNotification(context: Context, taskTitle: String) {
//        val channelId = "channel_id"
//
//        val notificationIntent = Intent(context, MainActivity::class.java).apply {
//            Intent.setFlags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
//        }
//        val pendingIntent = PendingIntent.getActivity(
//            context,
//            0,
//            notificationIntent,
//            PendingIntent.FLAG_IMMUTABLE
//        )
//
//        val builder = NotificationCompat.Builder(context, channelId)
//            .setSmallIcon(R.drawable.ic_dialog_info)
//            .setContentTitle("Напоминание")
//            .setContentText(taskTitle)
//            .setPriority(NotificationCompat.PRIORITY_HIGH)
//            .setContentIntent(pendingIntent)
//            .setAutoCancel(true)
//
//        with(NotificationManagerCompat.from(context)) {
//            if (ActivityCompat.checkSelfPermission(
//                    context,
//                    Manifest.permission.POST_NOTIFICATIONS
//                ) != PackageManager.PERMISSION_GRANTED
//            ) {
//                return@with
//            }
//            notify(System.currentTimeMillis().toInt(), builder.build())
//        }
//    }
//}
//
