package com.oplus.otaui.activity;

import android.content.ContentResolver;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.b1;
import b9.d;
import com.oplus.ota.R;
import n8.g;
import n8.h;
import n8.l;
import y2.a;
import y2.b;

/* JADX INFO: loaded from: classes2.dex */
public class BaseActivity extends AppCompatActivity {
    public BaseActivity D;
    public d E;
    public boolean F;

    public void S() {
        b1.a(getWindow(), false);
    }

    public void d0() {
        getWindow().setNavigationBarColor(0);
        b1.a(getWindow(), true);
    }

    public final void n0() {
        if (!isInMultiWindowMode() || h.O() || o0()) {
            l.c("BaseActivity", "applyOrientationPolicy: non split-screen, keep default/device policy");
        } else {
            l.c("BaseActivity", "applyOrientationPolicy: split-screen, force portrait");
            setRequestedOrientation(1);
        }
    }

    public boolean o0() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = g.f11863a;
        String str2 = b.f13646b;
        a.f13645a.a(this);
        setTheme(R.style.DarkForceStyle);
        this.D = this;
        d dVar = new d(this, new Handler(), 4);
        this.E = dVar;
        ContentResolver contentResolver = this.D.getContentResolver();
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, dVar);
        }
        p0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BaseActivity baseActivity = this.D;
        if (baseActivity != null) {
            baseActivity.getContentResolver().unregisterContentObserver(this.E);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        l.c("BaseActivity", "onMultiWindowModeChanged, className : ".concat(this.D.getClass().getName()));
        super.onMultiWindowModeChanged(z10, configuration);
        n0();
    }

    public void p0() {
        l.c("BaseActivity", "setDefaultOrientation");
        if (isInMultiWindowMode()) {
            n0();
            return;
        }
        boolean zJ = h.J();
        if (h.L(this) && !zJ) {
            l.c("BaseActivity", "SCREEN_ORIENTATION_LANDSCAPE");
            setRequestedOrientation(-1);
        } else if (h.O()) {
            l.c("BaseActivity", "SCREEN_ORIENTATION_UNSPECIFIED");
            setRequestedOrientation(-1);
        } else {
            l.c("BaseActivity", "SCREEN_ORIENTATION_PORTRAIT");
            setRequestedOrientation(1);
        }
    }

    public void q0() {
        int i9 = Settings.Global.getInt(this.D.getContentResolver(), "oplus_system_folding_mode", -1);
        boolean zL = h.L(this.D);
        if (!h.J() && i9 != -1 && zL) {
            l.c("BaseActivity", "setScreenOrientation folded open (full screen on video) ,return");
            return;
        }
        if (h.O()) {
            l.c("BaseActivity", "setScreenOrientation table device return");
        } else if (getResources().getConfiguration().orientation == 1 || o0()) {
            l.c("BaseActivity", "setScreenOrientation SCREEN_ORIENTATION_LANDSCAPE");
            setRequestedOrientation(0);
        }
    }
}
