package com.oplus.otaui.activity;

import android.app.Fragment;
import android.app.FragmentTransaction;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.f;
import androidx.appcompat.app.j;
import androidx.appcompat.app.v;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.o;
import androidx.emoji2.text.h;
import com.coui.appcompat.toolbar.AppBarBlurHelper;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.COUIDividerAppBarLayout;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.ota.R;
import com.oplus.ota.service.IOTAUICtrl;
import com.oplus.ota.service.OTAService;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.fragment.FragmentBusy;
import com.oplus.otaui.activity.fragment.FragmentIdle;
import com.oplus.otaui.activity.fragment.FragmentLocalUpdate;
import com.oplus.otaui.activity.fragment.FragmentNoWifi;
import dc.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import jd.a0;
import jd.b;
import jd.d;
import jd.m;
import jd.p;
import jd.q;
import jd.u;
import jd.w;
import jd.z;
import n8.g;
import n8.i;
import n8.k;
import n8.l;
import p000if.c;
import w1.e;

/* JADX INFO: loaded from: classes2.dex */
public class EntryActivity extends BaseActivity {
    public static final AtomicBoolean r0 = new AtomicBoolean(false);
    public static final float[] s0;
    public static final float[] t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static boolean f8212u0;
    public static boolean v0;
    public MenuItem H;
    public COUIToolbar O;
    public int P;
    public COUIDividerAppBarLayout Q;
    public j S;
    public String U;
    public int X;
    public long Y;
    public c Z;
    public Handler d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public m f8216e0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Fragment f8220i0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public AppBarBlurHelper.GradientBlurConfig f8222k0;
    public boolean m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final f f8224n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public IOTAUICtrl f8225o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final w f8226p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final z f8227q0;
    public boolean G = false;
    public EntryActivity I = null;
    public FragmentBusy J = null;
    public FragmentIdle K = null;
    public FragmentNoWifi L = null;
    public FragmentLocalUpdate M = null;
    public FrameLayout N = null;
    public boolean R = true;
    public boolean T = false;
    public String V = "";
    public String W = "";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f8213a0 = false;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final LinkedList f8214b0 = new LinkedList();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final SparseArray f8215c0 = new SparseArray();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f8217f0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f8218g0 = 1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f8219h0 = false;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final v f8221j0 = new v(this, 3);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f8223l0 = true;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(6);
        arrayList.add(7);
        s0 = new float[]{0.0f, 1.0f};
        t0 = new float[]{0.0f, 0.5f};
        f8212u0 = false;
        v0 = false;
    }

    public EntryActivity() {
        f fVar = new f(3);
        fVar.f424b = null;
        fVar.f424b = new WeakReference(this);
        this.f8224n0 = fVar;
        this.f8225o0 = null;
        this.f8226p0 = new w(this);
        this.f8227q0 = new z(this);
    }

    public static void x0(EntryActivity entryActivity, Runnable runnable) {
        c cVar = entryActivity.Z;
        if (cVar != null) {
            entryActivity.d0.removeCallbacks(cVar);
            entryActivity.Z = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = entryActivity.Y;
        long j3 = 1500 - (jCurrentTimeMillis - j2);
        if (j2 <= 0 || j3 <= 0) {
            entryActivity.Y = 0L;
            runnable.run();
        } else {
            c cVar2 = new c(2, entryActivity, runnable);
            entryActivity.Z = cVar2;
            entryActivity.d0.postDelayed(cVar2, j3);
        }
    }

    public static void y0(EntryActivity entryActivity) {
        if (entryActivity.f8225o0 == null) {
            l.c("EntryActivity", "mBackWorkService is null, so need wait connection operation over to install!");
            entryActivity.f8215c0.put(0, "query");
            return;
        }
        try {
            l.g("EntryActivity", "startQueryUpdate from activity");
            entryActivity.f8225o0.startQueryUpdate();
        } catch (RemoteException e3) {
            l.c("EntryActivity", e3.getMessage());
        }
    }

    public static void z0() {
        f8212u0 = true;
    }

    public final void A0() {
        l.c("EntryActivity", "bindOtaService");
        ComponentName componentName = new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService");
        Intent intent = new Intent();
        intent.setComponent(componentName);
        bindService(intent, this.f8226p0, 1);
    }

    public final void B0() {
        IOTAUICtrl iOTAUICtrl = this.f8225o0;
        if (iOTAUICtrl != null) {
            try {
                iOTAUICtrl.cancelDownload();
            } catch (RemoteException e3) {
                l.d("EntryActivity", " " + e3);
            }
        }
        O0(1);
    }

    public final void C0(Fragment fragment) {
        this.d0.post(new c(3, this, fragment));
    }

    public final void D0() {
        l.c("EntryActivity", "changeNowifiFragment: ");
        if (ic.f.f9938f.c("is_local_update", false)) {
            return;
        }
        f8212u0 = true;
        C0(this.L);
    }

    public final void E0() {
        X0();
        Intent intent = new Intent("oplus.intent.action.OTA_CLEAR_DATA_QUERY_AGAIN");
        intent.setComponent(new ComponentName(getPackageName(), OTAService.class.getName()));
        startService(intent);
        onNewIntent(new Intent());
    }

    public final void F0() {
        if (this.f8225o0 == null) {
            l.c("EntryActivity", "mBackWorkService is null, so need wait connection operation over to install!");
            this.f8215c0.put(0, "taste_db");
            return;
        }
        try {
            l.g("EntryActivity", "tasteUpdateData from activity");
            this.f8225o0.tasteUpdateData();
        } catch (RemoteException e3) {
            l.c("EntryActivity", e3.getMessage());
        }
    }

    public final void G0() {
        if (this.f8225o0 == null) {
            l.c("EntryActivity", "mBackWorkService is null, so need wait connection operation over to install!");
            this.f8215c0.put(0, "delete_data");
            return;
        }
        try {
            l.g("EntryActivity", "deletaOtaUpdateData from activity");
            this.f8225o0.deleteOtaData();
        } catch (RemoteException e3) {
            l.c("EntryActivity", e3.getMessage());
        }
    }

    public final void H0(String str, String str2) {
        if (this.f8225o0 == null) {
            l.c("EntryActivity", "mBackWorkService is null, so need wait connection operation");
            this.f8215c0.put(0, "description_err_feedback");
            this.V = str;
            this.W = str2;
            return;
        }
        try {
            l.g("EntryActivity", "descriptionErrFeedback");
            this.f8225o0.descriptionErrFeedback(str, str2);
        } catch (RemoteException e3) {
            l.c("EntryActivity", e3.getMessage());
        }
    }

    public final void I0() {
        WebView webView;
        FragmentBusy fragmentBusy = this.J;
        if (fragmentBusy != null && (webView = fragmentBusy.f8268i) != null) {
            if (fragmentBusy.G || fragmentBusy.F) {
                webView.evaluateJavascript("javascript:notifyH5ExitFullScreen()", new d(3));
                return;
            } else if (fragmentBusy.f8274u) {
                webView.evaluateJavascript("javascript:notifyH5EntryOTATheme()", new d(4));
                return;
            }
        }
        finish();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    public final void J0() {
        String stringExtra;
        boolean z10;
        FragmentBusy fragmentBusy;
        int iE = ic.f.f9938f.e(-1, "update_state");
        this.f8224n0.removeMessages(1000);
        this.f8224n0.removeMessages(DataTypeConstants.USER_ACTION);
        if (ic.f.f9938f.c("is_local_update", false)) {
            if (iE != 14) {
                M0(this.M);
                return;
            } else {
                M0(this.J);
                return;
            }
        }
        Intent intent = getIntent();
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra("button_click");
            } catch (Exception unused) {
                l.c("EntryActivity", "get button_click error!");
                stringExtra = null;
            }
            if (!TextUtils.isEmpty(stringExtra) && (stringExtra.equals("install_from_notification") || stringExtra.equals("install_from_dialog"))) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            new b(this, this.f8224n0, 2).execute(new Integer[0]);
        }
        if (this.f8213a0) {
            this.f8213a0 = false;
            return;
        }
        f8212u0 = false;
        if (this.G && (fragmentBusy = this.J) != null && fragmentBusy.isAdded()) {
            FragmentBusy fragmentBusy2 = this.J;
            LinkedList linkedList = this.f8214b0;
            if (fragmentBusy2 != null) {
                linkedList.remove(fragmentBusy2);
            }
            FragmentBusy fragmentBusy3 = new FragmentBusy();
            this.J = fragmentBusy3;
            linkedList.add(fragmentBusy3);
            l.c("EntryActivity", "recreateBusyFragment");
        }
        this.G = false;
        FragmentBusy fragmentBusy4 = this.J;
        fragmentBusy4.f8276w = true;
        fragmentBusy4.w0();
        M0(this.J);
        this.f8224n0.sendEmptyMessageDelayed(1000, 10000L);
    }

    public final boolean K0(int i9) {
        boolean zC = ic.f.f9938f.c("is_local_update", false);
        a.q("isLocalUpdate:", "EntryActivity", zC);
        if (zC) {
            boolean z10 = ic.f.f9938f.i("local_pkg_wipe").compareTo("1") == 0;
            a.q("isWipeMode:", "EntryActivity", z10);
            if (z10) {
                qd.f fVarD = qd.f.d();
                if (fVarD != null) {
                    this.M.y(i9);
                    fVarD.n(this.I);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean L0() {
        FragmentLocalUpdate fragmentLocalUpdate = this.M;
        if (fragmentLocalUpdate == null || !fragmentLocalUpdate.isAdded()) {
            return false;
        }
        Fragment fragment = this.f8220i0;
        FragmentLocalUpdate fragmentLocalUpdate2 = this.M;
        if (fragment == fragmentLocalUpdate2) {
            return true;
        }
        return fragmentLocalUpdate2.isVisible();
    }

    public final void M0(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        try {
            if (ic.f.f9938f.c("is_local_update", false)) {
                invalidateOptionsMenu();
            }
            if (fragment.isAdded()) {
                this.f8220i0 = fragment;
                FragmentBusy fragmentBusy = this.J;
                if (fragment == fragmentBusy && fragmentBusy.isAdded()) {
                    this.J.B0();
                } else {
                    FragmentLocalUpdate fragmentLocalUpdate = this.M;
                    if (fragment == fragmentLocalUpdate && fragmentLocalUpdate.isAdded()) {
                        this.M.a();
                    }
                }
                c1();
                return;
            }
            l.c("EntryActivity", "try to mainChangeFragment ...." + fragment.toString());
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            Fragment fragment2 = this.f8220i0;
            FragmentBusy fragmentBusy2 = this.J;
            if (fragment2 == fragmentBusy2 && fragment == this.K) {
                fragmentTransactionBeginTransaction.addSharedElement(fragmentBusy2.getView().findViewById(R.id.tv_check_update_message), "sharedElementTransition");
            }
            this.f8220i0 = fragment;
            fragmentTransactionBeginTransaction.replace(R.id.fragment_place, fragment);
            fragmentTransactionBeginTransaction.show(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.d0.post(new q(this, 3));
        } catch (Exception e3) {
            l.c("EntryActivity", e3.getMessage());
        }
    }

    public final void N0() {
        l.c("EntryActivity", "newChangeNowifiFragment: ");
        f8212u0 = true;
        C0(this.L);
    }

    public final void O0(int i9) {
        this.f8224n0.post(new h(this, i9, 7));
    }

    public final void P0() {
        l.c("EntryActivity", "notifyToolbarLayoutChanged: isFloatingToolbar=" + this.R);
        Fragment fragment = this.f8220i0;
        if ((fragment instanceof a0) && fragment.isAdded()) {
            ((a0) this.f8220i0).b(this.R);
        }
    }

    public final void Q0() {
        if (ic.f.f9938f.c("status_verify_ota_package", false)) {
            l.i("EntryActivity", "ota in verify, cannot stop");
            return;
        }
        IOTAUICtrl iOTAUICtrl = this.f8225o0;
        if (iOTAUICtrl == null) {
            l.i("EntryActivity", "pauseDownload, mBackWorkService is null, so need wait connection operation over to download!");
            this.f8215c0.put(0, "pause_download");
            return;
        }
        try {
            iOTAUICtrl.pauseDownload();
        } catch (RemoteException e3) {
            l.d("EntryActivity", " " + e3);
        }
        r0.set(true);
        O0(4);
    }

    public final void R0(int i9, String str) {
        g.z(this.I, true);
        this.f8224n0.removeMessages(1000);
        this.f8224n0.removeMessages(DataTypeConstants.USER_ACTION);
        c cVar = this.Z;
        if (cVar != null) {
            this.d0.removeCallbacks(cVar);
            this.Z = null;
        }
        ic.f.f9938f.p("is_local_update", true);
        ic.f.f9938f.u(str, "local_pkg_uri");
        ic.f.f9938f.r(14, "update_state");
        ic.f.f9938f.p("local_update_notify", true);
        this.T = true;
        this.Y = System.currentTimeMillis();
        FragmentBusy fragmentBusy = this.J;
        fragmentBusy.f8276w = true;
        fragmentBusy.w0();
        C0(this.J);
        if (this.f8225o0 == null) {
            l.c("EntryActivity", "mBackWorkService is null, so need wait connection");
            this.U = str;
            this.X = i9;
            this.f8215c0.put(0, "local_update_check");
            return;
        }
        try {
            l.g("EntryActivity", "prepareCheckLocalFile from activity");
            this.f8225o0.checkLocalFile(str, i9);
        } catch (RemoteException e3) {
            l.c("EntryActivity", e3.getMessage());
        }
    }

    public final void S0(String str) {
        String string;
        int iE;
        l.g("EntryActivity", "prepareDownload");
        if (i.b(this) == 0 && (1 == (iE = ic.f.f9938f.e(-1, "update_state")) || 5 == iE || 4 == iE)) {
            l.c("EntryActivity", "network is not OK!");
            Toast.makeText(this, R.string.network_error, 0).show();
            return;
        }
        if (g.o1(this.I)) {
            l.c("EntryActivity", "under roaming popup can not download dialog");
            qd.f.d().l(this.I);
            O0(ic.f.f9938f.e(-1, "update_state"));
            return;
        }
        if (1 != dd.a.H(this.I)) {
            qd.f.d().j(123476, this.I);
            return;
        }
        int iB = i.b(this.I);
        if (1 != iB) {
            int i9 = Settings.Global.getInt(this.I.getContentResolver(), "auto_download_network_type", 1);
            boolean z10 = hd.b.f9631i == 3;
            if (i9 == 3 && !z10) {
                qd.f.d().c(this.I);
            }
            Z0(1, str);
            return;
        }
        long jN = ic.b.f9933g.n();
        long jM = ic.b.f9933g.m();
        if (jN > 0 && jM >= jN) {
            StringBuilder sbK = a.k("remainingBytes=", jN - jM, ", totalSize=");
            sbK.append(jN);
            sbK.append(", downloaded=");
            sbK.append(jM);
            sbK.append(", net=");
            sbK.append(iB);
            sbK.append(", downloadType=");
            sbK.append(str);
            l.c("EntryActivity", sbK.toString());
            Z0(1, str);
            return;
        }
        if (!hd.b.f9637o && hg.c.u(this.I) == 1) {
            l.c("EntryActivity", "popup 2G can not download dialog");
            qd.f.d().k(this.I);
            O0(ic.f.f9938f.e(-1, "update_state"));
            return;
        }
        String string2 = String.format(this.I.getResources().getString(R.string.notify_data_network_download), g.Y(this.I, jN - jM));
        String string3 = getString(R.string.download_next);
        int i10 = hd.b.f9647z;
        a.m(i10, "download notice type = ", "EntryActivity");
        if (i10 == 1) {
            string2 = this.I.getString(R.string.dtmobile_notify_title);
            string = this.I.getString(R.string.dtmobile_notify_one);
        } else if (i10 == 2) {
            string2 = this.I.getString(R.string.dtmobile_notify_title);
            string = this.I.getString(R.string.dtmobile_notify_one) + "\n" + this.I.getString(R.string.dtmobile_notify_two);
        } else {
            if (i10 == 3) {
                string2 = this.I.getString(R.string.altice_download_in_nowifi);
            }
            string = null;
        }
        e eVar = new e(this.I, 2131820877);
        j jVar = this.S;
        if (jVar != null && jVar.isShowing()) {
            this.S.dismiss();
        }
        eVar.C(string2);
        eVar.v(R.string.cancel, null);
        eVar.t(string);
        eVar.h(string3, new u(this, str, 0));
        ((androidx.appcompat.app.e) eVar.f477b).f410n = false;
        this.S = eVar.a();
        eVar.q(true);
        this.S.show();
        eVar.G();
    }

    public final void T0() {
        EntryActivity entryActivity = this.I;
        if (entryActivity == null) {
            return;
        }
        int iE = re.c.E(entryActivity);
        if (iE != 4) {
            if (iE == 3) {
                if (ec.g.q()) {
                    qd.f.d().j(20201217, this.I);
                    return;
                } else {
                    qd.f.d().j(202008122, this.I);
                    return;
                }
            }
            if (iE == 1) {
                qd.f.d().o(this.I, new hd.m(6));
                return;
            } else {
                if (iE == 2) {
                    Toast.makeText(this.I, R.string.sdcard_maybe_unmounted, 0).show();
                    return;
                }
                return;
            }
        }
        int iE2 = ic.f.f9938f.e(-1, "update_state");
        if (iE2 == 12) {
            U0();
            return;
        }
        if (iE2 == 7 || iE2 == 30) {
            if (K0(iE2)) {
                return;
            }
            Y0();
            return;
        }
        if (iE2 == 6 || iE2 == 32) {
            if (K0(iE2)) {
                return;
            }
            a1();
        } else {
            if (iE2 != 33) {
                a.v(iE2, "prepareInstall, error state = ", "EntryActivity");
                return;
            }
            String strI = ic.f.f9938f.i("local_pkg_uri");
            if (g.Z(this.I, Uri.parse(strI)).contains("oplus_component_local.zip")) {
                R0(0, strI);
            } else {
                if (K0(iE2)) {
                    return;
                }
                a1();
            }
        }
    }

    public final void U0() {
        if (dd.a.V(this.I)) {
            qd.f.d().o(this.I, new hd.m(5));
            return;
        }
        if (this.f8225o0 == null) {
            l.c("EntryActivity", "mBackWorkService is null, so need wait connection operation");
            this.f8215c0.put(0, "ab_update_reboot");
            return;
        }
        try {
            l.g("EntryActivity", "rebootToSwitchSlot from activity");
            qd.f.d().p(this.I);
            this.f8225o0.rebootToSwitchSlot();
        } catch (RemoteException e3) {
            l.c("EntryActivity", e3.getMessage());
        }
    }

    public final void V0(String str) {
        if (this.f8225o0 == null) {
            l.i("EntryActivity", "retryDownload, mBackWorkService is null, so need wait connection operation over to download!");
            SparseArray sparseArray = this.f8215c0;
            sparseArray.put(0, "retry_download");
            sparseArray.put(1, str);
            return;
        }
        B0();
        if (g.c0()) {
            S0(str);
        } else if (g.v(this.I, str)) {
            S0(str);
        }
    }

    public final void W0(boolean z10) {
        AppBarBlurHelper.GradientBlurConfig gradientBlurConfig;
        a.q("setBlurEnabled: ", "EntryActivity", z10);
        COUIDividerAppBarLayout cOUIDividerAppBarLayout = this.Q;
        if (cOUIDividerAppBarLayout == null || (gradientBlurConfig = this.f8222k0) == null) {
            return;
        }
        if (!z10) {
            cOUIDividerAppBarLayout.setGradientBlurEnabled(false);
            AppBarBlurHelper.clearGradientBlurForAppBar(this.Q);
        } else {
            AppBarBlurHelper.setGradientBlurConfig(cOUIDividerAppBarLayout, gradientBlurConfig);
            AppBarBlurHelper.setGradientBlurBgColor(L0() ? -2829100 : -15592942);
            this.Q.setGradientBlurEnabled(true);
            AppBarBlurHelper.refreshGradientBlurConfig(this.Q);
        }
    }

    public final void X0() {
        if (this.J == null || isFinishing() || isDestroyed()) {
            return;
        }
        if (!this.J.isAdded() || this.J.f8273t) {
            if (this.J.isAdded()) {
                FragmentBusy fragmentBusy = this.J;
                LinkedList linkedList = this.f8214b0;
                if (fragmentBusy != null) {
                    linkedList.remove(fragmentBusy);
                }
                FragmentBusy fragmentBusy2 = new FragmentBusy();
                this.J = fragmentBusy2;
                linkedList.add(fragmentBusy2);
                l.c("EntryActivity", "recreateBusyFragment");
            } else if (this.J.f8276w) {
                return;
            }
            FragmentBusy fragmentBusy3 = this.J;
            fragmentBusy3.f8276w = true;
            fragmentBusy3.w0();
            M0(this.J);
        }
    }

    public final void Y0() {
        if (this.f8225o0 == null) {
            l.c("EntryActivity", "mBackWorkService is null, so need wait connection operation");
            this.f8215c0.put(0, "ab_update_start");
            return;
        }
        try {
            l.g("EntryActivity", "startABUpdate from activity");
            ic.f.f9938f.p("have_manually_download", true);
            this.f8225o0.startABUpdate();
            O0(8);
        } catch (RemoteException e3) {
            l.c("EntryActivity", e3.getMessage());
        }
    }

    public final void Z0(int i9, String str) {
        this.f8218g0 = i9;
        if (this.f8225o0 == null) {
            l.i("EntryActivity", "mBackWorkService is null, so need wait connection operation over to download!");
            this.f8215c0.put(0, "download");
            this.f8215c0.put(1, str);
            return;
        }
        try {
            l.g("EntryActivity", "real start download");
            ic.f.f9938f.p("have_manually_download", true);
            this.f8225o0.startDownload(i9, str);
        } catch (RemoteException e3) {
            l.d("EntryActivity", " " + e3);
        }
        r0.set(false);
        O0(2);
    }

    public final void a1() {
        if (this.f8225o0 == null) {
            l.c("EntryActivity", "mBackWorkService is null, so need wait connection operation over to install!");
            this.f8215c0.put(0, "install");
            return;
        }
        try {
            ic.f.f9938f.p("have_manually_download", true);
            if (!ic.f.f9938f.c("is_local_update", false)) {
                qd.f.d().p(this.I);
                l.c("EntryActivity", "startInstall state = " + ic.f.f9938f.e(-1, "update_state"));
                O0(ic.f.f9938f.e(-1, "update_state"));
            } else if (ec.g.m()) {
                O0(8);
            } else {
                O0(31);
            }
            this.f8225o0.startInstall(true);
        } catch (RemoteException e3) {
            l.d("EntryActivity", " " + e3);
        }
    }

    public final void b1() {
        Window window = getWindow();
        if (window == null) {
            return;
        }
        View decorView = window.getDecorView();
        boolean zW0 = (!this.R || L0()) ? g.W0(this) : true;
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(zW0 ? systemUiVisibility & (-17) : systemUiVisibility | 16);
    }

    public final void c1() {
        boolean z10 = this.R;
        if (!z10 || !this.f8223l0) {
            W0(z10);
        } else if (!this.m0) {
            this.m0 = true;
            View decorView = getWindow() != null ? getWindow().getDecorView() : null;
            if (decorView == null) {
                W0(true);
                this.f8223l0 = false;
                this.m0 = false;
            } else {
                decorView.post(new c(4, this, decorView));
            }
        }
        if (this.O != null) {
            boolean zW0 = (!this.R || L0()) ? g.W0(this) : true;
            int i9 = zW0 ? 2131821506 : 2131821507;
            l.c("EntryActivity", "applyToolbarTheme: floating=" + this.R + " localUpdate=" + L0() + " useDark=" + zW0);
            if (i9 != this.P) {
                Context context = this.O.getContext();
                context.getTheme().applyStyle(i9, true);
                if (context.getResources().getBoolean(R.bool.support_theme_overlay)) {
                    String str = y2.b.f13646b;
                    y2.a.f13645a.a(context);
                }
                this.O.refresh();
                COUIToolbar cOUIToolbar = this.O;
                if (cOUIToolbar != null) {
                    int i10 = zW0 ? -1 : -16777216;
                    cOUIToolbar.tintNavigationIconDrawable(i10);
                    this.O.setMenuViewColor(i10);
                    this.O.setTitleTextColor(i10);
                }
                invalidateOptionsMenu();
                this.O.post(new q(this, 5));
                this.P = i9;
            }
            this.O.setNavigationOnClickListener(new p(this, 0));
            if (this.O.getMenuView() != null) {
                this.O.getMenuView().setUseBackgroundBlur(this.R);
            }
            this.O.setBackgroundColor(this.R ? 0 : a8.e.v(R.color.new_background_color, this.I));
            this.O.setPopupTheme(i9);
        }
        b1();
        if (!((!this.R || L0()) ? g.W0(this) : true)) {
            e9.a.c0(this);
            return;
        }
        WindowInsetsController insetsController = getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.setSystemBarsAppearance(0, 8);
        }
    }

    public final void d1() {
        boolean zL = n8.h.L(this);
        boolean zJ = n8.h.J();
        boolean zO = n8.h.O();
        boolean zL1 = g.l1(this);
        boolean z10 = zL || zO;
        boolean z11 = !z10 || zL1 || zJ;
        l.c("EntryActivity", "updateToolbarLayoutForFoldState: isFoldedOpen=" + zL + ", isTablet=" + zO + ", isLargeScreen=" + z10 + ", shouldFloat=" + z11 + ", mIsFloatingToolbar=" + this.R + ", useSplit=" + zL1 + ", isFlip: " + zJ);
        if (this.R == z11) {
            c1();
            l.c("EntryActivity", "updateToolbarLayoutForFoldState: state unchanged, skip");
            return;
        }
        ConstraintLayout constraintLayout = findViewById(R.id.fragment_place).getParent() instanceof ConstraintLayout ? (ConstraintLayout) this.N.getParent() : null;
        if (constraintLayout == null) {
            l.d("EntryActivity", "updateToolbarLayoutForFoldState: rootLayout is null");
            return;
        }
        o oVar = new o();
        oVar.d(constraintLayout);
        if (!z10 || zL1) {
            this.R = true;
            oVar.e(0, 3);
            this.O.setBackgroundColor(0);
            l.c("EntryActivity", "updateToolbarLayoutForFoldState: small screen, floating layout");
        } else {
            this.R = false;
            oVar.e(R.id.colorAppBarLayout, 4);
            this.O.setBackgroundColor(a8.e.v(R.color.new_background_color, this.I));
            l.c("EntryActivity", "updateToolbarLayoutForFoldState: large screen, normal layout");
        }
        oVar.b(constraintLayout);
        c1();
        COUIDividerAppBarLayout cOUIDividerAppBarLayout = this.Q;
        if (cOUIDividerAppBarLayout != null) {
            cOUIDividerAppBarLayout.post(new q(this, 2));
        } else {
            P0();
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity
    public final boolean o0() {
        FragmentBusy fragmentBusy = this.J;
        if (fragmentBusy != null) {
            return fragmentBusy.G || fragmentBusy.F;
        }
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (i9 == 1 || i9 == 2 || (i9 == 100 && i10 == 0)) {
            this.f8213a0 = true;
            return;
        }
        if (i9 == 100 && i10 == -1 && intent != null) {
            Uri data = intent.getData();
            l.d("EntryActivity", "uri = " + data);
            try {
                getContentResolver().takePersistableUriPermission(data, 1);
                l.c("EntryActivity", "uri is granted");
            } catch (SecurityException unused) {
                l.d("EntryActivity", "takePersistableUriPermission ex");
            }
            if (!re.c.I(this.I) || re.c.a()) {
                R0(0, data.toString());
            } else {
                l.d("EntryActivity", "isLocalUpdateDisabled is true");
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i9 = Settings.Global.getInt(getContentResolver(), "oplus_system_folding_mode", -1);
        boolean zL = n8.h.L(this);
        boolean zJ = n8.h.J();
        boolean z10 = this.F;
        boolean zO = n8.h.O();
        l.c("EntryActivity", "onConfigurationChanged, isFlip:" + zJ + ", folderState:" + i9 + ", isFoldedChange:" + z10 + ", isFolded:" + zL + ", isTableDevice:" + zO);
        if (zJ) {
            l.c("EntryActivity", "flip device, do not answer onConfigurationChanged");
            return;
        }
        if (i9 == -1 && !zO) {
            l.c("EntryActivity", "device is not foldable, do not answer onConfigurationChanged");
            return;
        }
        if (i9 != -1 || zO) {
            d1();
        }
        if (!z10 && i9 != 1 && !zO) {
            l.c("EntryActivity", "no foldedChange, do not answer onConfigurationChanged");
            return;
        }
        FragmentBusy fragmentBusy = this.J;
        if (fragmentBusy == null || !fragmentBusy.isAdded()) {
            return;
        }
        FragmentBusy fragmentBusy2 = this.J;
        EntryActivity entryActivity = fragmentBusy2.f8263b;
        if (entryActivity != null) {
            fragmentBusy2.b(entryActivity.R);
        } else {
            fragmentBusy2.u0(false);
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l.c("EntryActivity", "onCreate");
        setContentView(R.layout.entry_activity);
        this.I = this;
        e9.a.c0(this);
        Window window = getWindow();
        if (window != null) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1536);
            window.setNavigationBarColor(0);
            window.setNavigationBarContrastEnforced(false);
            b1();
        }
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.toolbar);
        this.O = cOUIToolbar;
        cOUIToolbar.setTitle(R.string.app_name);
        this.O.inflateMenu(R.menu.main_activity_action_icon);
        this.O.getMenuView().setUseBackgroundBlur(true);
        m0(this.O);
        this.O.setMaterialEffectType(1);
        this.O.setBackgroundColor(0);
        this.O.setNavigationOnClickListener(new p(this, 1));
        COUIDividerAppBarLayout cOUIDividerAppBarLayout = (COUIDividerAppBarLayout) findViewById(R.id.colorAppBarLayout);
        this.Q = cOUIDividerAppBarLayout;
        cOUIDividerAppBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.Q.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        this.N = (FrameLayout) findViewById(R.id.fragment_place);
        float[] fArr = s0;
        float[] fArr2 = t0;
        this.f8222k0 = new AppBarBlurHelper.GradientBlurConfig(null, null, null, 0, 0, 0, fArr, fArr2, fArr, fArr2);
        d1();
        Intent intent = getIntent();
        if (intent != null) {
            onNewIntent(intent);
            this.f8219h0 = intent.getBooleanExtra("isTasteShowVerInfo", false);
        }
        if (dd.a.M(this.I)) {
            Toast.makeText(this.I, R.string.system_update_managed_by_policy, 0).show();
            finish();
        }
        this.J = new FragmentBusy();
        this.K = new FragmentIdle();
        this.L = new FragmentNoWifi();
        this.M = new FragmentLocalUpdate();
        this.f8214b0.add(this.J);
        this.f8214b0.add(this.M);
        this.d0 = new Handler(Looper.getMainLooper());
        m mVar = new m(this, new Handler(), 1);
        this.f8216e0 = mVar;
        EntryActivity entryActivity = this.I;
        mVar.f10479b = entryActivity;
        ContentResolver contentResolver = entryActivity.getContentResolver();
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Settings.System.getUriFor("DarkMode_BackgroundMaxL_System"), false, mVar);
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            v0 = intent2.getBooleanExtra("forbid_check_update", false);
            String stringExtra = intent2.getStringExtra("jumpToDescriptionActivity");
            if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals("yes")) {
                v0 = true;
            }
            l.c("EntryActivity", "no need check update:" + v0);
        } else {
            v0 = false;
        }
        int iE = ic.f.f9938f.e(-1, "update_state");
        if (this.f8219h0) {
            if (iE < 1) {
                FragmentBusy fragmentBusy = this.J;
                fragmentBusy.f8276w = true;
                fragmentBusy.w0();
            }
            C0(this.J);
            if (iE < 1) {
                F0();
            } else {
                this.f8224n0.sendEmptyMessage(1002);
            }
        } else {
            J0();
        }
        getWindow().getDecorView().post(new q(this, 1));
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        int i9 = 1;
        l.c("EntryActivity", "onCreateOptionsMenu");
        getMenuInflater().inflate(R.menu.main_activity_action_icon, menu);
        int i10 = 0;
        if (menu == null) {
            return false;
        }
        String str = g.f11863a;
        MenuItem menuItemFindItem = menu.findItem(R.id.auto_update_settings);
        if (menuItemFindItem != null) {
            menuItemFindItem.setOnMenuItemClickListener(new jd.v(this, i10));
        }
        if (!hd.b.f9630h || g.Z0()) {
            menu.removeItem(R.id.appointment_label);
        } else {
            MenuItem menuItemFindItem2 = menu.findItem(R.id.appointment_label);
            if (menuItemFindItem2 != null) {
                menuItemFindItem2.setOnMenuItemClickListener(new jd.v(this, i9));
            }
        }
        boolean z10 = Settings.Global.getInt(this.I.getContentResolver(), "development_settings_enabled", 0) != 0;
        l.c("CommonUtil", "settingEnabled value = " + z10);
        l.c("EntryActivity", "showLocalUpdateEntry: " + z10 + " isLocalUpdateChannel: false");
        MenuItem menuItemFindItem3 = menu.findItem(R.id.local_upgrade);
        this.H = menuItemFindItem3;
        if (menuItemFindItem3 != null) {
            menuItemFindItem3.setEnabled(true);
            this.H.setOnMenuItemClickListener(new jd.v(this, 2));
            FragmentLocalUpdate fragmentLocalUpdate = this.M;
            if (fragmentLocalUpdate != null && fragmentLocalUpdate.isAdded()) {
                this.M.a();
            }
        }
        return true;
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        int iE = ic.f.f9938f.e(-1, "update_state");
        boolean zC = ic.f.f9938f.c("is_local_update", false);
        l.d("EntryActivity", "onDestroy otaState = " + iE + ", isLocalUpdate = " + zC);
        this.d0.removeCallbacksAndMessages(null);
        this.f8224n0.removeCallbacksAndMessages(null);
        if (zC && (iE == 6 || iE == 7 || iE == 15 || iE == 16 || iE == 30 || iE == 35 || iE == 32 || iE == 33)) {
            l.d("EntryActivity", "onDestroy -> removeLocalUpdateData");
            EntryActivity entryActivity = this.I;
            ArrayList arrayList = dd.a.f8590a;
            g.j(entryActivity);
            g.z(entryActivity, true);
            g.D(entryActivity);
            g.C(this.I);
        }
        IOTAUICtrl iOTAUICtrl = this.f8225o0;
        if (iOTAUICtrl != null) {
            try {
                iOTAUICtrl.unRegisterUpdateObserver(hashCode());
            } catch (RemoteException e3) {
                l.c("EntryActivity", e3.getMessage());
            }
        }
        unbindService(this.f8226p0);
        l.c("EntryActivity", "unbindService");
        EntryActivity entryActivity2 = this.I;
        if (entryActivity2 != null) {
            entryActivity2.getContentResolver().unregisterContentObserver(this.f8216e0);
        }
        l.c("EntryActivity", "onDestroy, leave :ui to system reclaim");
    }

    /* JADX WARN: Code duplicated, block: B:69:0x029f  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        int i9;
        int intExtra;
        String string;
        super.onNewIntent(intent);
        l.c("EntryActivity", "onNewIntent");
        setIntent(intent);
        if (intent.getBooleanExtra("action_cancel_notification", false)) {
            hd.g.j(this.I).b();
        }
        if (intent.hasExtra("show_dialog_type")) {
            long longExtra = intent.getLongExtra("show_dialog_request_id", -1L);
            String str = "downloadType";
            if (longExtra != -1 && longExtra == ic.f.f9938f.g("last_handled_dialog_request_id", -1L)) {
                l.c("EntryActivity", "skip consumed dialog request: dialogType=" + intent.getIntExtra("show_dialog_type", -1) + ", requestId=" + intent.getLongExtra("show_dialog_request_id", -1L));
                int intExtra2 = intent.getIntExtra("show_dialog_type", -1);
                intent.removeExtra("show_dialog_type");
                intent.removeExtra("show_dialog_request_id");
                if (intExtra2 == 1005) {
                    intent.removeExtra("downloadType");
                }
                setIntent(intent);
                return;
            }
            long longExtra2 = intent.getLongExtra("show_dialog_request_id", -1L);
            if (longExtra2 != -1) {
                ic.f.f9938f.s("last_handled_dialog_request_id", longExtra2);
            }
            hd.g.j(this.I).b();
            int intExtra3 = intent.getIntExtra("show_dialog_type", -1);
            l.c("EntryActivity", "handleDialogRequest: dialogType=" + intExtra3 + ", requestId=" + intent.getLongExtra("show_dialog_request_id", -1L));
            if (intExtra3 == 1) {
                qd.f.d().o(this.I, new hd.m(7));
            } else if (intExtra3 == 2) {
                Toast.makeText(this.I, R.string.sdcard_maybe_unmounted, 0).show();
            } else if (intExtra3 == 123476) {
                qd.f.d().j(123476, this.I);
            } else if (intExtra3 == 20201217) {
                qd.f.d().j(20201217, this.I);
            } else {
                if (intExtra3 != 202008122) {
                    switch (intExtra3) {
                        case DataTypeConstants.USER_ACTION /* 1001 */:
                            Toast.makeText(this.I, R.string.network_error, 0).show();
                            break;
                        case 1002:
                            qd.f.d().l(this.I);
                            O0(ic.f.f9938f.e(-1, "update_state"));
                            break;
                        case DataTypeConstants.PAGE_VISIT /* 1003 */:
                            str = "downloadType";
                            qd.f.d().k(this.I);
                            O0(ic.f.f9938f.e(-1, "update_state"));
                            i9 = -1;
                            break;
                        case DataTypeConstants.EXCEPTION /* 1004 */:
                            qd.f.d().c(this.I);
                            break;
                        case DataTypeConstants.SPECIAL_APP_START /* 1005 */:
                            String stringExtra = intent.getStringExtra("downloadType");
                            if (stringExtra == null) {
                                l.i("EntryActivity", "showDataNetworkDownloadDialog: downloadType is null, use default value");
                                stringExtra = "notifyManualDownloadInstall";
                            }
                            long jN = ic.b.f9933g.n();
                            long jM = ic.b.f9933g.m();
                            if (jN > 0 && jM >= jN) {
                                int iB = i.b(this.I);
                                StringBuilder sbK = a.k("remainingBytes=", jN - jM, ", totalSize=");
                                sbK.append(jN);
                                sbK.append(", downloaded=");
                                sbK.append(jM);
                                sbK.append(", net=");
                                sbK.append(iB);
                                sbK.append(", downloadType=");
                                sbK.append(stringExtra);
                                l.c("EntryActivity", sbK.toString());
                                Z0(1, stringExtra);
                            } else {
                                String string2 = String.format(this.I.getResources().getString(R.string.notify_data_network_download), g.Y(this.I, jN - jM));
                                String string3 = getString(R.string.download_next);
                                int i10 = hd.b.f9647z;
                                a.m(i10, "download notice type = ", "EntryActivity");
                                if (i10 == 1) {
                                    string2 = this.I.getString(R.string.dtmobile_notify_title);
                                    string = this.I.getString(R.string.dtmobile_notify_one);
                                } else if (i10 == 2) {
                                    string2 = this.I.getString(R.string.dtmobile_notify_title);
                                    string = this.I.getString(R.string.dtmobile_notify_one) + "\n" + this.I.getString(R.string.dtmobile_notify_two);
                                } else {
                                    if (i10 == 3) {
                                        string2 = this.I.getString(R.string.altice_download_in_nowifi);
                                    }
                                    string = null;
                                }
                                e eVar = new e(this.I, 2131820877);
                                j jVar = this.S;
                                if (jVar != null && jVar.isShowing()) {
                                    this.S.dismiss();
                                }
                                eVar.C(string2);
                                eVar.v(R.string.cancel, null);
                                eVar.t(string);
                                eVar.h(string3, new u(this, stringExtra, 1));
                                ((androidx.appcompat.app.e) eVar.f477b).f410n = false;
                                this.S = eVar.a();
                                eVar.q(true);
                                this.S.show();
                                eVar.G();
                            }
                            break;
                        default:
                            l.i("EntryActivity", "handleDialogRequest: unknown dialog type=" + intExtra3);
                            str = "downloadType";
                            i9 = -1;
                            break;
                    }
                    intExtra = intent.getIntExtra("show_dialog_type", i9);
                    intent.removeExtra("show_dialog_type");
                    intent.removeExtra("show_dialog_request_id");
                    if (intExtra == 1005) {
                        intent.removeExtra(str);
                    }
                    setIntent(intent);
                }
                qd.f.d().j(202008122, this.I);
            }
            i9 = -1;
            intExtra = intent.getIntExtra("show_dialog_type", i9);
            intent.removeExtra("show_dialog_type");
            intent.removeExtra("show_dialog_request_id");
            if (intExtra == 1005) {
                intent.removeExtra(str);
            }
            setIntent(intent);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        final long jCurrentTimeMillis = (System.currentTimeMillis() - this.f8217f0) / 1000;
        new Thread(new Runnable() { // from class: jd.s
            @Override // java.lang.Runnable
            public final void run() {
                EntryActivity entryActivity = this.f10490a;
                long j2 = jCurrentTimeMillis;
                EntryActivity entryActivity2 = entryActivity.I;
                ArrayMap arrayMap = new ArrayMap();
                arrayMap.put("stay_time", String.valueOf(j2));
                arrayMap.put("ota_status", String.valueOf(ic.f.f9938f.e(-1, "update_state")));
                arrayMap.put("test_mode", String.valueOf(n8.g.D0()));
                dc.a.d(arrayMap, new StringBuilder("report quit main page: "), "DcsUtil", "2002").onCommon(entryActivity2, "ota_report", "quit_main_page", arrayMap);
            }
        }).start();
        this.f8224n0.removeMessages(DataTypeConstants.PAGE_VISIT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.app.Activity, androidx.fragment.app.FragmentActivity, com.oplus.otaui.activity.EntryActivity] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v6, types: [int] */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        String stringExtra;
        ?? Equals;
        int intExtra;
        boolean booleanExtra;
        super.onResume();
        l.c("EntryActivity", "onResume");
        this.f8217f0 = System.currentTimeMillis();
        if (f8212u0) {
            J0();
        }
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra2 = intent.getStringExtra("jumpToDescriptionActivity");
            if (!TextUtils.isEmpty(stringExtra2) && stringExtra2.equals("yes")) {
                onNewIntent(new Intent());
                C0(this.J);
            }
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            String stringExtra3 = null;
            try {
                stringExtra = intent2.getStringExtra("local_file_uri");
            } catch (Exception unused) {
                l.c("EntryActivity", "get local_file_uri error!");
                stringExtra = null;
            }
            if (TextUtils.isEmpty(stringExtra)) {
                try {
                    stringExtra = intent2.getStringExtra("local_file_path");
                    Equals = TextUtils.equals(intent2.getStringExtra("request_from"), "engineermode");
                } catch (Exception unused2) {
                    l.c("EntryActivity", "get local_file_path error!");
                    Equals = 0;
                }
            } else {
                Equals = 0;
            }
            l.c("EntryActivity", "getExtraStringFromIntent local_file_uri = " + stringExtra);
            if (ec.g.m() && stringExtra != null && !stringExtra.isEmpty()) {
                R0(Equals, stringExtra);
                intent2.removeExtra("local_file_uri");
                onNewIntent(new Intent());
                return;
            }
            String stringExtra4 = intent2.getStringExtra("enter_from");
            if (TextUtils.isEmpty(stringExtra4) || !stringExtra4.equals("otaCard")) {
                intExtra = 1;
            } else {
                l.c("EntryActivity", "enter ota from otaCard");
                intExtra = 5;
            }
            try {
                stringExtra3 = intent2.getStringExtra("button_click");
                booleanExtra = intent2.getBooleanExtra("cancel_notify", false);
            } catch (Exception unused3) {
                l.c("EntryActivity", "get button_click error!");
                booleanExtra = false;
            }
            if (booleanExtra) {
                hd.g.j(this.I).b();
                hd.g.j(this.I).e();
            }
            if (stringExtra3 != null) {
                int iE = ic.f.f9938f.e(-1, "update_state");
                l.i("EntryActivity", "getExtraStringFromIntent notify=" + stringExtra3 + ",state = " + iE);
                if (stringExtra3.equals("install_from_notification")) {
                    String str = (String) ic.f.f9938f.l("3,5,7,7,7", "upgrade_install_notify_time_interval");
                    int iE2 = ic.f.f9938f.e(0, "show_install_notify_count_dcs");
                    ArrayMap arrayMap = new ArrayMap();
                    arrayMap.put("notification_type", String.valueOf(2));
                    arrayMap.put("frequency", str);
                    arrayMap.put("notify_cur_index", String.valueOf(iE2));
                    arrayMap.put("click_type", String.valueOf(4));
                    ed.a.o(this.I, arrayMap);
                    if (g.v(this.I, "notification_install")) {
                        hd.g.j(this.I).b();
                        ic.f.f9938f.u("notification_install", "install_entry");
                        ed.a.I(this.I, "27", "notyfy_button");
                        T0();
                    }
                } else {
                    if (!stringExtra3.equals("install_success_from_notification")) {
                        if (stringExtra3.equals("download_stop")) {
                            Q0();
                        } else {
                            if (stringExtra3.equals("download_retry")) {
                                if (ic.f.f9938f.c("clear_data_query_again", false)) {
                                    E0();
                                } else {
                                    V0("notifyManualDownloadInstall");
                                }
                            } else if (stringExtra3.equals("ab_update_retry")) {
                                E0();
                            } else if (stringExtra3.equals("ab_update_view_details")) {
                                hd.g.j(this.I).b();
                            } else if (stringExtra3.equals("ab_update_low_memory_view_details")) {
                                hd.g.j(this.I).b();
                                qd.f.d().j(20201217, this.I);
                            } else {
                                if (stringExtra3.equals("ab_start_install_immediately")) {
                                    Y0();
                                } else if (stringExtra3.equals("install_from_dialog")) {
                                    T0();
                                } else if (stringExtra3.equals("query_again_immediately")) {
                                    E0();
                                } else if (stringExtra3.equals("none_start_install_immediately")) {
                                    a1();
                                } else if (stringExtra3.equals("GOOGLE_UPGRADE_INVITE_ENTRY")) {
                                    a.v(iE, "Enter ota form google upgradeInvite and otaStates = ", "EntryActivity");
                                    if (k.f11873i.contains(Integer.valueOf(iE))) {
                                        T0();
                                    } else if (k.f11872h.contains(Integer.valueOf(iE))) {
                                        S0("upgradeInviteManualDownloadInstall");
                                    } else {
                                        l.g("EntryActivity", "No new ota version");
                                    }
                                    intExtra = 6;
                                } else if (stringExtra3.equals("manualDownloadStart")) {
                                    intExtra = intent2.getIntExtra("enter_from_any", 2);
                                    String stringExtra5 = intent2.getStringExtra("downloadType");
                                    if (intExtra == 2) {
                                        ic.f.f9938f.u("notification_download", "shelf_download_entry");
                                        if ("notifyManualDownloadInstall".equals(stringExtra5)) {
                                            String str2 = (String) ic.f.f9938f.l("1,3,5,7,7,7", "upgrade_download_notify_time_interval");
                                            int iE3 = ic.f.f9938f.e(0, "show_download_notify_count_dcs");
                                            ArrayMap arrayMap2 = new ArrayMap();
                                            arrayMap2.put("notification_type", String.valueOf(2));
                                            arrayMap2.put("frequency", str2);
                                            arrayMap2.put("notify_cur_index", String.valueOf(iE3));
                                            arrayMap2.put("click_type", String.valueOf(4));
                                            ed.a.n(this.I, arrayMap2);
                                        }
                                    }
                                    if (iE != 1) {
                                        if (iE == 7) {
                                            ed.a.I(this.I, "26", "notyfy_button");
                                            Y0();
                                        } else if ((iE == 3 || iE == 4 || iE == 5) && g.v(this.I, stringExtra5)) {
                                            ed.a.I(this.I, "26", "notyfy_button");
                                            S0(stringExtra5);
                                        }
                                    } else if (g.v(this.I, stringExtra5)) {
                                        if (this.f8219h0) {
                                            ed.a.I(this.I, "48", "tasteUpgradeNow");
                                        } else {
                                            ed.a.I(this.I, "28", "uiview_button");
                                        }
                                        S0(stringExtra5);
                                    }
                                }
                                intExtra = 3;
                            }
                            intExtra = 2;
                        }
                    }
                    onNewIntent(new Intent());
                }
                intExtra = 2;
                onNewIntent(new Intent());
            }
            EntryActivity entryActivity = this.I;
            ArrayMap arrayMap3 = new ArrayMap();
            arrayMap3.put("enter_from", String.valueOf(intExtra));
            arrayMap3.put("ota_status", String.valueOf(ic.f.f9938f.e(-1, "update_state")));
            arrayMap3.put("test_mode", String.valueOf(g.D0()));
            a.d(arrayMap3, new StringBuilder("report enter main page: "), "DcsUtil", "2002").onCommon(entryActivity, "ota_report", "enter_main_page", arrayMap3);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        if (this.f8225o0 == null) {
            A0();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        l.c("EntryActivity", "onStop");
        int iE = ic.f.f9938f.e(-1, "update_state");
        if (!this.f8219h0 || iE > 1) {
            return;
        }
        G0();
        getIntent().removeExtra("isTasteShowVerInfo");
        this.f8219h0 = false;
        finish();
    }

    @Override // com.oplus.otaui.activity.BaseActivity
    public final void q0() {
        super.q0();
        this.N.requestLayout();
    }
}
