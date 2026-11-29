package com.oplus.cota.main.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import f8.d;
import java.util.HashMap;
import java.util.LinkedHashSet;
import ka.i;
import r8.a;
import r8.g0;
import r8.u;
import z7.e;

/* JADX INFO: loaded from: classes.dex */
public final class StartAppService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        i.e(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i10) {
        g0.a("StartAppService", "onStartCommand: " + intent);
        if (intent != null) {
            String stringExtra = intent.getStringExtra("packageName");
            g0.a("StartAppService", "onStartCommand: " + stringExtra);
            if (stringExtra != null) {
                Intent launchIntentForPackage = getApplicationContext().getPackageManager().getLaunchIntentForPackage(stringExtra);
                d dVarE = e.k().m(2).e(stringExtra);
                if (dVarE != null) {
                    LinkedHashSet linkedHashSet = u.f8647a;
                    Context applicationContext = getApplicationContext();
                    i.d(applicationContext, "getApplicationContext(...)");
                    String str = dVarE.f5733b;
                    i.e(str, "packageName");
                    HashMap map = new HashMap();
                    map.put("apps", str);
                    a.a1(applicationContext, "pac_start_app_user_motion", map);
                }
                startActivity(launchIntentForPackage);
            }
        }
        return 2;
    }
}
