package kd;

import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.LockPatternView;
import com.android.internal.widget.LockscreenCredential;
import com.oplus.otaui.activity.fragment.ConfirmPatternFragment;
import java.time.Duration;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements LockPatternView.OnPatternListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConfirmPatternFragment f10819a;

    public f(ConfirmPatternFragment confirmPatternFragment) {
        this.f10819a = confirmPatternFragment;
    }

    public final void onPatternCellAdded(List list) {
    }

    public final void onPatternCleared() {
        this.f10819a.f8242f0.removeCallbacks(this.f10819a.m0);
    }

    public final void onPatternDetected(List list) {
        if (this.f10819a.f8243g0 == null) {
            this.f10819a.getClass();
            this.f10819a.f8242f0.setEnabled(false);
            LockscreenCredential lockscreenCredentialCreatePattern = LockscreenCredential.createPattern(list);
            if (lockscreenCredentialCreatePattern.size() < 4) {
                ConfirmPatternFragment.i0(this.f10819a, false, Duration.ZERO);
                return;
            }
            ConfirmPatternFragment confirmPatternFragment = this.f10819a;
            confirmPatternFragment.f8243g0 = LockPatternChecker.checkCredential(confirmPatternFragment.Z, lockscreenCredentialCreatePattern, confirmPatternFragment.Y, new e(this));
        }
    }

    public final void onPatternStart() {
        this.f10819a.f8242f0.removeCallbacks(this.f10819a.m0);
    }
}
