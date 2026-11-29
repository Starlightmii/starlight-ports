package com.oplus.otaui.activity;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.v;
import androidx.fragment.app.u;
import com.android.internal.widget.LockPatternUtils;
import com.coui.appcompat.g;
import com.oplus.ota.R;
import com.oplus.otaui.activity.fragment.ConfirmPasswordFragment;
import com.oplus.otaui.util.LockScreenUtil$SecurityMode;
import ed.a;
import java.time.Duration;
import n8.l;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public class OtaInstallCheckBaseActivity extends AppCompatActivity {
    public LockScreenUtil$SecurityMode D;

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    public final void n0() {
        Window window = getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            window.getDecorView().setSystemUiVisibility(systemUiVisibility & (-8193));
        } else {
            window.getDecorView().setSystemUiVisibility(systemUiVisibility | Segment.SIZE);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if ((configuration.uiMode & 48) != (getResources().getConfiguration().uiMode & 48)) {
            n0();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (g.f()) {
            g.g(3, this);
        }
        a.I(this, "43", "password_verify");
        this.D = qd.a.b(this, new LockPatternUtils(this));
        l.c("OtaInstallCheckActivity", "Security mode=" + this.D);
        n0();
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new v(this, 4));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode = this.D;
        if (lockScreenUtil$SecurityMode != LockScreenUtil$SecurityMode.Numeric && lockScreenUtil$SecurityMode != LockScreenUtil$SecurityMode.Password) {
            getMenuInflater().inflate(R.menu.actionbar_cancel_menu, menu);
            menu.findItem(R.id.menu_cancel).setTitle(R.string.cancel);
            return true;
        }
        getMenuInflater().inflate(R.menu.lock_password_actionbar_menu, menu);
        menu.findItem(R.id.psd_menu_cancel).setTitle(R.string.cancel);
        MenuItem menuItemFindItem = menu.findItem(R.id.psd_menu_next);
        if (menuItemFindItem == null) {
            return true;
        }
        menuItemFindItem.setEnabled(false);
        menuItemFindItem.setTitle(getResources().getString(R.string.lock_password_complete));
        menuItemFindItem.setShowAsAction(6);
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_cancel && menuItem.getItemId() != R.id.psd_menu_cancel) {
            return false;
        }
        a.I(this, "42", "password_verify");
        finish();
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        g.i();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        u uVarY = h0().y(R.id.main_content);
        if (uVarY instanceof ConfirmPasswordFragment) {
            ConfirmPasswordFragment confirmPasswordFragment = (ConfirmPasswordFragment) uVarY;
            Duration duration = confirmPasswordFragment.s0;
            if (duration == null || duration.isZero()) {
                confirmPasswordFragment.h0(true);
            }
        }
    }
}
