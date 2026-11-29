package androidx.core.app;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import defpackage.m8;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class JobIntentService extends Service {
    public m8 a;

    static {
        new HashMap();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.a.getBinder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        m8 m8Var = new m8(this);
        m8Var.b = new Object();
        m8Var.a = this;
        VarHandle.storeStoreFence();
        this.a = m8Var;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        return 2;
    }
}
