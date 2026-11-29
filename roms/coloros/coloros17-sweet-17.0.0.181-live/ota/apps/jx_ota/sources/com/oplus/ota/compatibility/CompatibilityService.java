package com.oplus.ota.compatibility;

import aa.e;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class CompatibilityService extends Service {
    public static ExecutorService c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f7937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CompatibilityService f7938b = this;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        l.c("CompatibilityService", "CompatibilityService onCreate");
        c = Executors.newSingleThreadExecutor();
        this.f7937a = new e(this, Looper.getMainLooper(), 8);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        l.c("CompatibilityService", "CompatibilityService onDestroy");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        if (intent == null) {
            return 2;
        }
        String action = intent.getAction();
        l.g("CompatibilityService", "CompatibilityService onStartCommand action=" + action);
        if (action == "oplus.intent.action.OTA_COMPABILITY_SEARCH") {
            if (this.f7937a.hasMessages(101)) {
                this.f7937a.removeMessages(101);
            }
            this.f7937a.sendEmptyMessage(101);
        }
        return 2;
    }
}
