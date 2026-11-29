package com.oplus.ota.service;

import android.os.RemoteException;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTAService f8115a;

    public h(OTAService oTAService) {
        this.f8115a = oTAService;
    }

    public final void a(float f3) {
        l.c("OTAService", "SotaProgressUpdated ,progress=" + f3);
        ic.f.f9938f.r(9, "update_state");
        ic.f.f9938f.n("sota_update_progress_float", f3);
        if (ic.f.f9938f.c("have_manually_download", false)) {
            hd.g.j(this.f8115a.f8096i).p();
        }
        IStatusObserver iStatusObserver = this.f8115a.f8098p;
        if (iStatusObserver != null) {
            try {
                iStatusObserver.abUpdateProgress(f3);
            } catch (RemoteException unused) {
                l.d("OTAService", "onSotaProgressUpdated RemoteException error");
            }
        }
    }

    public final void b(float f3) {
        l.c("OTAService", "SotaUpdateFinalizing ,progress=" + f3);
        float f10 = f3 / 2.0f;
        l.c("OTAService", "need thermal delay reboot, reserve 10% progress for delay, current progress:" + f10);
        ic.f.f9938f.r(11, "update_state");
        ic.f.f9938f.n("sota_finalizing_progress_float", f10);
        if (ic.f.f9938f.c("have_manually_download", false)) {
            hd.g.j(this.f8115a.f8096i).m();
        }
        IStatusObserver iStatusObserver = this.f8115a.f8098p;
        if (iStatusObserver != null) {
            try {
                iStatusObserver.abUpdateFinalizing(f10);
            } catch (RemoteException unused) {
                l.d("OTAService", "onSotaUpdateFinalizing RemoteException error");
            }
        }
    }
}
