package kd;

import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.VerifyCredentialResponse;
import com.oplus.otaui.activity.fragment.ConfirmPinFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements LockPatternChecker.OnCheckCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConfirmPinFragment f10822a;

    public i(ConfirmPinFragment confirmPinFragment) {
        this.f10822a = confirmPinFragment;
    }

    public final void onChecked(VerifyCredentialResponse verifyCredentialResponse) {
        this.f10822a.getClass();
        ConfirmPinFragment.e0(this.f10822a, verifyCredentialResponse.isMatched(), verifyCredentialResponse.getTimeout());
    }
}
