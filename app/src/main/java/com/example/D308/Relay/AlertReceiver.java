package com.example.D308.Relay;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import androidx.core.app.NotificationCompat;

import com.example.D308.R;

public class AlertReceiver extends BroadcastReceiver {
    public final static String EXTRA_ID =
            "com.example.D308.Relay.EXTRA_ID";
    public final static String EXTRA_NAME =
            "com.example.D308.Relay.EXTRA_NAME";
    public final static String EXTRA_IS_START =
            "com.example.D308.Relay.EXTRA_IS_START";


    private static final String CHANNEL_ID = "NOTIFICATION_CHANNEL";

    @Override
    public void onReceive(Context context, Intent intent){
        final String TAG = "Alert onReceive";
        Log.d(TAG, "Receiver firing");
        long id = intent.getLongExtra(EXTRA_ID, -1);
        String name = intent.getStringExtra(EXTRA_NAME);
        boolean isStart = intent.getBooleanExtra(EXTRA_IS_START, true);

        NotificationManager nm = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        if (nm == null){
            Log.d(TAG, "Notification Manager is null");
            return;
        }

        NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Vacation & Excursion Alerts",
                NotificationManager.IMPORTANCE_DEFAULT
        );
        nm.createNotificationChannel(channel);

        String title;
        String text;

        if (isStart){
            title = (id < 4001L) ? "Time for your vacation!" :
                    "You have an excursion today";
            text = (id < 4001L) ? ("Starting today: " + name) : ("Get ready for: " + name);
        }
        else {
            title = "Time to wrap up your vacation!";
            text = name + " is ending today";
        }


        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.baseline_notifications_24)
                .setContentTitle(title)
                .setContentText(text)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        int notificationId = (int) id;
        nm.notify(notificationId, builder.build());
    }

}
