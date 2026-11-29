package kd;

import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.VerifyCredentialResponse;
import com.oplus.otaui.activity.fragment.ConfirmPatternFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements LockPatternChecker.OnCheckCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f10818a;

    public e(f fVar) {
        this.f10818a = fVar;
    }

    public final void onChecked(VerifyCredentialResponse verifyCredentialResponse) {
        this.f10818a.f10819a.f8243g0 = null;
        ConfirmPatternFragment.i0(this.f10818a.f10819a, verifyCredentialResponse.isMatched(), verifyCredentialResponse.getTimeout());
    }
}
