package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import i4.n;
import i4.q;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f5129b;

    public d(b bVar, int i9) {
        Objects.requireNonNull(bVar);
        this.f5129b = bVar;
        this.f5128a = i9;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i9;
        int i10;
        if (iBinder == null) {
            b bVar = this.f5129b;
            synchronized (bVar.f5109f) {
                i9 = bVar.f5116m;
            }
            if (i9 == 3) {
                bVar.f5123t = true;
                i10 = 5;
            } else {
                i10 = 4;
            }
            n nVar = bVar.f5108e;
            nVar.sendMessage(nVar.obtainMessage(i10, bVar.f5125v.get(), 16));
            return;
        }
        b bVar2 = this.f5129b;
        synchronized (bVar2.f5110g) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                bVar2.f5111h = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new c(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        b bVar3 = this.f5129b;
        int i11 = this.f5128a;
        bVar3.getClass();
        q qVar = new q(bVar3, 0, null);
        n nVar2 = bVar3.f5108e;
        nVar2.sendMessage(nVar2.obtainMessage(7, i11, -1, qVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        b bVar = this.f5129b;
        synchronized (bVar.f5110g) {
            bVar.f5111h = null;
        }
        b bVar2 = this.f5129b;
        int i9 = this.f5128a;
        n nVar = bVar2.f5108e;
        nVar.sendMessage(nVar.obtainMessage(6, i9, 1));
    }
}
