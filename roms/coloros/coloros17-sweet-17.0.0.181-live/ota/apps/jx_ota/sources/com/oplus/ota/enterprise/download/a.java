package com.oplus.ota.enterprise.download;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f8015a;

    public a(b bVar) {
        this.f8015a = bVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IEnterpriseDownloadStub iEnterpriseDownloadStubAsInterface = IEnterpriseDownloadStub.Stub.asInterface(iBinder);
        b bVar = this.f8015a;
        bVar.c = iEnterpriseDownloadStubAsInterface;
        com.oplus.ota.enterprise.b bVar2 = (com.oplus.ota.enterprise.b) bVar.d;
        if (bVar2 != null) {
            try {
                iEnterpriseDownloadStubAsInterface.registerObserver("OTAEnterprise", bVar2);
            } catch (RemoteException e3) {
                e3.printStackTrace();
            }
        }
        if (((EnterpriseDownloadInfo) bVar.f8019e) != null) {
            l.c("EnterpriseDownloadManager", "DownloadService ready, start download pending info.");
            try {
                ((IEnterpriseDownloadStub) bVar.c).start((EnterpriseDownloadInfo) bVar.f8019e);
            } catch (RemoteException e10) {
                e10.printStackTrace();
            }
            bVar.f8019e = null;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        b bVar = this.f8015a;
        if (((com.oplus.ota.enterprise.b) bVar.d) != null) {
            try {
                ((IEnterpriseDownloadStub) bVar.c).unregisterObserver("OTAEnterprise");
            } catch (RemoteException e3) {
                e3.printStackTrace();
            }
        }
        bVar.c = null;
    }
}
