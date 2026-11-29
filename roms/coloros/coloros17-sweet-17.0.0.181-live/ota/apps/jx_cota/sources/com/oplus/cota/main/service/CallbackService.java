package com.oplus.cota.main.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;
import e8.a;

/* JADX INFO: loaded from: classes.dex */
public class CallbackService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Messenger f5270a = new Messenger(new a());

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f5270a.getBinder();
    }
}
