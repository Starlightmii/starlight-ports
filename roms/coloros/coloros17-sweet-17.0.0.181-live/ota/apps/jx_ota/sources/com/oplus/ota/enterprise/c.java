package com.oplus.ota.enterprise;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import com.oplus.ota.enterprise.download.EnterpriseDownloadInfo;
import com.oplus.ota.enterprise.download.IEnterpriseDownloadStub;
import ec.f;
import hg.k;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends IOTAAction.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnterpriseOTAService f7995a;

    public c(EnterpriseOTAService enterpriseOTAService) {
        this.f7995a = enterpriseOTAService;
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void cancelDownload() {
        l.i("EnterpriseOTAService", "cancelDownload");
        EnterpriseOTAService enterpriseOTAService = this.f7995a;
        oc.a.j(enterpriseOTAService.f7983e, 0L);
        oc.a.l(1, enterpriseOTAService.f7983e);
        com.oplus.ota.enterprise.download.b bVar = enterpriseOTAService.f7986h;
        bVar.getClass();
        l.c("EnterpriseDownloadManager", "cancelDownload");
        IEnterpriseDownloadStub iEnterpriseDownloadStub = (IEnterpriseDownloadStub) bVar.c;
        if (iEnterpriseDownloadStub != null) {
            try {
                iEnterpriseDownloadStub.cancel();
            } catch (RemoteException e3) {
                l.d("EnterpriseDownloadManager", "" + e3);
            }
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void pauseDownload() {
        l.i("EnterpriseOTAService", "pauseDownload");
        EnterpriseOTAService enterpriseOTAService = this.f7995a;
        oc.a.l(4, enterpriseOTAService.f7983e);
        com.oplus.ota.enterprise.download.b bVar = enterpriseOTAService.f7986h;
        if (((IEnterpriseDownloadStub) bVar.c) != null) {
            try {
                l.c("EnterpriseDownloadManager", "manual download pause, manual pause!");
                ((IEnterpriseDownloadStub) bVar.c).pause();
            } catch (RemoteException e3) {
                l.d("EnterpriseDownloadManager", "" + e3);
            }
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void rebootToSwitchSlot() {
        l.c("EnterpriseOTAService", "reboot to install...");
        EnterpriseOTAService enterpriseOTAService = this.f7995a;
        if (oc.a.e(enterpriseOTAService.f7983e) == 12) {
            Context context = enterpriseOTAService.f7983e;
            try {
                f.i().o();
                try {
                    oc.a.l(13, context);
                    PowerManager powerManager = (PowerManager) context.getSystemService("power");
                    l.c("EnterpriseUtil", "rebootToUpdate normal");
                    powerManager.reboot("System update success");
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } catch (Exception e10) {
                l.c("EnterpriseUtil", "rebootToUpdate exception");
                e10.printStackTrace();
            }
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final boolean registerUpdateObserver(IObserver iObserver) {
        l.i("EnterpriseOTAService", "registerUpdateObserver");
        EnterpriseOTAService.f7979t = iObserver;
        if (iObserver == null) {
            l.i("EnterpriseOTAService", "mEntryObserver == null");
            return false;
        }
        l.i("EnterpriseOTAService", "mEntryObserver != null ,mEntryObserver = " + EnterpriseOTAService.f7979t);
        return false;
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void startABUpdate() {
        EnterpriseOTAService enterpriseOTAService = this.f7995a;
        sc.b.e(enterpriseOTAService.f7983e).a();
        if (k.c(enterpriseOTAService.f7983e)) {
            oc.a.l(8, enterpriseOTAService.f7983e);
            sc.b.e(enterpriseOTAService.f7983e).h();
            enterpriseOTAService.b();
        } else {
            oc.a.a(enterpriseOTAService.f7983e);
            sc.a.b(enterpriseOTAService.f7983e);
            EnterpriseOTAService.a(enterpriseOTAService);
        }
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void startDownload(int i9) {
        l.i("EnterpriseOTAService", "startDownload");
        EnterpriseOTAService enterpriseOTAService = this.f7995a;
        g.M2(enterpriseOTAService.f7983e, "download_job", true);
        EnterpriseDownloadInfo enterpriseDownloadInfoB = oc.a.b(enterpriseOTAService.f7983e);
        enterpriseDownloadInfoB.f8003g = i9;
        if (enterpriseDownloadInfoB.c == enterpriseDownloadInfoB.d) {
            l.i("EnterpriseOTAService", "info.downloadedSize == info.totalSize");
            return;
        }
        a.a.J(enterpriseOTAService.f7983e);
        enterpriseOTAService.f7986h.h(enterpriseDownloadInfoB);
        oc.a.l(2, enterpriseOTAService.f7983e);
        oc.a.i(0, enterpriseOTAService.f7983e);
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void startInstall(boolean z10) {
        l.i("EnterpriseOTAService", "startInstall");
        this.f7995a.f7982b.sendEmptyMessage(110);
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void startQueryUpdate(String str) {
        l.i("EnterpriseOTAService", "startQueryUpdate");
        EnterpriseOTAService enterpriseOTAService = this.f7995a;
        enterpriseOTAService.f7988j = false;
        Message messageObtainMessage = enterpriseOTAService.f7982b.obtainMessage();
        messageObtainMessage.what = 101;
        Bundle bundle = new Bundle();
        bundle.putString("verifyCode", str);
        messageObtainMessage.setData(bundle);
        enterpriseOTAService.f7982b.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.ota.enterprise.IOTAAction
    public final void unRegisterUpdateObserver() {
        l.i("EnterpriseOTAService", "unRegisterUpdateObserver");
        EnterpriseOTAService.f7979t = null;
    }
}
