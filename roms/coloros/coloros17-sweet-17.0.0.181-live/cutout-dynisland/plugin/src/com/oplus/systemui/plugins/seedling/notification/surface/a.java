package com.oplus.systemui.plugins.seedling.notification.surface;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;
import com.oplus.systemui.plugins.common.util.o;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ServiceConnection {
    public final /* synthetic */ b a;

    public a(b bVar) {
        this.a = bVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder binder) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        o.t("Notification", "IntentMessenger", "[onServiceConnected] " + binder + ", componentName=" + componentName);
        b bVar = this.a;
        synchronized (bVar.i) {
            bVar.g = new Messenger(binder);
            bVar.i.notifyAll();
            Unit unit = Unit.a;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        o.t("Notification", "IntentMessenger", "[onServiceDisconnected] componentName=" + componentName);
        b bVar = this.a;
        synchronized (bVar.i) {
            bVar.g = null;
            Unit unit = Unit.a;
        }
        this.a.j.set(0);
        b.b(this.a);
    }
}
