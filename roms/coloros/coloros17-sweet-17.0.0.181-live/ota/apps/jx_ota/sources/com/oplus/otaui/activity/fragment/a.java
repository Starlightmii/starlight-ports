package com.oplus.otaui.activity.fragment;

import android.os.CountDownTimer;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends CountDownTimer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConfirmPinFragment f8285a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ConfirmPinFragment confirmPinFragment, long j2) {
        super(j2, 1000L);
        this.f8285a = confirmPinFragment;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        ConfirmPinFragment confirmPinFragment = this.f8285a;
        confirmPinFragment.f8258o0 = false;
        confirmPinFragment.m0 = ConfirmPinFragment.Stage.InputPassword;
        confirmPinFragment.i0();
        confirmPinFragment.s0.setTactileFeedbackEnabled(qd.a.d(confirmPinFragment.f10810a0));
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j2) {
        ConfirmPinFragment confirmPinFragment = this.f8285a;
        confirmPinFragment.f8258o0 = true;
        confirmPinFragment.f8259p0 = (int) (j2 / 1000);
        confirmPinFragment.m0 = ConfirmPinFragment.Stage.InputPasswordWrongFive;
        confirmPinFragment.i0();
    }
}
