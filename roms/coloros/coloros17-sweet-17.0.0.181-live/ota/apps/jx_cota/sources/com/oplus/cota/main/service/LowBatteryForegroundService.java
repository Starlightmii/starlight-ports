package com.oplus.cota.main.service;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import r8.g0;
import r8.t;

/* JADX INFO: loaded from: classes.dex */
public class LowBatteryForegroundService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        t.b().f8642i = false;
        stopForeground(true);
        t.b().j = false;
        boolean z10 = g0.f8555a;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        Bundle bundleExtra = intent.getBundleExtra("extra_low_battery");
        if (bundleExtra != null) {
            startForeground(bundleExtra.getInt("extra_notify_id"), (Notification) bundleExtra.getParcelable("extra_notification", Notification.class));
        }
        t.b().j = true;
        boolean z10 = g0.f8555a;
        return 2;
    }
}
