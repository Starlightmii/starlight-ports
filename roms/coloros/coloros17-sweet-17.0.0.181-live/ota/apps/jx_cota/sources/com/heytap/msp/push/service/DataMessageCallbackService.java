package com.heytap.msp.push.service;

import a8.k;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.heytap.mcssdk.utils.d;
import com.heytap.mcssdk.utils.f;
import d7.b;

/* JADX INFO: loaded from: classes.dex */
public class DataMessageCallbackService extends Service implements b {
    @Override // d7.b
    public void a(Context context, f7.b bVar) {
        d.b("Receive DataMessageCallbackService:messageTitle: " + bVar.f5693n + " ------content:" + bVar.f5694o + "------describe:" + bVar.f5695p);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        f.a(new k(13, this, intent));
        return 2;
    }
}
