package com.diaria.biblia;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.os.Build;

import java.util.Random;

public class VerseReceiver extends BroadcastReceiver {

    String[] versos = {
        "Todo lo puedo en Cristo que me fortalece. | Filipenses 4:13",
        "El Señor es mi pastor; nada me faltará. | Salmos 23:1",
        "Confía en el Señor con todo tu corazón. | Proverbios 3:5",
        "Dios es nuestro amparo y fortaleza. | Salmos 46:1",
        "El amor es paciente, es bondadoso. | 1 Corintios 13:4",
        "No temas, porque yo estoy contigo. | Isaías 41:10",
        "El Señor te bendiga y te guarde. | Números 6:24"
    };

    @Override
    public void onReceive(Context context, Intent intent) {

        int index = new Random().nextInt(versos.length);
        String[] partes = versos[index].split("\\|");

        Notification.Builder builder;

        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(context, "biblia_diaria");
        } else {
            builder = new Notification.Builder(context);
        }

        builder.setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("📖 Biblia Diaria")
            .setContentText(partes[0].trim())
            .setStyle(new Notification.BigTextStyle()
                .bigText(partes[0].trim() + "\n\n" + partes[1].trim()))
            .setAutoCancel(true);

        NotificationManager manager =
            (NotificationManager) context.getSystemService(
                Context.NOTIFICATION_SERVICE
            );

        manager.notify(new Random().nextInt(100000), builder.build());
    }
}0
