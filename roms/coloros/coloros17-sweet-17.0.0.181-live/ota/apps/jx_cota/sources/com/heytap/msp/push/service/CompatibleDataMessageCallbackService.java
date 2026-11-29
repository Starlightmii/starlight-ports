package com.heytap.msp.push.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.c;
import com.heytap.mcssdk.utils.d;
import d7.b;

/* JADX INFO: loaded from: classes.dex */
public class CompatibleDataMessageCallbackService extends Service implements b {
    @Override // d7.b
    public final void a(Context context, f7.b bVar) {
        d.b("Receive CompatibleDataMessageCallbackService:messageTitle: " + bVar.f5693n + " ------content:" + bVar.f5694o + "------describe:" + bVar.f5695p);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        PushService.getInstance().innerInit(getApplicationContext());
        c.a(getApplicationContext(), intent, this);
        return 2;
    }
}
