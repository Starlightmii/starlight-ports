package ld;

import com.oplus.ota.enterprise.IObserver;
import com.oplus.otaui.enterprise.ui.EnterpriseDownloadActivity;
import java.util.ArrayList;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends IObserver.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnterpriseDownloadActivity f11456a;

    public c(EnterpriseDownloadActivity enterpriseDownloadActivity) {
        this.f11456a = enterpriseDownloadActivity;
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateError(int i9) {
        dc.a.m(i9, "abUpdateError: ", "EnterpriseDownloadActivity");
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(10);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateFinalizing(float f3) {
        l.c("EnterpriseDownloadActivity", "abUpdateFinalizing: ");
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(11);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateLowMemory() {
        l.c("EnterpriseDownloadActivity", "abUpdateLowMemory: ");
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        EnterpriseDownloadActivity enterpriseDownloadActivity = this.f11456a;
        enterpriseDownloadActivity.t0(7);
        enterpriseDownloadActivity.Q.post(new b(this, 2));
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateProgress(float f3) {
        l.c("EnterpriseDownloadActivity", "abUpdateProgress: ");
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(9);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateSuccess() {
        l.c("EnterpriseDownloadActivity", "abUpdateSuccess: ");
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(12);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateVerifying(float f3) {
        l.c("EnterpriseDownloadActivity", "abUpdateVerifying: ");
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(18);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateWaiting() {
        l.c("EnterpriseDownloadActivity", "abUpdateWaiting: ");
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(7);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void downloadError() {
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(3);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void downloadFailed(int i9) {
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        EnterpriseDownloadActivity enterpriseDownloadActivity = this.f11456a;
        enterpriseDownloadActivity.t0(3);
        if (i9 != 1013) {
            return;
        }
        enterpriseDownloadActivity.Q.post(new b(this, 1));
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void downloadFinished(boolean z10) {
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(6);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void downloadPause(int i9) {
        dc.a.v(i9, "downloadPause reason = ", "EnterpriseDownloadActivity");
        EnterpriseDownloadActivity enterpriseDownloadActivity = this.f11456a;
        if (i9 == -8 || i9 == -6 || i9 == -7) {
            enterpriseDownloadActivity.Q.post(new b(this, 0));
        }
        if (i9 == -5) {
            ArrayList arrayList = EnterpriseDownloadActivity.T;
            enterpriseDownloadActivity.t0(4);
        } else {
            ArrayList arrayList2 = EnterpriseDownloadActivity.T;
            enterpriseDownloadActivity.t0(5);
        }
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void hasUpdate(int i9) {
        dc.a.v(i9, "hasUpdate=", "EnterpriseDownloadActivity");
        EnterpriseDownloadActivity enterpriseDownloadActivity = this.f11456a;
        if (enterpriseDownloadActivity.isFinishing() || enterpriseDownloadActivity.isDestroyed()) {
            l.c("EnterpriseDownloadActivity", "the activity is recoveryed, don`t handle this");
        } else {
            enterpriseDownloadActivity.Q.removeMessages(100001);
            enterpriseDownloadActivity.Q.sendEmptyMessage(i9);
        }
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void showVerifyResult(int i9, int i10) {
        this.f11456a.Q.sendEmptyMessage(i10);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void update() {
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(2);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void updateLoading() {
        l.c("EnterpriseDownloadActivity", "updateLoading: ");
        ArrayList arrayList = EnterpriseDownloadActivity.T;
        this.f11456a.t0(8);
    }
}
