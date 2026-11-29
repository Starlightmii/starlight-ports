package com.opos.process.bridge.server;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.view.e;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import he.a;
import he.b;
import he.c;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessBridgeService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ProcessBridgeLog.d("ProcessBridgeService", "onBind");
        HashMap map = new HashMap();
        String stringExtra = intent.getStringExtra("callingPackage");
        ProcessBridgeLog.d("ProcessBridgeService", "callingPackage:" + stringExtra);
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        getApplicationContext();
        intent.getExtras();
        b bVar = b.f9711g;
        bVar.getClass();
        ProcessBridgeLog.d("ProcessBridgeServer", "getPreLinkInterceptors:");
        Iterator it = bVar.f9712a.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        ProcessBridgeLog.d("ProcessBridgeService", "return ProcessBridgeBinder");
        return new a(getApplicationContext(), map);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        c.f9716b.f9717a.add(this);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        c.f9716b.f9717a.remove(this);
    }
}
