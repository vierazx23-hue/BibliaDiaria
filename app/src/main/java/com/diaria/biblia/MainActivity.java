package com.diaria.biblia;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;

public class MainActivity extends Activity {

    private static final String CHANNEL = "biblia_diaria";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        crearCanal();

        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission("android.permission.POST_NOTIFICATIONS")
            != android.content.pm.PackageManager.PERMISSION_GRANTED) {

            requestPermissions(
                new String[]{"android.permission.POST_NOTIFICATIONS"}, 100
            );

        } else {
            iniciarBiblia();
        }
    }

    @Override
    public void onRequestPermissionsResult(
        int requestCode, String[] permissions, int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 100 &&
            grantResults.length > 0 &&
            grantResults[0] == 0) {
            iniciarBiblia();
        }
    }

    private void crearCanal() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel channel = new NotificationChannel(
                CHANNEL,
                "Biblia Diaria",
                NotificationManager.IMPORTANCE_HIGH
            );

            getSystemService(NotificationManager.class)
                .createNotificationChannel(channel);
        }
    }

    private void iniciarBiblia() {

        boolean primeraVez = getPreferences(0)
            .getBoolean("iniciada", false);

        if (!primeraVez) {
            enviarVersiculo();
            getPreferences(0).edit()
                .putBoolean("iniciada", true).apply();
        }

        AlarmManager alarm = (AlarmManager)
            getSystemService(Context.ALARM_SERVICE);

        Intent intent = new Intent(this, VerseReceiver.class);

        PendingIntent pending = PendingIntent.getBroadcast(
            this, 1, intent,
            PendingIntent.FLAG_UPDATE_CURRENT |
            PendingIntent.FLAG_IMMUTABLE
        );

        alarm.setInexactRepeating(
            AlarmManager.ELAPSED_REALTIME_WAKEUP,
            SystemClock.elapsedRealtime() + 3 * 60 * 60 * 1000L,
            3 * 60 * 60 * 1000L,
            pending
        );
    }

    private void enviarVersiculo() {
        Intent intent = new Intent(this, VerseReceiver.class);
        sendBroadcast(intent);
    }
}0
