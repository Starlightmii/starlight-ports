package com.oplus.otaui.enterprise.ui;

import a2.a0;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.appcompat.app.f;
import androidx.emoji2.text.h;
import androidx.fragment.app.k0;
import androidx.fragment.app.u;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.R;
import db.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import md.a;
import md.b;
import md.c;
import md.e;
import n8.g;
import n8.i;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class EnterpriseDownloadActivity extends EnterpriseBaseActivity {
    public static final ArrayList T;
    public static final int[] U;
    public EnterpriseDownloadActivity G;
    public COUIToolbar H;
    public AppBarLayout I;
    public a J;
    public b K;
    public c L;
    public e M;
    public boolean N = false;
    public ScrollView O = null;
    public int P;
    public final f Q;
    public final ld.c R;
    public final LinkedList S;

    static {
        ArrayList arrayList = new ArrayList();
        T = arrayList;
        arrayList.add(-1);
        arrayList.add(0);
        arrayList.add(14);
        arrayList.add(15);
        arrayList.add(16);
        U = new int[]{R.string.airplane_mode_on_str, R.string.mobile_and_wlan_network_not_connect_str, R.string.wlan_need_login_str, R.string.no_network_connect_str};
    }

    public EnterpriseDownloadActivity() {
        f fVar = new f(5);
        fVar.f424b = null;
        fVar.f424b = new WeakReference(this);
        this.Q = fVar;
        this.R = new ld.c(this);
        this.S = new LinkedList();
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        l.i("EnterpriseDownloadActivity", "onCreate");
        super.onCreate(bundle);
        setContentView(R.layout.enterprise_download_activity);
        this.G = this;
        Intent intent = getIntent();
        if (intent != null) {
            try {
                this.N = intent.getBooleanExtra("OccupyScreen", false);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        e9.a.c0(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.toolbar);
        this.H = cOUIToolbar;
        cOUIToolbar.setNavigationIcon(R.drawable.coui_back_arrow);
        this.H.setBackgroundColor(a8.e.v(R.color.new_background_color, this.G));
        this.H.setNavigationOnClickListener(new a0(this, 15));
        this.H.setTitle("");
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.colorAppBarLayout);
        this.I = appBarLayout;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.I.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        ScrollView scrollView = (ScrollView) findViewById(R.id.scrollView);
        this.O = scrollView;
        scrollView.setNestedScrollingEnabled(true);
        this.I.post(new d(this, 20));
        this.J = new a();
        this.K = new b();
        this.M = new e();
        this.L = new c();
        this.S.add(this.J);
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        l.d("EnterpriseDownloadActivity", "onDestroy");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        l.c("EnterpriseDownloadActivity", "onNewIntent");
        setIntent(intent);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        l.i("EnterpriseDownloadActivity", "onPause");
        super.onPause();
        try {
            if (((OTAApplication) getApplication()).a() != null) {
                ((OTAApplication) getApplication()).a().unRegisterUpdateObserver();
            } else {
                l.g("EnterpriseDownloadActivity", "Enterprise Service in null");
            }
        } catch (RemoteException e3) {
            e3.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        l.i("EnterpriseDownloadActivity", "onResume");
        super.onResume();
        boolean booleanExtra = false;
        a.a.I(this.G, false, "page_enterprise_download");
        try {
            if (((OTAApplication) getApplication()).a() != null) {
                l.i("EnterpriseDownloadActivity", "onResume registerUpdateObserver");
                ((OTAApplication) getApplication()).a().registerUpdateObserver(this.R);
            } else {
                l.c("EnterpriseDownloadActivity", "Enterprise Service in null");
            }
        } catch (RemoteException e3) {
            l.c("EnterpriseDownloadActivity", "onResume RemoteException");
            e3.printStackTrace();
        }
        s0();
        if (T.contains(Integer.valueOf(oc.a.e(this)))) {
            r0(this.L);
            this.Q.sendEmptyMessageDelayed(100001, 15000L);
        } else {
            r0(this.J);
        }
        Intent intent = getIntent();
        try {
            booleanExtra = intent.getBooleanExtra("query_again_immediately", false);
        } catch (Exception unused) {
            l.c("EnterpriseDownloadActivity", "get query_again_immediately flag error!");
        }
        if (booleanExtra) {
            onNewIntent(new Intent());
            s0();
        }
        try {
            String stringExtra = intent.getStringExtra("button_click");
            if (stringExtra == null || !stringExtra.equalsIgnoreCase("ab_update_low_memory_notice")) {
                return;
            }
            l.c("EnterpriseDownloadActivity", "intent from notification: AB_UPDATE_LOW_MEMORY_NOTICE");
            sc.b.e(this.G).a();
            nd.b.k().p(1, this.G);
        } catch (Exception unused2) {
            l.c("EnterpriseDownloadActivity", "get clickType flag error!");
        }
    }

    public final void r0(u uVar) {
        a aVar;
        View view;
        try {
            if (!uVar.s()) {
                l.c("EnterpriseDownloadActivity", "try to changeFragment ...." + uVar.toString());
                k0 k0VarH0 = h0();
                k0VarH0.getClass();
                androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(k0VarH0);
                aVar2.g(R.id.fragment_place, uVar);
                aVar2.h(uVar);
                aVar2.d(true);
            } else if (this.J.s() && (view = (aVar = this.J).Y) != null) {
                view.post(new d(aVar, 22));
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public final void s0() {
        new jd.b(this, this.Q, 3).execute(new Integer[0]);
    }

    public final void t0(int i9) {
        l.i("EnterpriseDownloadActivity", "notifyState " + i9);
        if (this.S.isEmpty()) {
            l.c("EnterpriseDownloadActivity", "mStateChangeListeners.isEmpty()");
        } else {
            this.Q.post(new h(this, i9, 9));
        }
    }

    public final void u0() {
        l.g("EnterpriseDownloadActivity", "prepareDownload");
        int iB = i.b(this.G);
        if (iB == 0) {
            int iE = oc.a.e(this.G);
            if (1 == iE || 5 == iE || 4 == iE) {
                l.c("EnterpriseDownloadActivity", "network is not OK!");
                Toast.makeText(this, R.string.open_platform_no_network, 0).show();
                return;
            }
            return;
        }
        if (iB != 1) {
            if (iB == 2) {
                v0(1);
                return;
            }
            return;
        }
        w1.e eVarE = qd.f.e(this.G);
        eVarE.B(R.string.ota_movistar_data_switch_name);
        eVarE.A(R.string.open_platform_agree, new ld.a(2, this));
        eVarE.v(R.string.btn_txt_cancel, new ld.a(1, this));
        Button buttonG = eVarE.E().g(-1);
        if (buttonG != null) {
            buttonG.setTextColor(this.G.getResources().getColor(R.color.coui_preference_red));
        }
    }

    public final void v0(int i9) {
        if (((OTAApplication) getApplication()).a() == null) {
            l.g("EnterpriseDownloadActivity", "Enterprise Service in null");
            return;
        }
        try {
            l.g("EnterpriseDownloadActivity", "real start download");
            ((OTAApplication) getApplication()).a().registerUpdateObserver(this.R);
            ((OTAApplication) getApplication()).a().startDownload(i9);
            t0(2);
        } catch (RemoteException e3) {
            e3.printStackTrace();
            l.d("EnterpriseDownloadActivity", " " + e3);
        }
    }

    public final void w0() {
        if (((OTAApplication) getApplication()).a() == null) {
            l.c("EnterpriseDownloadActivity", "Enterprise Service in null");
            return;
        }
        try {
            ((OTAApplication) getApplication()).a().registerUpdateObserver(this.R);
            if (ec.g.m()) {
                t0(8);
                ((OTAApplication) getApplication()).a().startABUpdate();
            } else {
                qd.f.d().p(this.G);
                t0(oc.a.e(this.G));
                ((OTAApplication) getApplication()).a().startInstall(false);
            }
        } catch (RemoteException e3) {
            l.d("EnterpriseDownloadActivity", " " + e3);
        }
    }
}
