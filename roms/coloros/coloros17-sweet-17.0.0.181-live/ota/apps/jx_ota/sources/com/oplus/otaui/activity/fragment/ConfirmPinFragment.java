package com.oplus.otaui.activity.fragment;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.f;
import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.LockscreenCredential;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.coui.appcompat.lockview.COUISimpleLock;
import com.oplus.ota.R;
import db.d;
import java.lang.ref.WeakReference;
import java.time.Duration;
import kd.h;
import kd.i;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class ConfirmPinFragment extends kd.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final f f8250f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public COUISimpleLock f8251g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f8252h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public String[] f8253i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public String f8254j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public TextView f8255k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public TextView f8256l0;
    public Stage m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public CountDownTimer f8257n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f8258o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f8259p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f8260q0;
    public long r0;
    public COUINumericKeyboard s0;
    public final d t0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Stage {
        public static final Stage InputPassword;
        public static final Stage InputPasswordWrong;
        public static final Stage InputPasswordWrongFive;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Stage[] f8261a;

        static {
            Stage stage = new Stage("InputPassword", 0);
            InputPassword = stage;
            Stage stage2 = new Stage("InputPasswordWrong", 1);
            InputPasswordWrong = stage2;
            Stage stage3 = new Stage("InputPasswordWrongFive", 2);
            InputPasswordWrongFive = stage3;
            f8261a = new Stage[]{stage, stage2, stage3};
        }

        public static Stage valueOf(String str) {
            return (Stage) Enum.valueOf(Stage.class, str);
        }

        public static Stage[] values() {
            return (Stage[]) f8261a.clone();
        }
    }

    public ConfirmPinFragment() {
        f fVar = new f(4);
        fVar.f424b = new WeakReference(this);
        this.f8250f0 = fVar;
        this.f8252h0 = 0;
        this.m0 = Stage.InputPassword;
        this.f8258o0 = false;
        this.t0 = new d(this, 17);
    }

    public static void e0(ConfirmPinFragment confirmPinFragment, boolean z10, Duration duration) {
        confirmPinFragment.getClass();
        l.c("ConfirmPinFragment", "onPasswordChecked matched=" + z10 + " timeoutMs=" + duration);
        if (!z10) {
            if (duration == null || duration.isZero()) {
                confirmPinFragment.h0();
                confirmPinFragment.m0 = Stage.InputPasswordWrong;
                confirmPinFragment.i0();
                return;
            } else {
                long millis = duration.toMillis() + SystemClock.elapsedRealtime();
                confirmPinFragment.h0();
                confirmPinFragment.f0(millis);
                return;
            }
        }
        if (g.m1(confirmPinFragment.f10813e0)) {
            g.R1(confirmPinFragment.k().getApplicationContext(), confirmPinFragment.f10813e0);
            confirmPinFragment.f10810a0.finish();
            return;
        }
        if (g.i1(confirmPinFragment.f10813e0)) {
            dd.a.v(confirmPinFragment.f10810a0.getApplicationContext(), 7, "passwordPageDownload");
            confirmPinFragment.f10810a0.finish();
        } else if (confirmPinFragment.d0.isChecked()) {
            confirmPinFragment.b0();
            g.R1(confirmPinFragment.k().getApplicationContext(), "password_confirm_checkbox_tonight_install");
            confirmPinFragment.f10810a0.finish();
        } else {
            confirmPinFragment.c0();
            g.S1(confirmPinFragment.k().getApplicationContext(), confirmPinFragment.f10813e0);
            confirmPinFragment.f10810a0.finish();
        }
    }

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.lock_pin_layout, (ViewGroup) null);
        g.P0(this.f10810a0, viewInflate, o(R.string.new_app_label));
        this.f8256l0 = (TextView) viewInflate.findViewById(R.id.header_tip);
        TextView textView = (TextView) viewInflate.findViewById(R.id.header_sub_tip);
        this.f8255k0 = textView;
        textView.setVisibility(0);
        i0();
        this.f10811b0 = (TextView) viewInflate.findViewById(R.id.tv_update_will);
        this.f10812c0 = (TextView) viewInflate.findViewById(R.id.tv_version_update_warning);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.checkbox_update_delay);
        this.d0 = checkBox;
        g.U(this.f10810a0, checkBox);
        g.U(this.f10810a0, this.f10811b0);
        if (g.m1(this.f10813e0) || g.i1(this.f10813e0)) {
            this.f10811b0.setVisibility(0);
        } else {
            this.f10812c0.setVisibility(0);
            this.d0.setVisibility(0);
        }
        COUINumericKeyboard cOUINumericKeyboard = (COUINumericKeyboard) viewInflate.findViewById(R.id.keyboard_num);
        this.s0 = cOUINumericKeyboard;
        cOUINumericKeyboard.setEnabled(true);
        this.s0.setRightStyle(null);
        this.s0.setPadding(25, 25, 25, 25);
        this.s0.setTactileFeedbackEnabled(true);
        this.s0.setOnClickItemListener(new h(this));
        COUISimpleLock cOUISimpleLock = (COUISimpleLock) viewInflate.findViewById(R.id.password_input_show);
        this.f8251g0 = cOUISimpleLock;
        if (this.f8260q0 == 4) {
            cOUISimpleLock.setSimpleLockType(0);
        } else {
            cOUISimpleLock.setSimpleLockType(1);
        }
        a0(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.u
    public final void H() {
        this.J = true;
        CountDownTimer countDownTimer = this.f8257n0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // androidx.fragment.app.u
    public final void I() {
        super.I();
        Duration lockoutEndTime = this.Z.getLockoutEndTime(this.Y);
        if (lockoutEndTime != null && !lockoutEndTime.isZero()) {
            f0(lockoutEndTime.toMillis());
        } else if (this.f8258o0) {
            this.f8258o0 = false;
            this.s0.setTactileFeedbackEnabled(qd.a.d(this.f10810a0));
            this.m0 = Stage.InputPassword;
            i0();
        }
    }

    public final void f0(long j2) {
        long jElapsedRealtime = j2 - SystemClock.elapsedRealtime();
        if (jElapsedRealtime > 0) {
            this.f8258o0 = true;
            this.m0 = Stage.InputPasswordWrongFive;
            i0();
            this.f8257n0 = new a(this, jElapsedRealtime).start();
        }
    }

    public final void g0(int i9) {
        int i10 = this.f8252h0 + 1;
        this.f8252h0 = i10;
        int i11 = this.f8260q0;
        if (i10 > i11 || i10 <= 0) {
            return;
        }
        this.f8251g0.setOneCode(i9);
        this.r0 = System.currentTimeMillis();
        int i12 = this.f8252h0;
        if (i12 > 0 && i12 < i11) {
            this.f8253i0[i12 - 1] = String.valueOf(i9);
            return;
        }
        if (i12 == i11) {
            this.f8253i0[i11 - 1] = String.valueOf(i9);
            StringBuilder sb2 = new StringBuilder();
            for (int i13 = 0; i13 < this.f8260q0; i13++) {
                sb2.append(this.f8253i0[i13]);
            }
            String string = sb2.toString();
            this.f8254j0 = string;
            Stage stage = this.m0;
            if (stage == Stage.InputPassword || stage == Stage.InputPasswordWrong) {
                if (TextUtils.isEmpty(string)) {
                    l.c("ConfirmPinFragment", "confirmInputPassword input is null");
                    return;
                }
                LockPatternChecker.checkCredential(this.Z, LockscreenCredential.createPin(this.f8254j0), this.Y, new i(this));
            }
        }
    }

    public final void h0() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.r0;
        if (jCurrentTimeMillis < 0) {
            Log.w("ConfirmPinFragment", "startInputWrongAnimation duration=0");
            jCurrentTimeMillis = 0;
        }
        long j2 = jCurrentTimeMillis < 230 ? 230 - jCurrentTimeMillis : 0L;
        StringBuilder sbK = dc.a.k("startInputWrongAnimation dealy=", j2, " duration=");
        sbK.append(jCurrentTimeMillis);
        Log.d("ConfirmPinFragment", sbK.toString());
        this.f8250f0.postDelayed(this.t0, j2);
    }

    public final void i0() {
        Stage stage = this.m0;
        if (stage == Stage.InputPassword) {
            this.f8256l0.setText(R.string.input_lock_screen_password);
            this.f8255k0.setText("");
            this.f8256l0.setVisibility(0);
            COUINumericKeyboard cOUINumericKeyboard = this.s0;
            if (cOUINumericKeyboard != null) {
                cOUINumericKeyboard.setEnabled(true);
                return;
            }
            return;
        }
        if (stage == Stage.InputPasswordWrong) {
            this.f8255k0.setText(o(R.string.password_confirm_wrong));
            return;
        }
        if (stage == Stage.InputPasswordWrongFive) {
            this.f8255k0.setText("");
            int i9 = this.f8259p0;
            if (i9 > 0) {
                this.f8256l0.setText(p(Integer.valueOf(i9)));
                COUINumericKeyboard cOUINumericKeyboard2 = this.s0;
                if (cOUINumericKeyboard2 != null) {
                    cOUINumericKeyboard2.setEnabled(false);
                }
            }
        }
    }

    @Override // kd.a, androidx.fragment.app.u
    public final void z(Bundle bundle) {
        super.z(bundle);
        int i9 = this.f1758f.getBoolean("isPinFour") ? 4 : 6;
        this.f8260q0 = i9;
        this.f8253i0 = new String[i9];
        if (i9 == qd.a.a(this.f10810a0, this.Y)) {
            return;
        }
        throw new RuntimeException("password length exception, length=" + this.f8260q0);
    }
}
