package com.oplus.systemui.plugins.r8;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class nr implements ServiceConnection {
    public final /* synthetic */ int a;
    public final /* synthetic */ rr b;

    public /* synthetic */ nr(rr rrVar, int i) {
        this.a = i;
        this.b = rrVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pr prVar = null;
        pr prVar2 = null;
        ir irVar = null;
        switch (this.a) {
            case 0:
                rr rrVar = this.b;
                int i = mr.a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof pr)) {
                        lr lrVar = new lr();
                        lrVar.a = iBinder;
                        prVar = lrVar;
                    } else {
                        prVar = (pr) iInterfaceQueryLocalInterface;
                    }
                }
                rrVar.a = prVar;
                try {
                    iBinder.linkToDeath(this.b.i, 0);
                    break;
                } catch (RemoteException unused) {
                    Log.e("IDHelper", "1028");
                }
                synchronized (this.b.d) {
                    this.b.d.notify();
                    break;
                }
                return;
            case 1:
                rr rrVar2 = this.b;
                if (iBinder == null) {
                    String str = hr.a;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface(hr.a);
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof ir)) {
                        gr grVar = new gr();
                        grVar.a = iBinder;
                        irVar = grVar;
                    } else {
                        irVar = (ir) iInterfaceQueryLocalInterface2;
                    }
                }
                rrVar2.a = irVar;
                try {
                    iBinder.linkToDeath(this.b.i, 0);
                    break;
                } catch (RemoteException unused2) {
                    Log.e("IDHelper", "1028");
                }
                synchronized (this.b.d) {
                    this.b.d.notify();
                    break;
                }
                return;
            default:
                rr rrVar3 = this.b;
                int i2 = mr.a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface3 = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
                    if (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof pr)) {
                        lr lrVar2 = new lr();
                        lrVar2.a = iBinder;
                        prVar2 = lrVar2;
                    } else {
                        prVar2 = (pr) iInterfaceQueryLocalInterface3;
                    }
                }
                rrVar3.a = prVar2;
                try {
                    iBinder.linkToDeath(this.b.i, 0);
                    break;
                } catch (RemoteException unused3) {
                    Log.e("IDHelper", "1028");
                }
                synchronized (this.b.d) {
                    this.b.d.notify();
                    break;
                }
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.a) {
            case 0:
                this.b.a = null;
                break;
            case 1:
                this.b.a = null;
                break;
            default:
                this.b.a = null;
                break;
        }
    }
}
