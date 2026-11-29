package com.oplus.ota;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.oplus.ota.enterprise.IOTAAction;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTAApplication f7936a;

    public b(OTAApplication oTAApplication) {
        this.f7936a = oTAApplication;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        l.c("OTAApplication", "onServiceConnected");
        this.f7936a.c = IOTAAction.Stub.asInterface(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        OTAApplication oTAApplication = this.f7936a;
        l.c("OTAApplication", "onServiceDisconnected");
        try {
            IOTAAction iOTAAction = oTAApplication.c;
            if (iOTAAction != null) {
                iOTAAction.unRegisterUpdateObserver();
            }
        } catch (RemoteException e3) {
            e3.printStackTrace();
        }
        oTAApplication.c = null;
    }
}
