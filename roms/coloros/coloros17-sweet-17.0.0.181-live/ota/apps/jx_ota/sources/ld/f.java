package ld;

import com.oplus.ota.enterprise.IObserver;
import com.oplus.otaui.enterprise.ui.EnterpriseEntryActivity;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends IObserver.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnterpriseEntryActivity f11460a;

    public f(EnterpriseEntryActivity enterpriseEntryActivity) {
        this.f11460a = enterpriseEntryActivity;
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateError(int i9) {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateFinalizing(float f3) {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateLowMemory() {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateProgress(float f3) {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateSuccess() {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateVerifying(float f3) {
        l.c("EnterpriseEntryActivity", "abUpdateVerifying: ");
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void abUpdateWaiting() {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void downloadError() {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void downloadFailed(int i9) {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void downloadFinished(boolean z10) {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void downloadPause(int i9) {
        l.c("EnterpriseEntryActivity", "StateObserver : ");
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void hasUpdate(int i9) {
        l.c("EnterpriseEntryActivity", "StateObserver : hasUpdate");
        EnterpriseEntryActivity enterpriseEntryActivity = this.f11460a;
        enterpriseEntryActivity.I.removeMessages(-100);
        enterpriseEntryActivity.I.sendEmptyMessage(i9);
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void showVerifyResult(int i9, int i10) {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void update() {
    }

    @Override // com.oplus.ota.enterprise.IObserver
    public final void updateLoading() {
    }
}
