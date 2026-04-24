package com.example.kolokvvezbe;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

public class ProveraService extends Service {

    private Handler handler;
    private Runnable runnable;

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId){
        handler = new Handler(Looper.getMainLooper());
        runnable = new Runnable() {
            @Override
            public void run() {
                boolean fabCrven = getSharedPreferences("app_prefs", Context.MODE_PRIVATE).getBoolean("fab_crven", false);

                if(fabCrven){
                    posaljiNotifikaciju();
                    getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                            .edit()
                            .putBoolean("korisnici_zuti", true)
                            .apply();
                }
                handler.postDelayed(this, 15000);
            }
        };
        handler.post(runnable);

        return START_STICKY;
    }

    private void posaljiNotifikaciju(){
        android.app.NotificationManager manager = (android.app.NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        String channelId = "kanal_id";

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            android.app.NotificationChannel channel = new android.app.
                    NotificationChannel(channelId, "kanal", NotificationManager.IMPORTANCE_DEFAULT);
            manager.createNotificationChannel(channel);

        }

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, channelId).setContentTitle("Upozorenje!")
                .setContentText("Crveno je!").setSmallIcon(android.R.drawable.ic_dialog_info);

        manager.notify(1, builder.build());

    }


}