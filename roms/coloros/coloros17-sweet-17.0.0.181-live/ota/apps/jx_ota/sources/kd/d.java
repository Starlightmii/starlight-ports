package kd;

import android.os.CountDownTimer;
import com.oplus.otaui.activity.fragment.ConfirmPasswordFragment;
import com.oplus.otaui.activity.fragment.ConfirmPatternFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f10817b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(a aVar, long j2, int i9) {
        super(j2, 1000L);
        this.f10816a = i9;
        this.f10817b = aVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        a aVar = this.f10817b;
        switch (this.f10816a) {
            case 0:
                ConfirmPasswordFragment confirmPasswordFragment = (ConfirmPasswordFragment) aVar;
                confirmPasswordFragment.f8234k0 = false;
                confirmPasswordFragment.f8235l0 = ConfirmPasswordFragment.StageUI.InputPassword;
                confirmPasswordFragment.i0();
                break;
            default:
                ((ConfirmPatternFragment) aVar).k0(ConfirmPatternFragment.Stage.NeedToUnlock);
                break;
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j2) {
        switch (this.f10816a) {
            case 0:
                ConfirmPasswordFragment confirmPasswordFragment = (ConfirmPasswordFragment) this.f10817b;
                confirmPasswordFragment.f8234k0 = true;
                confirmPasswordFragment.m0 = (int) (j2 / 1000);
                confirmPasswordFragment.i0();
                break;
            default:
                ConfirmPatternFragment confirmPatternFragment = (ConfirmPatternFragment) this.f10817b;
                confirmPatternFragment.f8247k0 = (int) (j2 / 1000);
                confirmPatternFragment.f8246j0.setText("");
                int i9 = confirmPatternFragment.f8247k0;
                if (i9 > 0) {
                    confirmPatternFragment.f8245i0.setText(confirmPatternFragment.p(Integer.valueOf(i9)));
                }
                break;
        }
    }
}
