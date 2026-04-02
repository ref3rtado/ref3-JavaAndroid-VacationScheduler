package com.example.D308.Relay;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;


public class NotificationScheduler {

    private static final int END_VACATION_OFFSET = 2000;
    private static final int EXCURSION_OFFSET = 4000;

    //Trigger alert in 30 seconds if true
    private static Boolean testAlert = false;

    // Vacation Alerts
    public static void scheduleVacationAlert(
            Context context,
            String name,
            long id,
            String startDate,
            String endDate){

        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        //AlertEntity entity = AlertEntity.VACATION;

        if (alarmManager == null) return;
        if (testAlert){
            long testStartTrigger = testTriggerThirtySec();
            long testEndTrigger = testTriggerThirtySec() + 30_000;
            PendingIntent testStart = buildAlertPendingIntent(
                    context, id, name, true
            );
            PendingIntent testEnd = buildAlertPendingIntent(
                    context, (id + END_VACATION_OFFSET), name, false
            );
            alarmManager.set(AlarmManager.RTC_WAKEUP, testStartTrigger, testStart);
            alarmManager.set(AlarmManager.RTC_WAKEUP, testEndTrigger, testEnd);
        }
        else{
            long startTimeMs = convertDateToMs(startDate);
            long endTimeMs = convertDateToMs(endDate);
            PendingIntent startAlert = buildAlertPendingIntent(
                    context, id, name, true
            );
            PendingIntent endAlert = buildAlertPendingIntent(
                    context, (id + END_VACATION_OFFSET), name, false
            );
            alarmManager.set(AlarmManager.RTC_WAKEUP, startTimeMs, startAlert);
            alarmManager.set(AlarmManager.RTC_WAKEUP, endTimeMs, endAlert);
        }

    }

    public static void cancelVacationAlert(
            Context context,
            String name,
            long id){
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        PendingIntent startAlert = buildAlertPendingIntent(context, id, name, true);
        PendingIntent endAlert = buildAlertPendingIntent(context, id, name, false);

        if (alarmManager != null) {
            alarmManager.cancel(startAlert);
            alarmManager.cancel(endAlert);
        }
        startAlert.cancel();
        endAlert.cancel();
    }

    //Excursion Alerts
    public static void scheduleExcursionAlert(
            Context context,
            String name,
            long id,
            String startDate
    ){
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (alarmManager == null) return;

        if (testAlert){
            long testStartTrigger = testTriggerThirtySec();
            PendingIntent testStart = buildAlertPendingIntent(
                    context, (id + EXCURSION_OFFSET), name, true
            );
            alarmManager.set(AlarmManager.RTC_WAKEUP, testStartTrigger, testStart);
        }
        else{
            long startTimeMs = convertDateToMs(startDate);
            PendingIntent startAlert = buildAlertPendingIntent(
                    context, (id + EXCURSION_OFFSET), name, true
            );
            alarmManager.set(AlarmManager.RTC_WAKEUP, startTimeMs, startAlert);
        }
    }

    public static void cancelExcursionAlert(
            Context context,
            String name,
            long id){
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        PendingIntent startAlert = buildAlertPendingIntent(
                context, (id + EXCURSION_OFFSET), name, true);

        if (alarmManager != null) {
            alarmManager.cancel(startAlert);
        }
        startAlert.cancel();
    }

    private static PendingIntent buildAlertPendingIntent(
            Context context,
            long id,
            String name,
            boolean isStart
    ){
        Intent intent = new Intent(context, AlertReceiver.class);
        intent.putExtra(AlertReceiver.EXTRA_ID, id);
        intent.putExtra(AlertReceiver.EXTRA_NAME, name);
        intent.putExtra(AlertReceiver.EXTRA_IS_START, isStart);

        int requestCode = (int) id;

        // Need both for Android 8.0
        int flags = PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE;

        return PendingIntent.getBroadcast(context, requestCode, intent, flags);
    }

    //9AM (Local)
    private static long convertDateToMs(String startDate){
        final String TAG = "ConvertDateToMs";
        Log.d(TAG, "Convert date: " + startDate);
        LocalDate date = LocalDate.parse(startDate, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        LocalDateTime nineAm = date.atTime(LocalTime.of(9, 0));
        return nineAm.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    // TEST method
    private static long testTriggerThirtySec(){
        return System.currentTimeMillis() + 30_000;
    }
}
