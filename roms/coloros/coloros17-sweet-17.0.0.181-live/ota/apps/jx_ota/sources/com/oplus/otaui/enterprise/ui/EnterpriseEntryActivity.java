package com.oplus.otaui.enterprise.ui;

import a.a;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.f;
import androidx.appcompat.app.j;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.R;
import hd.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import ld.d;
import n8.g;
import n8.i;
import n8.l;
import w1.e;

/* JADX INFO: loaded from: classes2.dex */
public class EnterpriseEntryActivity extends EnterpriseBaseActivity {
    public static String Q;
    public static TextView R;
    public VerificationCodeInput G;
    public EnterpriseEntryActivity H;
    public final f I;
    public j J;
    public AppBarLayout K;
    public Button L;
    public boolean M;
    public final ld.f N;
    public e O;
    public Toolbar P;

    public EnterpriseEntryActivity() {
        f fVar = new f(6);
        fVar.f424b = null;
        fVar.f424b = new WeakReference(this);
        this.I = fVar;
        this.M = false;
        this.N = new ld.f(this);
        this.O = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        String str;
        if (keyEvent.getKeyCode() == 66 && keyEvent.getAction() == 0 && (str = Q) != null && str.length() == 6) {
            if (i.b(this.H) == 0) {
                Toast.makeText(this.H, R.string.open_platform_no_network, 0).show();
                return super.dispatchKeyEvent(keyEvent);
            }
            try {
                l.g("EnterpriseEntryActivity", "startQueryUpdate from activity");
                a.L(this.H);
                if (((OTAApplication) getApplication()).a() != null) {
                    ((OTAApplication) getApplication()).a().registerUpdateObserver(this.N);
                    ((OTAApplication) getApplication()).a().startQueryUpdate(Q);
                } else {
                    l.g("EnterpriseEntryActivity", "Enterprise Service in null");
                }
                this.J.show();
                this.O.G();
                this.I.sendEmptyMessageDelayed(-100, 15000L);
                return true;
            } catch (RemoteException e3) {
                e3.printStackTrace();
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        l.i("EnterpriseEntryActivity", "onCreate");
        super.onCreate(bundle);
        this.H = this;
        Intent intent = getIntent();
        if (intent != null) {
            try {
                this.M = intent.getBooleanExtra("OccupyScreen", false);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        l.i("EnterpriseEntryActivity", "OccupyScreen = " + this.M);
        l.i("EnterpriseEntryActivity", "isBusinessVersion = " + b.f9632j);
        if (this.M) {
            EnterpriseEntryActivity enterpriseEntryActivity = this.H;
            if (new ic.f(enterpriseEntryActivity).c("already_occupy_screen", false)) {
                l.c("EnterpriseOplusUpdateUtil", "Already OccupyScreen return!");
            } else {
                new ic.f(enterpriseEntryActivity).p("already_occupy_screen", true);
                ArrayMap arrayMap = new ArrayMap();
                a.d(false, arrayMap);
                dc.a.d(arrayMap, new StringBuilder("report enterprise ota rollback to open platform: "), "EnterpriseOplusUpdateUtil", "2002").onCommon(enterpriseEntryActivity, "ota_enterprise_report", "times_rollback_to_open_platform", arrayMap);
            }
        }
        if (this.M) {
            Intent intent2 = new Intent(this, (Class<?>) EnterpriseDownloadActivity.class);
            intent2.putExtra("OccupyScreen", this.M);
            startActivity(intent2);
            finish();
            return;
        }
        setContentView(R.layout.enterprise_entry_activity);
        e9.a.c0(this);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.P = toolbar;
        m0(toolbar);
        this.P.setTitle("");
        this.P.setBackgroundColor(a8.e.v(R.color.new_background_color, this.H));
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.colorAppBarLayout);
        this.K = appBarLayout;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.K.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        R = (TextView) findViewById(R.id.error_notice);
        VerificationCodeInput verificationCodeInput = (VerificationCodeInput) findViewById(R.id.verification_code_input);
        this.G = verificationCodeInput;
        verificationCodeInput.setHandler(this.I);
        Button button = (Button) findViewById(R.id.next);
        this.L = button;
        button.setEnabled(false);
        e eVar = new e(this, 2131820890);
        this.O = eVar;
        eVar.C(getString(R.string.open_platform_check_order_msg));
        androidx.appcompat.app.e eVar2 = (androidx.appcompat.app.e) eVar.f477b;
        eVar2.f410n = false;
        eVar2.f412p = new d(0);
        j jVarA = this.O.a();
        this.J = jVarA;
        jVarA.setCanceledOnTouchOutside(false);
        this.G.setOnVerifyCodeChangeListener(new j8.b(this, 11));
        findViewById(R.id.cancel).setOnClickListener(new ld.e(this, 0));
        this.L.setOnClickListener(new ld.e(this, 1));
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        l.d("EnterpriseEntryActivity", "onDestroy");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        l.i("EnterpriseEntryActivity", "onPause");
        super.onPause();
        try {
            if (((OTAApplication) getApplication()).a() != null) {
                ((OTAApplication) getApplication()).a().unRegisterUpdateObserver();
            } else {
                l.g("EnterpriseEntryActivity", "Enterprise Service in null");
            }
        } catch (RemoteException e3) {
            e3.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        l.i("EnterpriseEntryActivity", "onResume");
        super.onResume();
        a.I(this.H, true, "page_enterprise_entry");
        this.G.b();
        try {
            if (((OTAApplication) getApplication()).a() != null) {
                ((OTAApplication) getApplication()).a().registerUpdateObserver(this.N);
            } else {
                l.g("EnterpriseEntryActivity", "Enterprise Service in null");
            }
        } catch (RemoteException e3) {
            e3.printStackTrace();
        }
    }

    public final void r0() {
        j jVar = this.J;
        if (jVar != null) {
            jVar.dismiss();
            this.J = null;
        }
        if (this.O != null) {
            this.O = null;
        }
    }

    public final void s0() {
        R.setText("");
        VerificationCodeInput verificationCodeInput = this.G;
        int i9 = 0;
        while (true) {
            ArrayList arrayList = verificationCodeInput.f8288e;
            if (i9 >= arrayList.size()) {
                ((TextView) arrayList.get(arrayList.size() - 1)).setBackground(verificationCodeInput.f8286a);
                verificationCodeInput.f8292i = false;
                this.G.b();
                return;
            }
            ((TextView) arrayList.get(i9)).setBackground(verificationCodeInput.f8287b);
            i9++;
        }
    }
}
