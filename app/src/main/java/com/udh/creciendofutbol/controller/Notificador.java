package com.udh.creciendofutbol.controller;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import com.udh.creciendofutbol.R;

public class Notificador {

    private static final String CANAL = "partidos";

    private Notificador() { }

    /** Aviso local de un partido programado. Si no hay permiso, no hace nada. */
    public static void avisarPartido(Context ctx, String local, String visitante,
                                     String fecha, String hora) {
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(
                ctx, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        NotificationManager nm =
                (NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE);
        nm.createNotificationChannel(new NotificationChannel(
                CANAL, ctx.getString(R.string.canal_partidos), NotificationManager.IMPORTANCE_DEFAULT));

        NotificationCompat.Builder b = new NotificationCompat.Builder(ctx, CANAL)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(ctx.getString(R.string.notif_titulo))
                .setContentText(ctx.getString(R.string.notif_texto, local, visitante, fecha, hora))
                .setAutoCancel(true);
        nm.notify((int) System.currentTimeMillis(), b.build());
    }
}