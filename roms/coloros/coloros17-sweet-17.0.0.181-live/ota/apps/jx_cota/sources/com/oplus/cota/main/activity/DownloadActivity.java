package com.oplus.cota.main.activity;

import a0.c;
import a8.d;
import a8.g;
import a8.h;
import a8.i;
import a8.j;
import a8.k;
import a8.l;
import a8.o;
import android.app.ActionBar;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.OplusKeyEventManager;
import android.provider.Settings;
import android.util.ArrayMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.m;
import androidx.appcompat.app.w0;
import com.coui.appcompat.button.COUIButton;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.main.receiver.BatteryReceiver;
import com.oplus.cota.main.service.AppointmentDownloadJobService;
import com.oplus.cota.main.service.CotaService;
import com.oplus.cota.util.networkmonitor.bean.NetworkState;
import com.oplus.cota.views.RoundProgressBar;
import f8.b;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import n.f;
import org.apache.commons.lang3.StringUtils;
import pa.e;
import r8.a;
import r8.f0;
import r8.g0;
import r8.h0;
import r8.j0;
import r8.k0;
import r8.q;
import r8.r;
import r8.s;
import r8.t;
import r8.x;

/* JADX INFO: loaded from: classes.dex */
public class DownloadActivity extends AppCompatActivity implements View.OnClickListener {
    public static final /* synthetic */ int d0 = 0;
    public ImageView A;
    public RoundProgressBar B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public COUIButton G;
    public COUIButton H;
    public COUIButton I;
    public TextView J;
    public ActionBar K;
    public ComponentName W;
    public EffectiveAnimationView X;
    public r Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public g f5251a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public m f5252b0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public DownloadActivity f5254z;
    public d L = null;
    public boolean M = false;
    public boolean N = false;
    public boolean O = false;
    public boolean P = false;
    public boolean Q = false;
    public boolean R = false;
    public boolean S = false;
    public boolean T = false;
    public boolean U = false;
    public boolean V = false;
    public final Handler Y = new Handler();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f5253c0 = false;

    public final void A(DownloadActivity downloadActivity) {
        if (this.f5253c0) {
            g0.a("DownloadActivity", "LowerBatteryDialog  already showing");
        } else {
            this.f5253c0 = true;
            q.b().c(downloadActivity, 3, false, null, new i(this, 1));
        }
    }

    public final void B(Intent intent) {
        intent.setClassName(getPackageName(), CotaService.class.getName());
        startService(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btn_exit_download /* 2131296388 */:
                if (!getString(R.string.restart_at_night).equals(((Button) view).getText().toString())) {
                    y(1);
                } else {
                    DownloadActivity downloadActivity = this.f5254z;
                    q.b().c(downloadActivity, 7, false, new j(0), new h(this, downloadActivity, 2));
                }
                break;
            case R.id.btn_multi_function /* 2131296392 */:
                String string = ((Button) view).getText().toString();
                g0.a("DownloadActivity", "----------------btn_multi_function,btn is:" + string);
                if (string.equals(getString(R.string.button_download)) || string.equals(getString(R.string.download_new))) {
                    x(false);
                } else if (string.equals(getString(R.string.button_download_backgroud))) {
                    DownloadActivity downloadActivity2 = this.f5254z;
                    ArrayMap arrayMap = new ArrayMap();
                    a.c(arrayMap);
                    a.b(arrayMap);
                    c.u(arrayMap, new StringBuilder("report sendTimesClickDownloadBg : "), "StatisticsUtil");
                    a.Y0(downloadActivity2, "times_click_download_bg", arrayMap);
                    B(new Intent("com.oplus.cota.COTA_DOWNLOAD_BACKGROUND"));
                    finish();
                } else if (!string.equals(getString(R.string.notice_button_restart_now))) {
                    if (string.equals(getString(R.string.download_exit))) {
                        f0.j(getApplicationContext()).c();
                        finish();
                    } else if (string.equals(getString(R.string.complete)) || string.equals(getString(R.string.install_next_step))) {
                        if (!this.P) {
                            finish();
                        } else {
                            y(1);
                        }
                    }
                } else if (!this.P) {
                    a.t1(this.f5254z, "click_from_normal_download_page");
                    a.W0(this.f5254z);
                } else {
                    a.t1(this.f5254z, "click_from_guide");
                    DownloadActivity downloadActivity3 = this.f5254z;
                    n0.a aVar = new n0.a((Handler) null, 2);
                    aVar.f7208b = downloadActivity3;
                    a.f8518h = aVar;
                    downloadActivity3.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(a.d0()), false, a.f8518h);
                    y(2);
                }
                break;
            case R.id.tv_setup_network /* 2131297078 */:
                DownloadActivity downloadActivity4 = this.f5254z;
                Intent intent = new Intent("android.settings.WIRELESS_SETTINGS");
                intent.setFlags(32768);
                downloadActivity4.startActivity(intent);
                break;
            case R.id.tv_show_more_message /* 2131297079 */:
                q.b().c(this.f5254z, 12, false, new j(1), new j(2));
                break;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        w(true);
    }

    /* JADX WARN: Type inference failed for: r1v83, types: [a8.g] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        int i7 = 1;
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(e.n(this, R.color.export_bg_guide_layout));
        this.f5254z = this;
        Intent intent = getIntent();
        int i10 = 0;
        if (intent != null) {
            this.M = intent.getBooleanExtra("showHintMsg", false);
            this.N = intent.getBooleanExtra("fromDownloadingNotification", false);
            this.O = intent.getBooleanExtra("fromDownloadFinishNotification", false);
            this.P = intent.getBooleanExtra("fromGuideActivity", false);
            this.Q = intent.getBooleanExtra("resultWaitWifiDialog", false);
            this.R = intent.getBooleanExtra("fromBatteryLowNotificationAction", false);
            this.S = intent.getBooleanExtra("fromInsufficientStorageNotificationAction", false);
            this.T = intent.getBooleanExtra("fromSwitchToStorageNotificationAction", false);
            this.U = intent.getBooleanExtra("fromWifiAppointmentNotificationAction", false);
            g0.a("DownloadActivity", "----------------onCreate,mShowHintMsgOnce:" + this.M + ",mIsFromBatteryLowNotificationAction:" + this.R + ",mIsFromInsufficientStorageNotificationAction:" + this.S + ",mIsFromSwitchToCellularNotificationAction:" + this.T);
        }
        b bVar = b.TYPE_CARRIER;
        r rVarC = s.c(0);
        this.Z = rVarC;
        if (a.i(rVarC)) {
            g0.d("DownloadActivity", "cotaInfo is null return");
            finish();
            return;
        }
        this.f208g.a(this, new a8.a(i7, this));
        if (this.P) {
            t.b().f8635a = true;
            a.m0(getWindow());
            getWindow().setStatusBarColor(x1.j.d(this.f5254z, R.attr.couiColorBackground));
            getWindow().getDecorView().setOnApplyWindowInsetsListener(new l(this, i10));
        } else {
            t.b().f8635a = false;
            getWindow().setNavigationBarColor(x1.j.d(this.f5254z, R.attr.couiColorBackground));
            getWindow().setStatusBarColor(x1.j.d(this.f5254z, R.attr.couiColorBackground));
            getWindow().getDecorView().setOnApplyWindowInsetsListener(new l(this, i7));
        }
        ActionBar actionBar = getActionBar();
        this.K = actionBar;
        if (actionBar != null) {
            if (this.P) {
                actionBar.setDisplayHomeAsUpEnabled(true);
                this.K.setHomeButtonEnabled(true);
            } else {
                actionBar.hide();
            }
        }
        String str = s5.b.f8968b;
        s5.a.f8967a.a(this);
        setTheme(R.style.DarkForceStyle);
        setContentView(R.layout.activity_download);
        w0 w0Var = (w0) t();
        if (!w0Var.f447p) {
            w0Var.f447p = true;
            w0Var.e(false);
        }
        this.X = (EffectiveAnimationView) findViewById(R.id.complete_status);
        this.A = (ImageView) findViewById(R.id.img_operator_logo);
        this.B = (RoundProgressBar) findViewById(R.id.download_progress);
        this.C = (TextView) findViewById(R.id.tv_download_status);
        this.D = (TextView) findViewById(R.id.tv_version_info);
        this.E = (TextView) findViewById(R.id.tv_download_size);
        this.F = (TextView) findViewById(R.id.tv_download_hint_message);
        this.G = (COUIButton) findViewById(R.id.tv_show_more_message);
        this.H = (COUIButton) findViewById(R.id.btn_exit_download);
        this.I = (COUIButton) findViewById(R.id.btn_multi_function);
        this.J = (TextView) findViewById(R.id.tv_setup_network);
        this.G.setOnClickListener(this);
        this.H.setOnClickListener(this);
        this.I.setOnClickListener(this);
        this.J.setOnClickListener(this);
        if (this.N) {
            f0.j(this.f5254z).d();
        }
        if (this.O) {
            z7.e.k().f11098k = 7;
        }
        if (this.Z.f8631z) {
            this.f5251a0 = new j0() { // from class: a8.g
                @Override // r8.j0
                public final void a(int i11) {
                    int i12 = DownloadActivity.d0;
                    DownloadActivity downloadActivity = this.f146a;
                    if (i11 == 0) {
                        downloadActivity.x(false);
                    } else if (i11 == 1) {
                        downloadActivity.y(1);
                    }
                }
            };
        }
        this.E.setText(String.format(getString(R.string.download_size), a.B(this)));
        String strN = c.n(this.Z.f8613g, "_");
        String str2 = (String) ((x) a.f8516f.get(bVar)).a("", "pref.mount_company_pkg_name");
        if (str2.contains("@")) {
            String[] strArrSplit = str2.split("@");
            StringBuilder sbA = f.a(strN);
            sbA.append(strArrSplit[1]);
            string = sbA.toString();
        } else {
            StringBuilder sbA2 = f.a(strN);
            sbA2.append(a.x());
            string = sbA2.toString();
        }
        StringBuilder sbA3 = f.a(a.P() + StringUtils.SPACE + string);
        sbA3.append(String.format("%03d", Integer.valueOf(a.Q())));
        String string2 = sbA3.toString();
        if ("Vodafone".equals(a.P())) {
            String strReplace = getString(R.string.actionbar_title_vodafong) + StringUtils.LF + string + String.format("%03d", Integer.valueOf(a.Q()));
            if (a.J0() && !a.p0(this.f5254z)) {
                strReplace = strReplace.replace("Vodafone", "Carrier");
            }
            string2 = strReplace;
            this.D.setGravity(17);
        } else if ("Vodacom".equals(a.P())) {
            string2 = getString(R.string.actionbar_title_vodacom) + StringUtils.LF + string + String.format("%03d", Integer.valueOf(a.Q()));
            this.D.setGravity(17);
        } else {
            this.D.setGravity(3);
        }
        this.D.setText(string2);
        if (this.P || this.Q) {
            this.Y.postDelayed(new a8.m(0, this), 200L);
        }
        if (this.L == null) {
            this.L = new d(this, i7);
        }
        this.W = new ComponentName(this.f5254z.getPackageName(), AppointmentDownloadJobService.class.getName());
        t8.a.m().D(this);
        if (a.A(this.f5254z) < 20 || a.P0(this.f5254z) || !a.C0() || !a.F0(this.f5254z)) {
            return;
        }
        Toast.makeText(this.f5254z, R.string.toast_start_free_download, 1).show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        g0.a("DownloadActivity", "----------------onDestroy");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) t8.a.m().f9425c;
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(this);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        if (i7 == 4) {
            this.f208g.b();
            return true;
        }
        c.w("----------------onKeyUp,keyCode is:", i7, "DownloadActivity");
        return super.onKeyUp(i7, keyEvent);
    }

    public void onNetWorkStateChange(NetworkState networkState) {
        runOnUiThread(new k(0, this, networkState));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.f208g.b();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.V) {
            v(false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        int i7 = 0;
        super.onResume();
        t.b().f8636b = true;
        z7.e eVarK = z7.e.k();
        d dVar = this.L;
        eVarK.getClass();
        z7.e.a(dVar);
        if (z7.e.k().f11098k == 5) {
            f0.j(this.f5254z).d();
        }
        if (this.f5251a0 != null) {
            Object obj = k0.f8569b;
            k0 k0VarL = a.L();
            g gVar = this.f5251a0;
            k0VarL.getClass();
            ka.i.e(gVar, "observer");
            k0VarL.f8570a.add(gVar);
        }
        w(false);
        if (a.A(this.f5254z) < 20 && z7.e.k().f11098k != 5) {
            A(this.f5254z);
        }
        if (this.M) {
            if (a.z() < a.D(this.Z)) {
                q.b().c(this.f5254z, 4, false, new i(this, 2), null);
            } else if (a.H0(this.f5254z) && a.F0(this.f5254z)) {
                if (this.Z.f8630y || this.P || this.U) {
                    DownloadActivity downloadActivity = this.f5254z;
                    q.b().c(downloadActivity, 5, false, new h(this, downloadActivity, i7), new i(this, i7));
                } else {
                    z(this.f5254z);
                }
            }
            this.M = false;
        }
        if (this.R) {
            f0.j(this.f5254z).g();
            if (a.A(this.f5254z) >= 20) {
                x(false);
                return;
            }
            return;
        }
        if (!this.S) {
            if (this.T) {
                f0.j(this.f5254z).g();
                x(true);
                return;
            }
            return;
        }
        f0.j(this.f5254z).g();
        DownloadActivity downloadActivity2 = this.f5254z;
        Intent intentW = a.w(downloadActivity2, new Intent("oplus.intent.action.CLEAR_MAIN_ACTIVITY"));
        if (intentW != null) {
            downloadActivity2.startActivity(intentW);
        }
    }

    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.Object, w9.c] */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        t.b().f8636b = false;
        if (this.f5251a0 != null) {
            Object obj = k0.f8569b;
            a.L().b(this.f5251a0);
        }
        z7.e eVarK = z7.e.k();
        d dVar = this.L;
        eVarK.getClass();
        z7.e.f(dVar);
        g0.a("DownloadActivity", "----------------onStop");
        Context applicationContext = getApplicationContext();
        ArrayMap arrayMap = new ArrayMap();
        a.c(arrayMap);
        a.b(arrayMap);
        c.u(arrayMap, new StringBuilder("report sendLeaveDownloadPage : "), "StatisticsUtil");
        a.Y0(applicationContext, "cota_status_leave_activity", arrayMap);
        int i7 = z7.e.k().f11098k;
        if (this.f5253c0 && !a.s(this.f5254z, 20200511, this.W)) {
            f0.j(this.f5254z).c();
            f0.j(getApplicationContext()).k(5);
            r rVar = this.Z;
            if (rVar.f8630y && rVar.f8631z) {
                ((BatteryReceiver) BatteryReceiver.f5265b.getValue()).a(this.f5254z);
            }
        } else if (i7 == 5 || i7 == 3 || i7 == 2) {
            if (a.O0(this.f5254z)) {
                Toast.makeText(this.f5254z, R.string.toast_check_progress, 0).show();
            }
            B(new Intent("com.oplus.cota.COTA_DOWNLOAD_BACKGROUND"));
        } else if ((i7 == 7 || i7 == 9 || i7 == 10) && !t.b().f8637c) {
            f0.j(this.f5254z).c();
            if (this.Z.I.f8656k) {
                f0.j(this.f5254z).n();
            }
        } else if (!q.b().f8599a && ((!a.v0(this.f5254z) || i7 == 8) && !a.t0(this.f5254z))) {
            f0.j(this.f5254z).c();
            if (i7 == 8 && !a.s(this.f5254z, 20200511, this.W)) {
                f0.j(this.f5254z).k(4);
            } else if (!a.s(this.f5254z, 20200511, this.W)) {
                f0.j(this.f5254z).s();
            } else if (a.s(this.f5254z, 20200511, this.W)) {
                f0.j(this.f5254z).u();
            }
        } else if ((i7 == 1 || (i7 == 8 && ((Long) ((x) a.f8516f.get(b.TYPE_CARRIER)).a(0L, "pref.downloaded_size")).longValue() == 0)) && !a.s(this.f5254z, 20200511, this.W)) {
            f0.j(this.f5254z).c();
            f0.j(this.f5254z).t();
        } else if (i7 == 1 && a.s(this.f5254z, 20200511, this.W)) {
            f0.j(this.f5254z).c();
            f0.j(this.f5254z).u();
        }
        if (this.V) {
            v(false);
        }
    }

    public final void v(boolean z10) {
        if (!z10) {
            OplusKeyEventManager.getInstance().unregisterKeyEventInterceptor(this.f5254z, "carrierSettingsUpdate", (OplusKeyEventManager.OnKeyEventObserver) null);
            a.p(this, 0);
            this.V = false;
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(187, 0);
        arrayMap.put(3, 0);
        arrayMap.put(4, 0);
        OplusKeyEventManager.getInstance().registerKeyEventInterceptor(this.f5254z, "carrierSettingsUpdate", (OplusKeyEventManager.OnKeyEventObserver) null, arrayMap);
        a.p(this, 23068672);
        this.V = true;
    }

    public final void w(boolean z10) {
        String string;
        int i7;
        q qVarB;
        m mVar;
        String strN = c.n(this.Z.f8613g, "_");
        String str = this.Z.f8623r;
        if (str.contains("@")) {
            String[] strArrSplit = str.split("@");
            StringBuilder sbA = f.a(strN);
            sbA.append(strArrSplit[1]);
            string = sbA.toString();
        } else {
            StringBuilder sbA2 = f.a(strN);
            sbA2.append(a.x());
            string = sbA2.toString();
        }
        StringBuilder sbA3 = f.a(a.P() + StringUtils.SPACE + string);
        sbA3.append(String.format("%03d", Integer.valueOf(a.Q())));
        String string2 = sbA3.toString();
        if ("Vodafone".equals(a.P())) {
            String strReplace = getString(R.string.actionbar_title_vodafong) + StringUtils.LF + string + String.format("%03d", Integer.valueOf(a.Q()));
            if (a.J0() && !a.p0(this.f5254z)) {
                strReplace = strReplace.replace("Vodafone", "Carrier");
            }
            string2 = strReplace;
            this.D.setGravity(17);
        } else if ("Vodacom".equals(a.P())) {
            string2 = getString(R.string.actionbar_title_vodacom) + StringUtils.LF + string + String.format("%03d", Integer.valueOf(a.Q()));
            this.D.setGravity(17);
        } else {
            this.D.setGravity(3);
        }
        this.D.setText(string2);
        this.E.setText(String.format(getString(R.string.download_size), a.B(this.f5254z)));
        this.G.setText(R.string.show_more_new_property);
        this.F.setText(R.string.download_string_downloading);
        this.J.setText(R.string.button_set_network);
        if (this.Z.f8630y) {
            this.H.setText(R.string.button_update_delay);
        } else {
            this.H.setText(R.string.download_exit);
        }
        int i10 = z7.e.k().f11098k;
        g0.a("DownloadActivity", "----------------reFreshUI,getDownloadStatus is:".concat(z2.i.d(i10)));
        int iE = h0.e("my_carrier");
        g0.b("DownloadActivity", "mountStatus:" + iE);
        if (("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) && !this.O && this.Z.I.f8656k) {
            if ((i10 == 7 || i10 == 9) && iE == 0) {
                i10 = 5;
            } else if (i10 == 10 && iE == 1) {
                i10 = 7;
            }
        }
        g0.b("DownloadActivity", "status: " + z2.i.d(i10) + ";DownloadHelper.getInstance().getDownloadStatus():" + z2.i.d(z7.e.k().f11098k));
        int iC = f.c(i10);
        if (iC == 0) {
            this.I.setText(R.string.button_download);
            this.B.setStatus(w8.a.f10202a);
            this.B.setVisibility(4);
            this.X.setVisibility(4);
            this.C.setVisibility(8);
            this.A.setVisibility(0);
            this.J.setVisibility(8);
            if ("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) {
                this.G.setVisibility(8);
            } else {
                this.G.setVisibility(0);
            }
            String string3 = getString(R.string.discovery_new_version_content_in_mobile_network);
            if (a.A0()) {
                string3 = getString(R.string.discovery_new_version_content_in_mobile_network_enterprise);
            }
            this.F.setText(String.format(string3, a.P()));
        } else if (iC != 2 && iC != 4) {
            switch (iC) {
                case 6:
                    f0.j(this.f5254z).d();
                    if (!this.V) {
                        v(true);
                    }
                    this.B.setIsFinished(true);
                    this.B.setProgress(100);
                    this.B.setVisibility(4);
                    this.X.setAnimation(R.raw.complete_page_success_anim);
                    this.X.e();
                    this.X.setVisibility(0);
                    this.A.setVisibility(4);
                    this.C.setText(R.string.download_success);
                    this.C.setTextSize(0, getResources().getDimension(R.dimen.download_status_finish_font_size));
                    this.I.setText(R.string.notice_button_restart_now);
                    this.D.setVisibility(8);
                    this.E.setVisibility(8);
                    this.G.setVisibility(8);
                    this.J.setVisibility(8);
                    if (this.P && this.Z.f8630y) {
                        String strI = new com.coui.appcompat.progressbar.q(4, this).i(a.P(), R.string.download_string_notice_reboot_no_night_reboot);
                        if (a.A0()) {
                            strI = getString(R.string.download_string_notice_reboot_no_night_reboot_enterprise);
                        }
                        this.F.setText(strI);
                    } else {
                        this.H.setText(getResources().getString(R.string.restart_at_night));
                        this.H.setVisibility(0);
                        this.F.setText(new com.coui.appcompat.progressbar.q(4, this).i(a.P(), R.string.download_string_notice_reboot_exist_night_reboot));
                    }
                    if (a.y0(this.Z)) {
                        File file = new File("/data/cota/diffzip.img");
                        if (file.exists()) {
                            g0.a("DownloadActivity", "delete difffile File");
                            a.o(file);
                        }
                    }
                    break;
                case 7:
                    this.B.setStatus(w8.a.f10204c);
                    this.B.setVisibility(4);
                    this.C.setVisibility(0);
                    this.C.setText(R.string.download_fail);
                    this.X.setAnimation(R.raw.complete_page_fail_anim);
                    this.X.e();
                    this.X.setVisibility(0);
                    this.A.setVisibility(4);
                    this.J.setVisibility(0);
                    this.D.setVisibility(8);
                    this.E.setVisibility(8);
                    this.G.setVisibility(8);
                    this.F.setText(R.string.company_apps_download_string_downloading_error);
                    if (!a.y0(this.Z)) {
                        this.I.setText(R.string.download_new);
                    } else {
                        if (z7.e.k().f11099l == 12) {
                            this.I.setText(R.string.download_exit);
                        } else {
                            this.I.setText(R.string.download_new);
                        }
                        File file2 = new File("/data/cota/newcustom.img");
                        if (file2.exists()) {
                            g0.a("DownloadActivity", "delete newcustom File");
                            a.o(file2);
                        }
                        File file3 = new File("/data/cota/diffzip.img");
                        if (file3.exists()) {
                            g0.a("DownloadActivity", "delete difffile File");
                            a.o(file3);
                        }
                    }
                    break;
                case 8:
                    f0.j(this.f5254z).d();
                    if (!this.V) {
                        v(true);
                    }
                    this.B.setIsFinished(false);
                    this.B.setProgress(100);
                    this.B.setVisibility(0);
                    this.X.setVisibility(4);
                    this.A.setVisibility(4);
                    this.C.setVisibility(0);
                    this.C.setText(R.string.install_installing);
                    this.F.setText(R.string.install_string_installing);
                    this.J.setVisibility(8);
                    if (a.A0()) {
                        this.F.setText(R.string.install_string_installing_enterprise);
                    }
                    if ("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) {
                        this.G.setVisibility(8);
                    } else {
                        this.G.setVisibility(0);
                    }
                    break;
                case 9:
                    f0.j(this.f5254z).d();
                    if (!this.V) {
                        v(true);
                    }
                    this.B.setIsFinished(true);
                    this.B.setProgress(100);
                    this.B.setVisibility(4);
                    this.X.setAnimation(R.raw.complete_page_success_anim);
                    this.X.e();
                    this.X.setVisibility(0);
                    this.A.setVisibility(4);
                    float dimension = getResources().getDimension(R.dimen.download_status_finish_font_size);
                    this.C.setText(R.string.install_success);
                    this.C.setTextSize(0, dimension);
                    this.I.setText(R.string.notice_button_restart_now);
                    this.D.setVisibility(8);
                    this.E.setVisibility(8);
                    this.G.setVisibility(8);
                    this.J.setVisibility(8);
                    r rVar = this.Z;
                    if (!rVar.I.f8656k) {
                        String strReplace2 = String.format(getString(R.string.install_finish), a.P());
                        if (a.J0() && !a.p0(this.f5254z)) {
                            strReplace2 = strReplace2.replace("Vodafone", "Carrier");
                        }
                        this.F.setText(strReplace2);
                        if (!this.P) {
                            this.I.setText(R.string.complete);
                        } else {
                            this.I.setText(R.string.install_next_step);
                        }
                    } else if (this.P && rVar.f8630y) {
                        String strI2 = new com.coui.appcompat.progressbar.q(4, this).i(a.P(), R.string.download_string_notice_reboot_no_night_reboot);
                        if (a.A0()) {
                            strI2 = getString(R.string.download_string_notice_reboot_no_night_reboot_enterprise);
                        }
                        this.F.setText(strI2);
                    } else {
                        this.H.setText(getResources().getString(R.string.restart_at_night));
                        this.H.setVisibility(0);
                        this.F.setText(new com.coui.appcompat.progressbar.q(4, this).i(a.P(), R.string.download_string_notice_reboot_exist_night_reboot));
                    }
                    break;
            }
        } else {
            ActionBar actionBar = this.K;
            if (actionBar != null && this.P) {
                actionBar.hide();
            }
            if (!z10 && (mVar = (qVarB = q.b()).f8601c) != null && mVar.isShowing()) {
                qVarB.f8601c.dismiss();
            }
            f0.j(this.f5254z).g();
            this.A.setVisibility(4);
            this.X.setVisibility(4);
            this.B.setIsFinished(false);
            this.B.setStatus(w8.a.f10203b);
            this.B.setVisibility(0);
            this.B.setProgress(z7.e.k().f11092c);
            this.C.setVisibility(0);
            this.C.setText(R.string.download_downloading);
            this.J.setVisibility(8);
            String string4 = this.f5254z.getString(R.string.download_string_downloading);
            if ("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) {
                string4 = this.f5254z.getString(R.string.download_string_downloading_vodafong);
            }
            if (a.A0()) {
                string4 = this.f5254z.getString(R.string.download_string_downloading_enterprise);
            }
            this.F.setText(string4);
            this.I.setText(R.string.button_download_backgroud);
            if ("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) {
                this.G.setVisibility(8);
            } else {
                this.G.setVisibility(0);
            }
            this.D.setVisibility(0);
            this.E.setVisibility(0);
        }
        b bVar = b.TYPE_CARRIER;
        if (i10 == 7 || i10 == 9 || i10 == 10) {
            ((x) a.f8516f.get(bVar)).e(this.P ? "install_from_guide" : "install_from_normal", "pref.install_from");
        }
        if (i10 == 8 && this.P) {
            this.H.setVisibility(0);
        } else if (!getString(R.string.restart_at_night).equals(this.H.getText().toString())) {
            this.H.setVisibility(8);
        }
        if (i10 != 2 && i10 != 3 && i10 != 5) {
            i7 = 9;
            if (i10 != 9) {
                this.I.setVisibility(0);
            }
            if (this.H.getVisibility() == 0 || this.I.getVisibility() != 0) {
            }
            if (a.G0(this.f5254z, this.H, this.I)) {
                androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) this.I.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) cVar).width = getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width);
                cVar.bottomToTop = R.id.btn_exit_download;
                cVar.startToStart = 0;
                ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = getResources().getDimensionPixelSize(R.dimen.export_bottom_button_margin_bottom);
                this.I.setLayoutParams(cVar);
                androidx.constraintlayout.widget.c cVar2 = (androidx.constraintlayout.widget.c) this.H.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) cVar2).width = getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width);
                cVar2.endToEnd = 0;
                cVar2.setMarginEnd(0);
                this.H.setLayoutParams(cVar2);
                this.I.invalidate();
                this.H.invalidate();
                return;
            }
            androidx.constraintlayout.widget.c cVar3 = (androidx.constraintlayout.widget.c) this.I.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) cVar3).width = -2;
            cVar3.endToEnd = 0;
            cVar3.bottomToTop = -1;
            cVar3.startToStart = -1;
            this.I.setLayoutParams(cVar3);
            this.I.invalidate();
            androidx.constraintlayout.widget.c cVar4 = (androidx.constraintlayout.widget.c) this.H.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) cVar4).width = -2;
            cVar4.startToStart = 0;
            cVar4.endToEnd = -1;
            this.H.setLayoutParams(cVar4);
            this.H.invalidate();
            return;
        }
        i7 = 9;
        if (this.P || i10 == i7) {
            this.I.setVisibility(8);
        }
        ((x) a.f8516f.get(bVar)).e(this.P ? "download_from_guide" : "download_from_normal", "pref.download_from");
        if (this.H.getVisibility() == 0) {
        }
    }

    public final void x(boolean z10) {
        if (this.V) {
            v(false);
        }
        if ((z10 || a.C0() || !a.F0(this.f5254z)) && a.A(this.f5254z) >= 20 && a.z() > a.D(this.Z)) {
            f0.j(this.f5254z).i();
            f0.j(this.f5254z).d.cancel(20200512);
            Intent intent = new Intent("com.oplus.cota.COTA_START_DOWNLOAD");
            intent.putExtra("downloadWithCellular", z10);
            B(intent);
            return;
        }
        if (a.A(this.f5254z) < 20) {
            A(this.f5254z);
            return;
        }
        if (a.z() < a.D(this.Z)) {
            q.b().c(this.f5254z, 4, false, new i(this, 2), null);
            return;
        }
        if (!z10 && a.H0(this.f5254z) && a.F0(this.f5254z)) {
            if (!this.Z.f8630y && !this.P && !this.U) {
                z(this.f5254z);
                return;
            }
            DownloadActivity downloadActivity = this.f5254z;
            int i7 = 0;
            q.b().c(downloadActivity, 5, false, new h(this, downloadActivity, i7), new i(this, i7));
        }
    }

    public final void y(int i7) {
        if (i7 == 1) {
            a.z1(false);
        }
        setResult(i7);
        finish();
    }

    public final void z(DownloadActivity downloadActivity) {
        String str = String.format(new com.coui.appcompat.progressbar.q(4, downloadActivity).i(a.P(), R.string.download_in_nowifi_alert), a.B(downloadActivity));
        String string = downloadActivity.getString(R.string.download_in_nowifi_title);
        p4.e eVar = new p4.e(downloadActivity, 2131886420);
        eVar.p(string);
        eVar.g(str);
        eVar.n(downloadActivity.getString(R.string.wifi_appointment_download), new h(this, downloadActivity, 3), false);
        eVar.j(downloadActivity.getString(R.string.cancel_download), new i(this, 5), false);
        eVar.l(downloadActivity.getString(R.string.button_resume_download), new i(downloadActivity, 4));
        m mVarShow = eVar.show();
        this.f5252b0 = mVarShow;
        mVarShow.setOnDismissListener(new o());
        t.b().f8643k = false;
        q.b().getClass();
        eVar.e(true);
        eVar.s();
    }
}
