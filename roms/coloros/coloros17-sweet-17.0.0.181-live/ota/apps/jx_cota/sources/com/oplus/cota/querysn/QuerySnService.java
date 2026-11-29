package com.oplus.cota.querysn;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.OplusUsageManager;
import ka.i;
import l8.f;
import l8.g;
import r8.a;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class QuerySnService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f5285a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        f fVar = this.f5285a;
        if (fVar != null) {
            fVar.cancel();
        }
        this.f5285a = null;
        super.onDestroy();
        g0.a("QuerySerialNumber", "QuerySnService.onDestroy()");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        g0.a("QuerySerialNumber", "QuerySnService.onStartCommand()");
        if (intent == null) {
            return 2;
        }
        String stringExtra = intent.getStringExtra("pcba");
        Bundle componentSerialNumber = OplusUsageManager.getOplusUsageManager().getComponentSerialNumber();
        if (componentSerialNumber.containsKey("screen0") && componentSerialNumber.containsKey("battery0") && componentSerialNumber.containsKey("camera0")) {
            i.b(stringExtra);
            if (stringExtra.length() != 0) {
                if (!a.H0(getApplicationContext())) {
                    g0.a("QuerySerialNumber", "network unavailable, stop querying from server");
                    Bundle bundle = new Bundle();
                    bundle.putInt("result", -1);
                    OplusUsageManager.getOplusUsageManager().notifySnQueryCompleted(bundle);
                    ra.i.f8717f = true;
                    return 2;
                }
                componentSerialNumber.putString("pcba", stringExtra);
                componentSerialNumber.putString("token", intent.getStringExtra("token"));
                f fVar = new f(this);
                this.f5285a = fVar;
                fVar.start();
                g0.a("QuerySerialNumber", "start query sn from server on a new thread");
                new g(this, componentSerialNumber).start();
                return 2;
            }
        }
        g0.a("QuerySerialNumber", "read component sn or pcba failed, stop querying from server");
        Bundle bundle2 = new Bundle();
        bundle2.putInt("result", -3);
        OplusUsageManager.getOplusUsageManager().notifySnQueryCompleted(bundle2);
        ra.i.f8717f = true;
        return 2;
    }
}
