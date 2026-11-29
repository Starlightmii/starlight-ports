package com.oplus.ota.shelf;

import android.app.Service;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import defpackage.bc;
import defpackage.cc;
import defpackage.dc;
import defpackage.ye;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class RUSShelfService extends Service {
    public dc a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ye.k(this);
        if (this.a == null) {
            dc dcVar = new dc();
            dcVar.attachInterface(dcVar, "com.oplus.ota.shelf.IShelfCtrl");
            dcVar.e = true;
            dcVar.a = this;
            bc bcVarF = bc.f(this);
            dcVar.b = bcVarF;
            bcVarF.g = dcVar;
            HandlerThread handlerThread = new HandlerThread("rus_sota_update");
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            if (looper != null) {
                dcVar.d = new cc(dcVar, looper);
            }
            dcVar.c = new HashMap();
            VarHandle.storeStoreFence();
            this.a = dcVar;
        }
        return this.a;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        stopSelf();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        if (this.a != null) {
            this.a = null;
        }
        return super.onUnbind(intent);
    }
}
