package com.oplus.otaui.activity.fragment;

import android.os.AsyncTask;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.ImeAwareEditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.LockscreenCredential;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplus.ota.R;
import java.time.Duration;
import kd.b;
import kd.c;
import kd.d;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class ConfirmPasswordFragment extends kd.a implements TextWatcher, TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f8229f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public CountDownTimer f8230g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public MenuItem f8231h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f8232i0 = 4;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f8233j0 = 16;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f8234k0 = false;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public StageUI f8235l0 = StageUI.InputPassword;
    public int m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public AsyncTask f8236n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public COUINumericKeyboard f8237o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public ImeAwareEditText f8238p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public TextView f8239q0;
    public TextView r0;
    public Duration s0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StageUI {
        public static final StageUI InputPassword;
        public static final StageUI InputPasswordWrong;
        public static final StageUI InputPasswordWrongQuintic;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ StageUI[] f8240a;

        static {
            StageUI stageUI = new StageUI("InputPassword", 0);
            InputPassword = stageUI;
            StageUI stageUI2 = new StageUI("InputPasswordWrong", 1);
            InputPasswordWrong = stageUI2;
            StageUI stageUI3 = new StageUI("InputPasswordWrongQuintic", 2);
            InputPasswordWrongQuintic = stageUI3;
            f8240a = new StageUI[]{stageUI, stageUI2, stageUI3};
        }

        public static StageUI valueOf(String str) {
            return (StageUI) Enum.valueOf(StageUI.class, str);
        }

        public static StageUI[] values() {
            return (StageUI[]) f8240a.clone();
        }
    }

    public static void e0(ConfirmPasswordFragment confirmPasswordFragment, boolean z10, Duration duration) {
        confirmPasswordFragment.getClass();
        l.c("com.oplus.otaui.activity.fragment.ConfirmPasswordFragment", "onPasswordChecked matched=" + z10 + " timeoutMs=" + duration);
        if (!z10) {
            Editable text = confirmPasswordFragment.f8238p0.getText();
            if (duration == null || duration.isZero()) {
                if (text != null) {
                    text.clear();
                }
                confirmPasswordFragment.f8235l0 = StageUI.InputPasswordWrong;
                confirmPasswordFragment.i0();
                return;
            }
            long millis = duration.toMillis() + SystemClock.elapsedRealtime();
            if (text != null) {
                text.clear();
            }
            confirmPasswordFragment.f0(millis);
            return;
        }
        if (g.m1(confirmPasswordFragment.f10813e0)) {
            g.R1(confirmPasswordFragment.k().getApplicationContext(), confirmPasswordFragment.f10813e0);
            confirmPasswordFragment.f10810a0.finish();
            return;
        }
        if (g.i1(confirmPasswordFragment.f10813e0)) {
            dd.a.v(confirmPasswordFragment.f10810a0.getApplicationContext(), 7, "passwordPageDownload");
            confirmPasswordFragment.f10810a0.finish();
        } else if (confirmPasswordFragment.d0.isChecked()) {
            confirmPasswordFragment.b0();
            g.R1(confirmPasswordFragment.k().getApplicationContext(), "password_confirm_checkbox_tonight_install");
            confirmPasswordFragment.f10810a0.finish();
        } else {
            confirmPasswordFragment.c0();
            g.S1(confirmPasswordFragment.k().getApplicationContext(), confirmPasswordFragment.f10813e0);
            confirmPasswordFragment.f10810a0.finish();
        }
    }

    @Override // androidx.fragment.app.u
    public final void A(Menu menu) {
        MenuItem menuItemFindItem = menu.findItem(R.id.psd_menu_cancel);
        if (menuItemFindItem != null) {
            menuItemFindItem.setTitle(R.string.cancel);
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.psd_menu_next);
        this.f8231h0 = menuItemFindItem2;
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setEnabled(false);
            this.f8231h0.setTitle(n().getString(R.string.lock_password_complete));
            this.f8231h0.setShowAsAction(6);
        }
    }

    @Override // androidx.fragment.app.u
    public final View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.lock_password_layout, (ViewGroup) null);
        this.f8239q0 = (TextView) viewInflate.findViewById(R.id.headerText);
        this.f8238p0 = viewInflate.findViewById(R.id.password_entry);
        this.r0 = (TextView) viewInflate.findViewById(R.id.header_sub_tip);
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
        this.f8237o0 = cOUINumericKeyboard;
        if (this.f8229f0) {
            cOUINumericKeyboard.setVisibility(0);
            this.f8237o0.setEnabled(true);
            COUINumericKeyboard cOUINumericKeyboard2 = this.f8237o0;
            cOUINumericKeyboard2.setRightStyle(cOUINumericKeyboard2.mDeleteStyle);
            this.f8237o0.setTactileFeedbackEnabled(qd.a.d(k()));
            this.f8237o0.setOnClickItemListener(new b(this));
            this.f8237o0.requestFocus();
        } else {
            cOUINumericKeyboard.setVisibility(8);
        }
        this.f8238p0.addTextChangedListener(this);
        this.f8238p0.setOnEditorActionListener(this);
        this.f8239q0.setText(R.string.input_lock_screen_password);
        this.f8239q0.setVisibility(0);
        this.r0.setText("");
        this.r0.setVisibility(0);
        g.P0(this.f10810a0, viewInflate, o(R.string.new_app_label));
        a0(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.u
    public final boolean G(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.psd_menu_next) {
            return false;
        }
        g0();
        return true;
    }

    @Override // androidx.fragment.app.u
    public final void H() {
        this.J = true;
        if (this.f8230g0 != null) {
            l.g("com.oplus.otaui.activity.fragment.ConfirmPasswordFragment", "onPause");
            this.f8230g0.cancel();
        }
    }

    @Override // androidx.fragment.app.u
    public final void I() {
        super.I();
        Duration lockoutEndTime = this.Z.getLockoutEndTime(this.Y);
        this.s0 = lockoutEndTime;
        boolean z10 = (lockoutEndTime == null || lockoutEndTime.isZero()) ? false : true;
        if (!z10) {
            this.f8238p0.requestFocus();
        }
        l.g("com.oplus.otaui.activity.fragment.ConfirmPasswordFragment", "deadline = " + this.s0 + " mLockInput = " + this.f8234k0);
        if (z10) {
            f0(this.s0.toMillis());
        } else if (this.f8234k0) {
            this.f8234k0 = false;
            this.f8235l0 = StageUI.InputPassword;
            i0();
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextView textView;
        int length = editable.length();
        if (length < this.f8233j0 && (textView = this.r0) != null) {
            textView.setVisibility(4);
        }
        MenuItem menuItem = this.f8231h0;
        if (menuItem != null) {
            if (length < this.f8232i0) {
                menuItem.setEnabled(false);
            } else {
                menuItem.setEnabled(true);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }

    public final void f0(long j2) {
        long jElapsedRealtime = j2 - SystemClock.elapsedRealtime();
        l.c("com.oplus.otaui.activity.fragment.ConfirmPasswordFragment", "handleAttemptLockout " + jElapsedRealtime);
        if (jElapsedRealtime <= 0) {
            l.i("com.oplus.otaui.activity.fragment.ConfirmPasswordFragment", "handleAttemptLockout invalid mills " + jElapsedRealtime);
        } else {
            this.f8234k0 = true;
            this.f8235l0 = StageUI.InputPasswordWrongQuintic;
            i0();
            this.f8230g0 = new d(this, jElapsedRealtime, 0).start();
        }
    }

    public final void g0() {
        l.c("com.oplus.otaui.activity.fragment.ConfirmPasswordFragment", "onEditorCompleted");
        Editable text = this.f8238p0.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        LockscreenCredential lockscreenCredentialCreatePin = this.f8229f0 ? LockscreenCredential.createPin(text) : LockscreenCredential.createPassword(text);
        AsyncTask asyncTask = this.f8236n0;
        if (asyncTask != null) {
            asyncTask.cancel(false);
        }
        this.f8236n0 = LockPatternChecker.checkCredential(this.Z, lockscreenCredentialCreatePin, this.Y, new c(this));
    }

    public final void h0(boolean z10) {
        InputMethodManager inputMethodManager = (InputMethodManager) i().getSystemService("input_method");
        if (z10) {
            this.f8238p0.setEnabled(true);
            this.f8238p0.requestFocus();
            inputMethodManager.showSoftInput(i().getCurrentFocus(), 0);
        } else {
            inputMethodManager.hideSoftInputFromWindow(this.f8238p0.getWindowToken(), 0);
            this.f8238p0.clearFocus();
            this.f8238p0.setEnabled(false);
        }
    }

    public final void i0() {
        l.g("com.oplus.otaui.activity.fragment.ConfirmPasswordFragment", "updataUi() mTipStage = " + this.f8235l0);
        StageUI stageUI = this.f8235l0;
        if (stageUI == StageUI.InputPassword) {
            h0(true);
            this.f8239q0.setText(R.string.input_lock_screen_password);
            this.f8239q0.setVisibility(0);
            this.r0.setText("");
            this.r0.setVisibility(0);
            return;
        }
        if (stageUI == StageUI.InputPasswordWrong) {
            this.r0.setText(o(R.string.password_confirm_wrong));
            this.r0.setVisibility(0);
        } else if (stageUI == StageUI.InputPasswordWrongQuintic) {
            h0(false);
            int i9 = this.m0;
            if (i9 > 0) {
                this.f8239q0.setText(p(Integer.valueOf(i9)));
            }
            this.r0.setText("");
            this.r0.setVisibility(0);
        }
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i9, KeyEvent keyEvent) {
        if (i9 != 0 && i9 != 6 && i9 != 5) {
            return false;
        }
        g0();
        return true;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }

    @Override // kd.a, androidx.fragment.app.u
    public final void z(Bundle bundle) {
        Bundle bundle2 = this.f1758f;
        if (bundle2 != null) {
            this.f8229f0 = bundle2.getBoolean("isNumeric", true);
        }
        FragmentActivity fragmentActivity = this.f10810a0;
        if (fragmentActivity != null) {
            Window window = fragmentActivity.getWindow();
            if (this.f8229f0) {
                if (window != null) {
                    window.setSoftInputMode(0);
                    window.setFlags(131072, 131072);
                }
            } else if (window != null) {
                window.setSoftInputMode(4);
            }
        }
        super.z(bundle);
        if (!this.H) {
            this.H = true;
            if (s() && !this.E) {
                this.f1770y.f1788s.y();
            }
        }
        this.f8232i0 = 4;
        this.f8233j0 = 16;
        this.f8235l0 = StageUI.InputPassword;
    }
}
