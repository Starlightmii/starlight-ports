package com.google.android.setupcompat.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.setupcompat.ISetupCompatService;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f5939a;

    public d(g gVar) {
        this.f5939a = gVar;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        this.f5939a.c(new f(SetupCompatServiceProvider$State.REBIND_REQUIRED, null));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        this.f5939a.c(new f(SetupCompatServiceProvider$State.SERVICE_NOT_USABLE, null));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        SetupCompatServiceProvider$State setupCompatServiceProvider$State = SetupCompatServiceProvider$State.CONNECTED;
        if (iBinder == null) {
            setupCompatServiceProvider$State = SetupCompatServiceProvider$State.DISCONNECTED;
            Log.w("SucServiceProvider", "Binder is null when onServiceConnected was called!");
        }
        this.f5939a.c(new f(setupCompatServiceProvider$State, ISetupCompatService.Stub.asInterface(iBinder)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f5939a.c(new f(SetupCompatServiceProvider$State.DISCONNECTED, null));
    }
}
