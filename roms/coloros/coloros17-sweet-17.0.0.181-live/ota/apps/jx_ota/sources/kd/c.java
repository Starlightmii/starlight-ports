package kd;

import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.VerifyCredentialResponse;
import com.oplus.otaui.activity.fragment.ConfirmPasswordFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements LockPatternChecker.OnCheckCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConfirmPasswordFragment f10815a;

    public c(ConfirmPasswordFragment confirmPasswordFragment) {
        this.f10815a = confirmPasswordFragment;
    }

    public final void onChecked(VerifyCredentialResponse verifyCredentialResponse) {
        this.f10815a.f8236n0 = null;
        ConfirmPasswordFragment.e0(this.f10815a, verifyCredentialResponse.isMatched(), verifyCredentialResponse.getTimeout());
    }
}
