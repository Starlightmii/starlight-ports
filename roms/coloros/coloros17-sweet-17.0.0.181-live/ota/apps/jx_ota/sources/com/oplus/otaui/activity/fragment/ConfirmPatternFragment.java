package com.oplus.otaui.activity.fragment;

import android.app.ActionBar;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.android.internal.widget.LockPatternView;
import com.oplus.ota.R;
import com.oplus.otaui.view.CustomLockPatternView;
import java.time.Duration;
import kd.d;
import kd.f;
import kd.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class ConfirmPatternFragment extends kd.a {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f8241n0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public CustomLockPatternView f8242f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public AsyncTask f8243g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public CountDownTimer f8244h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public TextView f8245i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public TextView f8246j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f8247k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final f f8248l0 = new f(this);
    public final g m0 = new g(this);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Stage {
        public static final Stage LockedOut;
        public static final Stage NeedToUnlock;
        public static final Stage NeedToUnlockWrong;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Stage[] f8249a;

        static {
            Stage stage = new Stage("NeedToUnlock", 0);
            NeedToUnlock = stage;
            Stage stage2 = new Stage("NeedToUnlockWrong", 1);
            NeedToUnlockWrong = stage2;
            Stage stage3 = new Stage("LockedOut", 2);
            LockedOut = stage3;
            f8249a = new Stage[]{stage, stage2, stage3};
        }

        public static Stage valueOf(String str) {
            return (Stage) Enum.valueOf(Stage.class, str);
        }

        public static Stage[] values() {
            return (Stage[]) f8249a.clone();
        }
    }

    public static void i0(ConfirmPatternFragment confirmPatternFragment, boolean z10, Duration duration) {
        confirmPatternFragment.getClass();
        l.c("com.oplus.otaui.activity.fragment.ConfirmPatternFragment", "onPatternChecked matched=" + z10 + " timeoutMs=" + duration);
        confirmPatternFragment.f8242f0.setEnabled(true);
        if (!z10) {
            if (duration != null && !duration.isZero()) {
                confirmPatternFragment.j0(duration.toMillis() + SystemClock.elapsedRealtime());
                return;
            }
            confirmPatternFragment.k0(Stage.NeedToUnlockWrong);
            LockPatternView lockPatternView = confirmPatternFragment.f8242f0;
            Runnable runnable = confirmPatternFragment.m0;
            lockPatternView.removeCallbacks(runnable);
            confirmPatternFragment.f8242f0.postDelayed(runnable, 2000L);
            return;
        }
        if (n8.g.m1(confirmPatternFragment.f10813e0)) {
            n8.g.R1(confirmPatternFragment.k().getApplicationContext(), confirmPatternFragment.f10813e0);
            confirmPatternFragment.f10810a0.finish();
            return;
        }
        if (n8.g.i1(confirmPatternFragment.f10813e0)) {
            dd.a.v(confirmPatternFragment.f10810a0.getApplicationContext(), 7, "passwordPageDownload");
            confirmPatternFragment.f10810a0.finish();
        } else if (confirmPatternFragment.d0.isChecked()) {
            confirmPatternFragment.b0();
            n8.g.R1(confirmPatternFragment.k().getApplicationContext(), "password_confirm_checkbox_tonight_install");
            confirmPatternFragment.f10810a0.finish();
        } else {
            confirmPatternFragment.c0();
            n8.g.S1(confirmPatternFragment.k().getApplicationContext(), confirmPatternFragment.f10813e0);
            confirmPatternFragment.f10810a0.finish();
        }
    }

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.lock_pattern_layout, (ViewGroup) null);
        n8.g.P0(this.f10810a0, viewInflate, o(R.string.new_app_label));
        this.f8245i0 = (TextView) viewInflate.findViewById(R.id.headerText);
        this.f8242f0 = (CustomLockPatternView) viewInflate.findViewById(R.id.lockPattern);
        this.f8246j0 = (TextView) viewInflate.findViewById(R.id.headerSubTitle);
        this.f10811b0 = (TextView) viewInflate.findViewById(R.id.tv_update_will);
        this.f10812c0 = (TextView) viewInflate.findViewById(R.id.tv_version_update_warning);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.checkbox_update_delay);
        this.d0 = checkBox;
        n8.g.U(this.f10810a0, checkBox);
        n8.g.U(this.f10810a0, this.f10811b0);
        if (n8.g.m1(this.f10813e0) || n8.g.i1(this.f10813e0)) {
            this.f10811b0.setVisibility(0);
        } else {
            this.f10812c0.setVisibility(0);
            this.d0.setVisibility(0);
        }
        this.f8242f0.setFadePattern(false);
        int color = this.f10810a0.getColor(R.color.lock_pattern_dot_color);
        int color2 = this.f10810a0.getColor(R.color.lock_pattern_success_color);
        int color3 = this.f10810a0.getColor(R.color.lock_pattern_error_color);
        this.f8242f0.setDotNormalColor(color);
        this.f8242f0.setDotActivatedColor(color);
        this.f8242f0.setColors(color, color2, color3);
        this.f8242f0.setInStealthMode(!this.Z.isVisiblePatternEnabled(this.Y));
        this.f8242f0.setOnPatternListener(this.f8248l0);
        k0(Stage.NeedToUnlock);
        a0(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.u
    public final void H() {
        this.J = true;
        CountDownTimer countDownTimer = this.f8244h0;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // androidx.fragment.app.u
    public final void I() {
        ActionBar actionBar;
        super.I();
        Duration lockoutEndTime = this.Z.getLockoutEndTime(this.Y);
        if (lockoutEndTime != null && !lockoutEndTime.isZero()) {
            j0(lockoutEndTime.toMillis());
        } else if (!this.f8242f0.isEnabled()) {
            k0(Stage.NeedToUnlock);
        }
        FragmentActivity fragmentActivity = this.f10810a0;
        if (fragmentActivity == null || (actionBar = fragmentActivity.getActionBar()) == null) {
            return;
        }
        actionBar.setDisplayHomeAsUpEnabled(false);
    }

    public final void j0(long j2) {
        long jElapsedRealtime = j2 - SystemClock.elapsedRealtime();
        if (jElapsedRealtime > 0) {
            k0(Stage.LockedOut);
            this.f8244h0 = new d(this, jElapsedRealtime, 1).start();
        }
    }

    public final void k0(Stage stage) {
        int iOrdinal = stage.ordinal();
        if (iOrdinal == 0) {
            this.f8242f0.setEnabled(true);
            this.f8242f0.enableInput();
            this.f8242f0.clearPattern();
        } else if (iOrdinal == 1) {
            this.f8242f0.setDisplayMode(LockPatternView.DisplayMode.Wrong);
            this.f8242f0.setEnabled(true);
            this.f8242f0.enableInput();
        } else if (iOrdinal == 2) {
            this.f8242f0.clearPattern();
            this.f8242f0.setEnabled(false);
        }
        if (s()) {
            int iOrdinal2 = stage.ordinal();
            if (iOrdinal2 == 0) {
                this.f8245i0.setText(R.string.draw_pattern);
                this.f8246j0.setText("");
            } else if (iOrdinal2 == 1) {
                this.f8246j0.setText(o(R.string.pattern_confirm_wrong));
            } else if (iOrdinal2 == 2) {
                this.f8246j0.setText("");
                int i9 = this.f8247k0;
                if (i9 > 0) {
                    this.f8245i0.setText(p(Integer.valueOf(i9)));
                }
            }
        }
        TextView textView = this.f8245i0;
        textView.announceForAccessibility(textView.getText());
    }
}
