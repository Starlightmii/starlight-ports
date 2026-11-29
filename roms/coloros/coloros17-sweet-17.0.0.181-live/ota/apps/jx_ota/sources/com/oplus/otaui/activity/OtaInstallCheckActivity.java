package com.oplus.otaui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.i0;
import androidx.core.view.t0;
import androidx.fragment.app.a;
import androidx.fragment.app.k0;
import androidx.fragment.app.u;
import com.oplus.ota.R;
import com.oplus.otaui.activity.fragment.ConfirmPasswordFragment;
import com.oplus.otaui.activity.fragment.ConfirmPatternFragment;
import com.oplus.otaui.activity.fragment.ConfirmPinFragment;
import com.oplus.otaui.util.LockScreenUtil$SecurityMode;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public class OtaInstallCheckActivity extends OtaInstallCheckBaseActivity {
    @Override // com.oplus.otaui.activity.OtaInstallCheckBaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name;
        super.onCreate(bundle);
        onNewIntent(getIntent());
        setContentView(R.layout.ota_install_check_main);
        getWindow().addFlags(Segment.SIZE);
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode = this.D;
        boolean z10 = lockScreenUtil$SecurityMode == LockScreenUtil$SecurityMode.PIN;
        boolean z11 = lockScreenUtil$SecurityMode == LockScreenUtil$SecurityMode.PINSix;
        boolean z12 = lockScreenUtil$SecurityMode == LockScreenUtil$SecurityMode.Pattern;
        boolean z13 = lockScreenUtil$SecurityMode == LockScreenUtil$SecurityMode.Numeric;
        boolean z14 = lockScreenUtil$SecurityMode == LockScreenUtil$SecurityMode.Password;
        Bundle bundle2 = new Bundle();
        if (z11 || z10) {
            String name2 = ConfirmPinFragment.class.getName();
            bundle2.putBoolean("isPinFour", z10);
            name = name2;
        } else if (z12) {
            name = ConfirmPatternFragment.class.getName();
        } else {
            if (!z13 && !z14) {
                finish();
                return;
            }
            name = ConfirmPasswordFragment.class.getName();
            bundle2.putBoolean("isNumeric", z13);
            if (z13) {
                getWindow().addFlags(131072);
            }
        }
        u uVarR = u.r(this, name, bundle2);
        k0 k0VarH0 = h0();
        k0VarH0.getClass();
        a aVar = new a(k0VarH0);
        aVar.g(R.id.main_content, uVarR);
        aVar.d(true);
        k0 k0VarH1 = h0();
        k0VarH1.u(true);
        k0VarH1.A();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        super.onMultiWindowModeChanged(z10, configuration);
        if (isInMultiWindowMode()) {
            setRequestedOrientation(1);
        } else {
            setRequestedOrientation(-1);
        }
        View viewFindViewById = findViewById(R.id.main_content);
        if (viewFindViewById != null) {
            WeakHashMap weakHashMap = t0.f1408a;
            i0.c(viewFindViewById);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (isInMultiWindowMode()) {
            setRequestedOrientation(1);
        } else {
            setRequestedOrientation(-1);
        }
    }
}
