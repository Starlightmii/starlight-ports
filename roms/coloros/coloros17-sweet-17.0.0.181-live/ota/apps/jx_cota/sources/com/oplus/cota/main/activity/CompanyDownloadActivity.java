package com.oplus.cota.main.activity;

import a0.c;
import a8.d;
import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.m;
import androidx.appcompat.app.w0;
import com.coui.appcompat.progressbar.q;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.cota.R;
import com.oplus.cota.main.service.CotaService;
import com.oplus.cota.views.RoundProgressBar;
import f8.b;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import n.f;
import p4.e;
import r8.a;
import r8.f0;
import r8.g0;
import r8.h0;
import r8.k;
import r8.r;
import r8.s;
import r8.t;
import r8.x;
import z2.i;

/* JADX INFO: loaded from: classes.dex */
public class CompanyDownloadActivity extends AppCompatActivity implements View.OnClickListener {
    public static final /* synthetic */ int U = 0;
    public ImageView A;
    public RoundProgressBar B;
    public TextView C;
    public TextView D;
    public Button E;
    public Button F;
    public d G = null;
    public boolean H = false;
    public boolean I = false;
    public boolean J = false;
    public boolean K = false;
    public boolean L = false;
    public boolean M = false;
    public boolean N = false;
    public boolean O = false;
    public boolean P = false;
    public boolean Q = false;
    public boolean R = true;
    public EffectiveAnimationView S;
    public r T;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CompanyDownloadActivity f5250z;

    public static void A(Context context) {
        Intent intent = new Intent(context, (Class<?>) CompanyDownloadActivity.class);
        intent.putExtra("fromGuideActivity", true);
        intent.setFlags(67108864);
        if (context instanceof Activity) {
            ((Activity) context).startActivityForResult(intent, 1);
        }
    }

    public static void z(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) CompanyDownloadActivity.class);
        intent.putExtra(str, true);
        intent.setFlags(67108864);
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        b bVar = b.TYPE_COMPANY;
        b bVar2 = b.TYPE_CARRIER;
        if (id == R.id.btn_exit_download) {
            String string = ((Button) view).getText().toString();
            if (this.P && string.equals(getString(R.string.notice_button_reboot))) {
                t.b().f8645m = bVar;
                a.W0(this.f5250z);
                return;
            }
            if (string.equals(getString(R.string.company_apps_i_know))) {
                f0 f0VarJ = f0.j(this.f5250z);
                Context context = f0VarJ.f8547a;
                String string2 = context.getString(R.string.company_apps_clear_done);
                String string3 = context.getString(R.string.company_apps_clear_done_content);
                f0VarJ.a("notify_company_update");
                Notification.Builder style = new Notification.Builder(context, "notify_company_update").setAutoCancel(true).setContentTitle(string2).setContentText(string3).setSmallIcon(R.drawable.notice_logo).setGroup("company_group").setStyle(new Notification.BigTextStyle().bigText(string3));
                f0VarJ.w(style);
                f0VarJ.d.notify(20230922, style.build());
            } else if (string.equals(getString(R.string.button_skip)) && !a.O0(this.f5250z)) {
                if (a.i(s.a())) {
                    h9.a.b(getContentResolver(), "cota_has_update", 0);
                } else {
                    t.b().f8645m = bVar2;
                }
                f0.j(getApplicationContext()).k(4);
            } else if (a.O0(this.f5250z) && t.b().c(bVar2)) {
                r rVarA = s.a();
                r rVarE = s.e(0);
                if (a.i(rVarA) || a.i(rVarE)) {
                    if (a.h0() && a.O0(this.f5250z)) {
                        g0.a("CompanyDownloadActivity", "cota has been install success. try to install pac.");
                        f0.j(this.f5250z).m();
                    }
                    y();
                    return;
                }
                if (!a.j0(this.f5250z) && !rVarA.f8612f.equals(rVarE.f8612f)) {
                    t.b().f8645m = bVar2;
                    Intent intent = new Intent("com.oplus.cota.COTA_SHOW_UPDATE_DIALOG");
                    intent.setClassName(this.f5250z.getPackageName(), CotaService.class.getName());
                    this.f5250z.startService(intent);
                } else if (a.h0() && a.O0(this.f5250z)) {
                    g0.a("CompanyDownloadActivity", "cota has been install success. try to install pac.");
                    f0.j(this.f5250z).m();
                }
            }
            y();
            return;
        }
        if (id != R.id.btn_multi_function) {
            return;
        }
        String string4 = ((Button) view).getText().toString();
        g0.a("CompanyDownloadActivity", "----------------btn_multi_function,btn is:" + string4);
        if (string4.equals(getString(R.string.button_download)) || string4.equals(getString(R.string.download_new))) {
            if (a.P0(this.f5250z) || !a.F0(this.f5250z)) {
                t.b().f8645m = bVar;
                x(this.O);
                return;
            }
            CompanyDownloadActivity companyDownloadActivity = this.f5250z;
            String str = String.format(new q(4, companyDownloadActivity).i(a.P(), R.string.company_apps_download_with_data_desc), a.B(companyDownloadActivity));
            String string5 = companyDownloadActivity.getString(R.string.company_apps_download_with_data);
            e eVar = new e(companyDownloadActivity, R.style.dialog_setting);
            eVar.p(string5);
            eVar.g(str);
            eVar.h(R.string.cancel, new k(this, companyDownloadActivity, 2));
            eVar.m(R.string.company_apps_update, new a8.e(2, this));
            eVar.create().show();
            r8.q.b().getClass();
            eVar.e(true);
            eVar.s();
            return;
        }
        if (string4.equals(getString(R.string.button_download_backgroud))) {
            Intent intent2 = new Intent("com.oplus.cota.COTA_DOWNLOAD_BACKGROUND");
            intent2.setClassName(getPackageName(), CotaService.class.getName());
            startService(intent2);
            y();
            return;
        }
        if (string4.equals(getString(R.string.download_exit))) {
            f0.j(getApplicationContext()).c();
            y();
            return;
        }
        if (!string4.equals(getString(R.string.complete))) {
            if (this.Q) {
                a.W0(this.f5250z);
                return;
            }
            return;
        }
        if (this.T.f8618m == 1) {
            Intent intent3 = new Intent("com.oplus.cota.COTA_SHOW_COMPANY_FORCE_REBOOT_DIALOG");
            intent3.setClassName(this.f5250z.getPackageName(), CotaService.class.getName());
            this.f5250z.startService(intent3);
        } else {
            r rVarA2 = s.a();
            r rVarE2 = s.e(0);
            if (a.i(rVarA2) || a.i(rVarE2)) {
                if (a.h0() && a.O0(this.f5250z)) {
                    g0.a("CompanyDownloadActivity", "cota has been install success. try to install pac.");
                    f0.j(this.f5250z).m();
                }
                y();
                return;
            }
            if (a.O0(this.f5250z) && !a.j0(this.f5250z) && !rVarA2.f8612f.equals(rVarE2.f8612f)) {
                t.b().f8645m = bVar2;
                Intent intent4 = new Intent("com.oplus.cota.COTA_SHOW_UPDATE_DIALOG");
                intent4.setClassName(this.f5250z.getPackageName(), CotaService.class.getName());
                this.f5250z.startService(intent4);
            } else if (a.h0() && a.O0(this.f5250z)) {
                g0.a("CompanyDownloadActivity", "cota has been install success. try to install pac.");
                f0.j(this.f5250z).m();
            }
        }
        y();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v();
        w();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w0 w0Var = (w0) t();
        if (!w0Var.f447p) {
            w0Var.f447p = true;
            w0Var.e(false);
        }
        this.f5250z = this;
        if (a.N0() || a.B0(this)) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        Intent intent = getIntent();
        if (intent != null) {
            this.H = intent.getBooleanExtra("showHintMsg", false);
            this.I = intent.getBooleanExtra("fromDownloadingNotification", false);
            this.J = intent.getBooleanExtra("fromGuideActivity", false);
            this.L = intent.getBooleanExtra("fromResume", false);
            this.K = intent.getBooleanExtra("fromCode", false);
            this.M = intent.getBooleanExtra("fromBatteryLowNotificationAction", false);
            this.N = intent.getBooleanExtra("fromInsufficientStorageNotificationAction", false);
            this.Q = intent.getBooleanExtra("fromClear", false);
            g0.a("CompanyDownloadActivity", "----------------onCreate,mShowHintMsgOnce:" + this.H + ",mIsFromBatteryLowNotificationAction:" + this.M + ",mIsFromInsufficientStorageNotificationAction:" + this.N);
        }
        r rVarB = s.b();
        this.T = rVarB;
        if (a.i(rVarB) && !this.K && !this.Q) {
            g0.d("CompanyDownloadActivity", "cotaInfo is null return");
            return;
        }
        HashMap map = a.f8516f;
        b bVar = b.TYPE_COMPANY;
        this.O = ((Boolean) ((x) map.get(bVar)).a(Boolean.FALSE, "pref.company_appointment_upgrade")).booleanValue();
        a.m0(getWindow());
        v();
        this.P = a.r0();
        this.f208g.a(this, new a8.a(0, this));
        if (this.P && !this.K && !this.Q) {
            a.Q0(true);
            ((x) a.f8516f.get(bVar)).e("download", "pref.company_force_upgrade_resume_from");
        }
        if (this.I) {
            f0.j(this.f5250z).d();
        }
        if (this.G == null) {
            this.G = new d(this, 0);
        }
        t8.a.m().D(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        g0.a("CompanyDownloadActivity", "----------------onDestroy");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) t8.a.m().f9425c;
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(this);
        }
        if (this.P && this.R) {
            a.Q0(false);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        if (i7 == 4) {
            this.f208g.b();
            return true;
        }
        c.w("----------------onKeyUp,keyCode is:", i7, "CompanyDownloadActivity");
        return super.onKeyUp(i7, keyEvent);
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
    public final void onResume() {
        super.onResume();
        t.b().f8636b = true;
        z7.e eVarK = z7.e.k();
        d dVar = this.G;
        eVarK.getClass();
        z7.e.a(dVar);
        w();
        if (this.H) {
            if (a.A(this.f5250z) < 20) {
                r8.q.b().c(this.f5250z, 3, false, null, new a8.e(0, this));
            } else if (this.T != null && a.z() < a.D(this.T)) {
                r8.q.b().c(this.f5250z, 4, false, new a8.e(1, this), null);
            } else if (a.H0(this.f5250z) && a.F0(this.f5250z)) {
                x(this.O);
            }
            this.H = false;
        }
        if (this.M) {
            f0.j(this.f5250z).g();
            if (a.A(this.f5250z) < 20) {
                r8.q.b().c(this.f5250z, 3, false, null, new a8.e(0, this));
            } else {
                x(this.O);
            }
        } else if (this.N) {
            f0.j(this.f5250z).g();
            CompanyDownloadActivity companyDownloadActivity = this.f5250z;
            Intent intentW = a.w(companyDownloadActivity, new Intent("oplus.intent.action.CLEAR_MAIN_ACTIVITY"));
            if (intentW != null) {
                companyDownloadActivity.startActivity(intentW);
            }
        } else if (this.J && z7.e.k().f11098k == 1) {
            x(this.O);
        } else if (this.L && z7.e.k().f11098k == 1) {
            x(this.O);
        }
        g0.a("CompanyDownloadActivity", "----------------onResume");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        t.b().f8636b = false;
        z7.e eVarK = z7.e.k();
        d dVar = this.G;
        eVarK.getClass();
        z7.e.f(dVar);
        g0.a("CompanyDownloadActivity", "----------------onStop");
        int i7 = z7.e.k().f11098k;
        if (a.O0(this.f5250z)) {
            if (i7 == 5 || i7 == 3 || i7 == 2) {
                Intent intent = new Intent("com.oplus.cota.COTA_DOWNLOAD_BACKGROUND");
                intent.setClassName(getPackageName(), CotaService.class.getName());
                startService(intent);
            } else if (i7 == 8) {
                f0.j(this.f5250z).k(4);
            }
        }
    }

    public final void v() {
        if (a.z0()) {
            setContentView(R.layout.activity_company_download_wizard);
        } else {
            setContentView(R.layout.activity_company_download);
        }
        this.S = (EffectiveAnimationView) findViewById(R.id.complete_status);
        this.A = (ImageView) findViewById(R.id.img_operator_logo);
        this.B = (RoundProgressBar) findViewById(R.id.download_progress);
        this.C = (TextView) findViewById(R.id.tv_download_status);
        this.D = (TextView) findViewById(R.id.tv_download_hint_message);
        this.E = (Button) findViewById(R.id.btn_exit_download);
        this.F = (Button) findViewById(R.id.btn_multi_function);
        this.D.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.E.setOnClickListener(this);
        this.F.setOnClickListener(this);
        if (a.O0(this.f5250z) || a.z0()) {
            return;
        }
        androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) this.E.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = getResources().getDimensionPixelSize(R.dimen.navigation_bar_height) + ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
        this.E.setLayoutParams(cVar);
        androidx.constraintlayout.widget.c cVar2 = (androidx.constraintlayout.widget.c) this.F.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin = getResources().getDimensionPixelSize(R.dimen.navigation_bar_height) + ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin;
        this.F.setLayoutParams(cVar2);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0450  */
    /* JADX WARN: Code duplicated, block: B:114:0x0458  */
    /* JADX WARN: Code duplicated, block: B:116:0x0460  */
    /* JADX WARN: Code duplicated, block: B:123:0x0484  */
    /* JADX WARN: Code duplicated, block: B:125:0x048e  */
    /* JADX WARN: Code duplicated, block: B:130:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x0354  */
    /* JADX WARN: Code duplicated, block: B:72:0x0357  */
    /* JADX WARN: Code duplicated, block: B:81:0x036a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0376  */
    /* JADX WARN: Code duplicated, block: B:84:0x0379  */
    /* JADX WARN: Code duplicated, block: B:88:0x0386  */
    public final void w() {
        b bVar;
        String str;
        androidx.constraintlayout.widget.c cVar;
        String str2;
        boolean z10 = this.K;
        w8.a aVar = w8.a.f10202a;
        if (z10) {
            String strA = h9.a.a(this.f5250z.getContentResolver(), "pref.query_result_new_ver");
            String strA2 = h9.a.a(this.f5250z.getContentResolver(), "pref.query_result_company_usernickname");
            this.B.setStatus(aVar);
            this.B.setVisibility(4);
            this.S.setAnimation(R.raw.complete_page_success_anim);
            this.S.e();
            this.E.setVisibility(0);
            this.E.setText(R.string.company_apps_know);
            if (a.z0()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.E.getLayoutParams();
                layoutParams.setMarginEnd(0);
                if (a.B0(this.f5250z) || a.N0()) {
                    layoutParams.weight = 0.0f;
                    layoutParams.width = getResources().getDimensionPixelSize(R.dimen.wizard_single_btn_width);
                } else {
                    layoutParams.weight = 1.0f;
                    layoutParams.width = 0;
                }
                this.E.setLayoutParams(layoutParams);
                androidx.constraintlayout.widget.c cVar2 = (androidx.constraintlayout.widget.c) ((LinearLayout) findViewById(R.id.bottomLinearLayout)).getLayoutParams();
                cVar2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.wizard_layout_single_button_margin_horizontal));
                cVar2.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.wizard_layout_single_button_margin_horizontal));
            }
            if (TextUtils.isEmpty(strA) || h0.e("my_company") == 0 || "need_rollback".equals(h0.b())) {
                this.C.setText(R.string.company_apps_no_version);
                this.D.setVisibility(4);
                return;
            } else {
                this.C.setText(R.string.company_apps_version_already_last);
                this.D.setText(getString(R.string.company_apps_name_and_version, strA2, strA));
                return;
            }
        }
        if (this.Q) {
            this.B.setStatus(aVar);
            this.B.setVisibility(4);
            this.S.setAnimation(R.raw.complete_page_success_anim);
            this.S.e();
            this.C.setText(R.string.company_apps_clear_done);
            this.E.setVisibility(0);
            this.E.setText(R.string.company_apps_i_know);
            this.F.setVisibility(0);
            this.F.setText(R.string.notice_button_restart_now);
            this.D.setText(R.string.company_apps_clear_restart_hint);
            return;
        }
        int i7 = z7.e.k().f11098k;
        g0.a("CompanyDownloadActivity", "----------------reFreshUI,getDownloadStatus is:".concat(i.d(i7)));
        g0.b("CompanyDownloadActivity", "status: " + i.d(i7) + ";DownloadHelper.getInstance().getDownloadStatus():" + i.d(z7.e.k().f11098k));
        int iC = f.c(i7);
        if (iC != 2) {
            if (iC != 4) {
                switch (iC) {
                    case 6:
                        this.B.setIsFinished(true);
                        this.B.setProgress(100);
                        this.B.setVisibility(4);
                        this.S.setVisibility(0);
                        this.S.setAnimation(R.raw.complete_page_success_anim);
                        this.S.e();
                        this.C.setText(R.string.install_success);
                        this.E.setVisibility(8);
                        this.F.setVisibility(0);
                        this.F.setText(R.string.complete);
                        CompanyDownloadActivity companyDownloadActivity = this.f5250z;
                        r rVar = this.T;
                        this.D.setText(getString(R.string.company_apps_download_string_notice, companyDownloadActivity, rVar.f8620o, rVar.f8619n));
                        break;
                    case 7:
                        this.B.setStatus(w8.a.f10204c);
                        this.B.setVisibility(4);
                        this.S.setVisibility(0);
                        this.S.setAnimation(R.raw.complete_page_fail_anim);
                        this.S.e();
                        this.C.setText(R.string.download_fail);
                        this.D.setText(R.string.company_apps_download_string_downloading_error);
                        this.E.setVisibility(0);
                        this.F.setVisibility(0);
                        if (this.P) {
                            this.E.setText(R.string.notice_button_reboot);
                        } else {
                            this.E.setText(R.string.button_skip);
                        }
                        this.F.setText(R.string.download_new);
                        break;
                    case 8:
                        f0.j(this.f5250z).d();
                        this.B.setIsFinished(false);
                        this.B.setProgress(100);
                        this.B.setVisibility(0);
                        this.F.setVisibility(4);
                        this.S.setVisibility(4);
                        this.C.setVisibility(0);
                        this.E.setVisibility(8);
                        this.C.setText(R.string.install_installing);
                        this.D.setText(R.string.download_string_downloading_enterprise);
                        break;
                    case 9:
                        this.B.setIsFinished(true);
                        this.B.setProgress(100);
                        this.B.setVisibility(4);
                        this.S.setVisibility(0);
                        this.S.setAnimation(R.raw.complete_page_success_anim);
                        this.S.e();
                        this.C.setText(R.string.install_success);
                        r rVar2 = this.T;
                        this.D.setText(getString(R.string.company_apps_download_string_notice, rVar2.f8620o, rVar2.f8619n));
                        this.E.setVisibility(8);
                        this.F.setVisibility(0);
                        this.F.setText(R.string.complete);
                        break;
                }
            }
            bVar = b.TYPE_COMPANY;
            if (i7 != 1 && i7 != 6 && i7 != 8) {
                x xVar = (x) a.f8516f.get(bVar);
                if (this.J) {
                    str2 = "install_from_guide";
                } else {
                    str2 = "install_from_normal";
                }
                xVar.e(str2, "pref.install_from");
            }
            if (i7 != 2 || i7 == 3 || i7 == 5 || i7 == 9) {
                x xVar2 = (x) a.f8516f.get(bVar);
                if (this.J) {
                    str = "download_from_guide";
                } else {
                    str = "download_from_normal";
                }
                xVar2.e(str, "pref.download_from");
            }
            if (a.z0()) {
                if (this.E.getVisibility() == 0 || this.F.getVisibility() != 0) {
                    return;
                }
                if (a.G0(this.f5250z, this.E, this.F)) {
                    androidx.constraintlayout.widget.c cVar3 = (androidx.constraintlayout.widget.c) this.F.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) cVar3).width = getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width);
                    cVar3.bottomToTop = R.id.btn_exit_download;
                    cVar3.startToStart = 0;
                    ((ViewGroup.MarginLayoutParams) cVar3).bottomMargin = getResources().getDimensionPixelSize(R.dimen.export_bottom_button_margin_bottom);
                    this.F.setLayoutParams(cVar3);
                    androidx.constraintlayout.widget.c cVar4 = (androidx.constraintlayout.widget.c) this.E.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) cVar4).width = getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width);
                    cVar4.endToEnd = 0;
                    cVar4.setMarginEnd(0);
                    this.E.setLayoutParams(cVar4);
                    this.F.invalidate();
                    this.E.invalidate();
                    return;
                }
                androidx.constraintlayout.widget.c cVar5 = (androidx.constraintlayout.widget.c) this.F.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) cVar5).width = -2;
                cVar5.endToEnd = 0;
                cVar5.bottomToTop = -1;
                cVar5.startToStart = -1;
                this.F.setLayoutParams(cVar5);
                this.F.invalidate();
                androidx.constraintlayout.widget.c cVar6 = (androidx.constraintlayout.widget.c) this.E.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) cVar6).width = -2;
                cVar6.startToStart = 0;
                cVar6.endToEnd = -1;
                this.E.setLayoutParams(cVar6);
                this.E.invalidate();
                return;
            }
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.bottomLinearLayout);
            cVar = (androidx.constraintlayout.widget.c) linearLayout.getLayoutParams();
            if (this.E.getVisibility() != 0 && this.F.getVisibility() == 0) {
                if (a.N0() || a.B0(this.f5250z)) {
                    if (this.E.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) this.E.getLayoutParams()).weight = 0.0f;
                    }
                    if (this.F.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) this.F.getLayoutParams()).weight = 0.0f;
                    }
                    this.E.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.wizard_btn_width);
                    this.F.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.wizard_btn_width);
                } else {
                    if (this.E.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) this.E.getLayoutParams()).weight = 1.0f;
                    }
                    if (this.F.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) this.F.getLayoutParams()).weight = 1.0f;
                    }
                    this.F.getLayoutParams().width = 0;
                    this.E.getLayoutParams().width = 0;
                }
                cVar.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dimen_16dp));
                cVar.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dimen_16dp));
            } else if (this.E.getVisibility() != 0) {
                if (!a.B0(this.f5250z) || a.N0()) {
                    if (this.F.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) this.F.getLayoutParams()).weight = 0.0f;
                    }
                    this.F.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.wizard_single_btn_width);
                } else {
                    if (this.F.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) this.F.getLayoutParams()).weight = 1.0f;
                    }
                    this.F.getLayoutParams().width = 0;
                }
                cVar.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
                cVar.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
            }
            linearLayout.setLayoutParams(cVar);
        }
        r8.q qVarB = r8.q.b();
        m mVar = qVarB.f8604g;
        if (mVar != null && mVar.isShowing()) {
            qVarB.f8604g.dismiss();
        }
        m mVar2 = qVarB.f8603f;
        if (mVar2 != null && mVar2.isShowing()) {
            qVarB.f8603f.dismiss();
        }
        this.A.setVisibility(4);
        this.S.setVisibility(4);
        this.B.setIsFinished(false);
        this.B.setStatus(w8.a.f10203b);
        this.B.setVisibility(0);
        this.E.setVisibility(8);
        this.B.setProgress(z7.e.k().f11092c);
        if (!this.P && a.O0(this.f5250z)) {
            this.F.setVisibility(0);
            this.F.setText(R.string.button_download_backgroud);
        } else if (!a.O0(this.f5250z) || this.P) {
            this.F.setVisibility(4);
        }
        this.C.setVisibility(0);
        this.C.setText(R.string.company_apps_download_downloading);
        this.D.setText(this.f5250z.getString(R.string.company_apps_download_string_downloading));
        bVar = b.TYPE_COMPANY;
        if (i7 != 1) {
            x xVar3 = (x) a.f8516f.get(bVar);
            if (this.J) {
                str2 = "install_from_guide";
            } else {
                str2 = "install_from_normal";
            }
            xVar3.e(str2, "pref.install_from");
        }
        if (i7 != 2) {
            x xVar4 = (x) a.f8516f.get(bVar);
            if (this.J) {
                str = "download_from_guide";
            } else {
                str = "download_from_normal";
            }
            xVar4.e(str, "pref.download_from");
        } else {
            x xVar5 = (x) a.f8516f.get(bVar);
            if (this.J) {
                str = "download_from_guide";
            } else {
                str = "download_from_normal";
            }
            xVar5.e(str, "pref.download_from");
        }
        if (a.z0()) {
            if (this.E.getVisibility() == 0) {
                return;
            } else {
                return;
            }
        }
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.bottomLinearLayout);
        cVar = (androidx.constraintlayout.widget.c) linearLayout2.getLayoutParams();
        if (this.E.getVisibility() != 0) {
            if (this.E.getVisibility() != 0) {
                if (a.B0(this.f5250z)) {
                    if (this.F.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) this.F.getLayoutParams()).weight = 0.0f;
                    }
                    this.F.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.wizard_single_btn_width);
                } else {
                    if (this.F.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) this.F.getLayoutParams()).weight = 0.0f;
                    }
                    this.F.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.wizard_single_btn_width);
                }
                cVar.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
                cVar.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
            }
        } else if (this.E.getVisibility() != 0) {
            if (a.B0(this.f5250z)) {
                if (this.F.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) this.F.getLayoutParams()).weight = 0.0f;
                }
                this.F.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.wizard_single_btn_width);
            } else {
                if (this.F.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) this.F.getLayoutParams()).weight = 0.0f;
                }
                this.F.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.wizard_single_btn_width);
            }
            cVar.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
            cVar.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
        }
        linearLayout2.setLayoutParams(cVar);
    }

    public final void x(boolean z10) {
        if ((z10 || !a.F0(this.f5250z)) && a.A(this.f5250z) >= 20 && a.z() > a.D(this.T)) {
            f0.j(this.f5250z).i();
            f0.j(this.f5250z).d.cancel(20200512);
            Intent intent = new Intent("com.oplus.cota.COTA_START_DOWNLOAD");
            intent.putExtra("downloadWithCellular", z10);
            intent.setClassName(getPackageName(), CotaService.class.getName());
            startService(intent);
            return;
        }
        if (a.A(this.f5250z) < 20) {
            r8.q.b().c(this.f5250z, 3, false, null, new a8.e(0, this));
        } else if (a.z() < a.D(this.T)) {
            r8.q.b().c(this.f5250z, 4, false, new a8.e(1, this), null);
        }
    }

    public final void y() {
        setResult(1);
        finish();
    }
}
