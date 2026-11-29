package jd;

import android.os.Bundle;
import android.os.Message;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.ota.service.IStatusObserver;
import com.oplus.otaui.activity.EntryActivity;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends IStatusObserver.Stub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EntryActivity f10503a;

    public z(EntryActivity entryActivity) {
        this.f10503a = entryActivity;
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void abUpdateError(int i9) {
        n8.l.c("EntryActivity", "abUpdateError: " + i9);
        qd.f.d().h();
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(10);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void abUpdateFinalizing(float f3) {
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(11);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void abUpdateLowMemory() {
        n8.l.c("EntryActivity", "abUpdateLowMemory: ");
        if (ic.f.f9938f.c("is_local_update", false)) {
            EntryActivity entryActivity = this.f10503a;
            entryActivity.C0(entryActivity.M);
        } else {
            EntryActivity entryActivity2 = this.f10503a;
            entryActivity2.C0(entryActivity2.J);
        }
        this.f10503a.f8224n0.post(new y(this, 3));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void abUpdateProgress(float f3) {
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(9);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void abUpdateSuccess() {
        n8.l.c("EntryActivity", "abUpdateSuccess: ");
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(12);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void abUpdateVerifying(float f3) {
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(34);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void abUpdateWaiting() {
        n8.l.c("EntryActivity", "abUpdateWaiting: ");
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(7);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void changeLoadingFragment() {
        n8.l.c("EntryActivity", "changeLoadingFragment: ");
        this.f10503a.f8224n0.post(new x(this, 3));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void clearIntentAndShowLoading() {
        n8.l.c("EntryActivity", "clearIntentAndShowLoading");
        this.f10503a.f8224n0.post(new y(this, 6));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void downLoadFinished(boolean z10) {
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(6);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void downloadError() {
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(3);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void downloadFailed() {
        EntryActivity entryActivity = this.f10503a;
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        entryActivity.O0(3);
        if (ic.f.f9938f.e(-1, "reason") == -27) {
            EntryActivity entryActivity2 = this.f10503a;
            entryActivity2.getClass();
            n8.l.d("EntryActivity", "showDownloadFilenameIllegalDialog!");
            entryActivity2.f8224n0.post(new t(entryActivity2, 1));
        }
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void downloadPause(int i9) {
        dc.a.v(i9, "downloadPause reason = ", "EntryActivity");
        EntryActivity entryActivity = this.f10503a;
        if (i9 == -8 || i9 == -6 || i9 == -7) {
            entryActivity.f8224n0.post(new y(this, 0));
        }
        if (i9 == -5) {
            AtomicBoolean atomicBoolean = EntryActivity.r0;
            entryActivity.O0(4);
        } else {
            AtomicBoolean atomicBoolean2 = EntryActivity.r0;
            entryActivity.O0(5);
        }
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void downloadTasteLimitFailed() {
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        EntryActivity entryActivity = this.f10503a;
        entryActivity.getClass();
        n8.l.d("EntryActivity", "showdownloadTasteLimitFailedDialog!");
        entryActivity.f8224n0.post(new t(entryActivity, 0));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void hasUpdate(int i9) {
        dc.a.v(i9, "hasUpdate=", "EntryActivity");
        EntryActivity entryActivity = this.f10503a;
        if (entryActivity.isFinishing() || entryActivity.isDestroyed()) {
            n8.l.c("EntryActivity", "the activity is recoveryed, don`t handle this");
            return;
        }
        entryActivity.f8224n0.removeMessages(1000);
        entryActivity.f8224n0.removeMessages(DataTypeConstants.USER_ACTION);
        int iF = ic.f.v().f("update_state");
        if ((ic.f.v().b("is_local_update") || entryActivity.T) && iF != -1 && iF != 0) {
            n8.l.c("EntryActivity", "local update do not response on-line OTA results");
            return;
        }
        n8.g.k2(entryActivity, !(re.c.I(entryActivity.I) && !re.c.a()));
        if (1 == i9) {
            ic.f.v().p("has_higher_version", true);
            entryActivity.f8224n0.sendEmptyMessage(1002);
            return;
        }
        if (-2 == i9) {
            entryActivity.N0();
            return;
        }
        if (i9 == 0) {
            qd.f.d().h();
            return;
        }
        if (-1 == i9) {
            entryActivity.f8224n0.sendEmptyMessage(1002);
            return;
        }
        if (2 == i9) {
            entryActivity.f8224n0.sendEmptyMessage(1002);
            return;
        }
        if (3 == i9) {
            if (n8.i.c(entryActivity.I)) {
                entryActivity.C0(entryActivity.J);
                return;
            } else {
                entryActivity.N0();
                return;
            }
        }
        if (4 == i9) {
            entryActivity.G = true;
            EntryActivity.z0();
            qd.f.d().h();
            ic.f.v().p("has_higher_version", true);
            if (entryActivity.isResumed()) {
                entryActivity.f8224n0.post(new x(this, 2));
            }
        }
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void localPackageMatched() {
        n8.l.c("EntryActivity", "localPackageMatched: ");
        EntryActivity.x0(this.f10503a, new x(this, 1));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void localUpdateFailed(int i9) {
        n8.l.c("EntryActivity", "localUpdateFailed: ");
        EntryActivity.x0(this.f10503a, new com.google.android.material.appbar.f(this, i9, 2));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void localUpdateForbid(int i9) {
        n8.l.c("EntryActivity", "localUpdateForbid: ");
        EntryActivity.x0(this.f10503a, new x(this, 0));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void noneAbUpdateLowMemory() {
        n8.l.c("EntryActivity", "noneAbUpdateLowMemory: ");
        this.f10503a.f8224n0.post(new y(this, 4));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void notifyStateChange(int i9) {
        dc.a.m(i9, "notifyStateChange: state=", "EntryActivity");
        if (4 == i9) {
            EntryActivity.r0.set(true);
        } else if (2 == i9) {
            EntryActivity.r0.set(false);
        }
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(i9);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void refreshUIBystate() {
        this.f10503a.f8224n0.post(new y(this, 1));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void showDownloadLowMemory() {
        n8.l.c("EntryActivity", "showDownloadLowMemory: ");
        EntryActivity entryActivity = this.f10503a;
        entryActivity.C0(entryActivity.J);
        entryActivity.f8224n0.post(new y(this, 5));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void showUpdateLowPower() {
        n8.l.c("EntryActivity", "showUpdateLowPower");
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        EntryActivity entryActivity = this.f10503a;
        entryActivity.O0(32);
        entryActivity.f8224n0.post(new y(this, 2));
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void showVerifyResult(int i9, int i10) {
        n8.l.c("EntryActivity", "show verify result what: " + i9 + " reason: " + i10);
        EntryActivity entryActivity = this.f10503a;
        Message messageObtainMessage = entryActivity.f8224n0.obtainMessage(i9);
        Bundle bundle = new Bundle();
        bundle.putInt("reason", i10);
        messageObtainMessage.setData(bundle);
        entryActivity.f8224n0.sendMessage(messageObtainMessage);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void updateDownloadProgress() {
        if (EntryActivity.r0.get()) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e3) {
                n8.l.c("EntryActivity", e3.getMessage());
            }
            if (ic.f.f9938f.e(-1, "update_state") != 2) {
                n8.l.i("EntryActivity", "already manu stopped download, do not update progress any more.");
                return;
            } else {
                n8.l.i("EntryActivity", "manual stopped download before, but the 8 hours comes, so it has begin downloading!");
                EntryActivity.r0.set(false);
            }
        }
        this.f10503a.O0(2);
    }

    @Override // com.oplus.ota.service.IStatusObserver
    public final void updateLoading() {
        n8.l.c("EntryActivity", "updateLoading");
        AtomicBoolean atomicBoolean = EntryActivity.r0;
        this.f10503a.O0(8);
    }
}
