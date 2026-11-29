package com.oplus.cota.main.activity;

import a8.b0;
import a8.c0;
import a8.j;
import a8.r;
import a8.v;
import a8.w;
import a8.x;
import a8.y;
import a8.z;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.operator.OplusOperatorManager;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.text.method.LinkMovementMethod;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.w0;
import androidx.appcompat.widget.d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.button.COUILoadingButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.textview.COUITextView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.cota.main.service.CotaService;
import com.oplus.wrapper.os.SystemProperties;
import f0.c;
import f8.b;
import f8.g;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Timer;
import ka.i;
import p4.e;
import r8.a;
import r8.a0;
import r8.f0;
import r8.g0;
import r8.h0;
import r8.i0;
import r8.l0;
import r8.o0;
import r8.p0;
import r8.q;
import r8.s;
import r8.t;
import r8.u;
import w7.o;
import z7.h;

/* JADX INFO: loaded from: classes.dex */
public class GuideActivity extends AppCompatActivity implements View.OnClickListener, o0, a0 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f5255g0 = 0;
    public TextView A;
    public TextView B;
    public COUIButton C;
    public COUIButton D;
    public TextView E;
    public TextView F;
    public RecyclerView H;
    public View I;
    public COUIButton J;
    public o Q;
    public COUITextView T;
    public COUITextView U;
    public COUISwitch V;
    public View X;
    public COUILoadingButton Y;
    public p0 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public c f5256a0;
    public c0 d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public r f5259e0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public GuideActivity f5261z;
    public Intent G = null;
    public ArrayList K = null;
    public boolean L = false;
    public boolean M = false;
    public boolean N = false;
    public boolean O = false;
    public f8.c P = null;
    public boolean R = false;
    public b S = b.TYPE_CARRIER;
    public boolean W = false;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f5257b0 = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f5258c0 = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f5260f0 = false;

    public final void A() {
        if (!a.z0() || !this.R) {
            setResult(1, this.G);
            finish();
        } else {
            o oVar = this.Q;
            if (oVar != null) {
                oVar.q(-1, Boolean.TRUE);
            }
        }
    }

    public final void B(GuideActivity guideActivity) {
        g0.a("GuideActivity", "show low battery dialog for pac");
        this.P = f8.c.d;
        q.b().c(guideActivity, 3, false, null, new x(this, guideActivity, 3));
    }

    public final void C(GuideActivity guideActivity, long j) {
        String string = guideActivity.getString(R.string.dialog_mobile_data_hint, Formatter.formatFileSize(guideActivity, j));
        this.P = f8.c.f5729b;
        e eVar = new e(guideActivity, 2131886413);
        eVar.p(string);
        eVar.n(guideActivity.getString(R.string.wlan_schedule_install), new x(this, guideActivity, 2), false);
        eVar.j(guideActivity.getString(R.string.cancel_download), new j(4), false);
        eVar.l(guideActivity.getString(R.string.keep_install), new x(this, guideActivity, 1));
        eVar.show().setOnDismissListener(new y(0, this));
        q.b().getClass();
        eVar.e(true);
        eVar.s();
    }

    public final void D(Intent intent) {
        intent.setClassName(getPackageName(), CotaService.class.getName());
        startService(intent);
    }

    @Override // r8.a0
    public final void a(boolean z10) {
        y(2, Boolean.valueOf(z10));
    }

    @Override // r8.o0
    public final void b(boolean z10) {
        y(0, Boolean.valueOf(z10));
    }

    @Override // r8.o0
    public final void d(String str) {
        y(1, str);
    }

    @Override // r8.a0
    public final void e() {
        this.d0.sendEmptyMessage(3);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i7, int i10, Intent intent) {
        o oVar;
        o oVar2;
        g0.a("GuideActivity", "----------------requestCode:" + i7 + ",resultCode:" + i10);
        if (i7 == 1) {
            if (i10 == 1) {
                if ((a.h0() || (!a.i(s.a()) && a.g0())) && !a.O0(this.f5261z)) {
                    w();
                    return;
                }
                if (this.O) {
                    g0.a("GuideActivity", "don't finish,because pac is showing");
                    return;
                }
                if (a.z0() && (oVar = this.Q) != null && this.R) {
                    oVar.q(-1, Boolean.FALSE);
                    finishAfterTransition();
                    return;
                } else {
                    setResult(1, this.G);
                    finish();
                    return;
                }
            }
            if (i10 == 2) {
                setResult(2, this.G);
                finish();
                return;
            }
            if (i10 == 3) {
                finish();
                return;
            }
            if (i10 != 4) {
                if (i10 != 5) {
                    return;
                }
                finishAfterTransition();
            } else if (!a.z0() || (oVar2 = this.Q) == null) {
                setResult(1, this.G);
                finish();
            } else {
                oVar2.q(-1, Boolean.FALSE);
                finishAfterTransition();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        boolean z10;
        boolean z11;
        int id = view.getId();
        b bVar = b.TYPE_COMPANY;
        f8.c cVar = f8.c.f5730c;
        b bVar2 = b.TYPE_CARRIER;
        b bVar3 = b.TYPE_PAC;
        int i7 = 1;
        switch (id) {
            case R.id.btn_guide_left /* 2131296390 */:
                b bVar4 = this.S;
                if (bVar4 != bVar2) {
                    if (bVar4 == bVar3) {
                        g0.a("GuideActivity", "skip btn click");
                        x();
                        LinkedHashSet linkedHashSet = u.f8647a;
                        u.a(this.f5261z, 1);
                        ((r8.x) a.f8516f.get(bVar3)).e(Boolean.TRUE, "historical_download_failure_reported");
                        a.k(this.f5261z);
                        a.A1(false);
                        A();
                    } else if (bVar4 == bVar) {
                        h9.a.b(getContentResolver(), "cota_has_update", 0);
                        a.g1(this.f5261z);
                        if (!a.i(s.a())) {
                            t.b().f8645m = bVar2;
                        }
                        if (!(a.h0() || t.b().c(bVar2)) || a.O0(this.f5261z)) {
                            A();
                        } else {
                            w();
                        }
                    }
                } else if (a.I0()) {
                    a.w1(this.f5261z);
                    if (a.k0(this.f5261z)) {
                        g0.c("GuideActivity", "showUpdateConfigurationDialog user has skip to download POM");
                        a.u(1, getApplicationContext(), "refuse");
                        a.g1(this.f5261z);
                        a.u1("click_from_guide");
                        z10 = false;
                        h9.a.b(getContentResolver(), "cota_has_update", 0);
                    } else {
                        z10 = false;
                        a.s1(this.f5261z, "click_from_guide");
                    }
                    a.z1(z10);
                    if (!a.h0()) {
                        setResult(1, this.G);
                        finish();
                    } else {
                        w();
                    }
                }
                break;
            case R.id.btn_guide_right /* 2131296391 */:
                b bVar5 = this.S;
                if (bVar5 == bVar2) {
                    a.v1(this.f5261z, "click_from_guide");
                    Intent intent = new Intent();
                    intent.setFlags(67108864);
                    intent.putExtra("fromGuideActivity", true);
                    intent.setClass(this.f5261z, DownloadActivity.class);
                    startActivityForResult(intent, 1);
                } else if (bVar5 == bVar3) {
                    g0.a("GuideActivity", "install btn click");
                    if (!this.L) {
                        LinkedHashSet linkedHashSet2 = u.f8647a;
                        u.a(this.f5261z, 2);
                        if (a.E0(this.f5261z)) {
                            B(this.f5261z);
                        } else if (!a.F0(this.f5261z)) {
                            z7.e.k().s(2, false);
                            SparseArray sparseArray = new SparseArray();
                            sparseArray.put(2, new a8.q(i7));
                            z7.e.k().h(getApplicationContext(), 2, sparseArray);
                            A();
                        } else {
                            C(this.f5261z, z7.e.k().m(2).b(this.f5261z));
                        }
                    } else {
                        this.L = true;
                    }
                } else if (bVar5 == bVar) {
                    if (!a.P0(this.f5261z) && a.F0(this.f5261z)) {
                        GuideActivity guideActivity = this.f5261z;
                        this.P = cVar;
                        q.b().c(guideActivity, 10, false, null, null);
                    } else {
                        a.v1(this.f5261z, "click_from_guide");
                        CompanyDownloadActivity.A(this.f5261z);
                    }
                }
                break;
            case R.id.btn_update /* 2131296394 */:
                a.v1(this.f5261z, "click_from_guide");
                Intent intent2 = new Intent();
                intent2.setFlags(67108864);
                intent2.putExtra("fromGuideActivity", true);
                intent2.setClass(this.f5261z, DownloadActivity.class);
                startActivityForResult(intent2, 1);
                break;
            case R.id.company_apps_back_btn /* 2131296446 */:
                if (!a.z0()) {
                    z();
                } else {
                    h9.a.b(getContentResolver(), "cota_has_update", 0);
                    a.g1(this.f5261z);
                    if (!a.i(s.a())) {
                        t.b().f8645m = bVar2;
                    }
                    if (!(a.h0() || t.b().c(bVar2)) || a.O0(this.f5261z)) {
                        o oVar = this.Q;
                        if (oVar != null && this.R) {
                            oVar.q(10001, Boolean.TRUE);
                        } else {
                            z();
                        }
                    } else {
                        w();
                    }
                }
                break;
            case R.id.company_apps_update /* 2131296454 */:
                if (!a.P0(this.f5261z) && a.F0(this.f5261z)) {
                    GuideActivity guideActivity2 = this.f5261z;
                    this.P = cVar;
                    q.b().c(guideActivity2, 10, false, null, null);
                } else {
                    a.v1(this.f5261z, "click_from_guide");
                    CompanyDownloadActivity.A(this.f5261z);
                }
                break;
            case R.id.company_continue /* 2131296459 */:
                if (this.f5259e0 == null) {
                    this.f5259e0 = new r(0, this);
                    Object obj = i0.f8561b;
                    i0 i0VarK = a.K();
                    r rVar = this.f5259e0;
                    i0VarK.getClass();
                    i.e(rVar, "observer");
                    LinkedHashSet linkedHashSet3 = i0VarK.f8562a;
                    if (linkedHashSet3.contains(rVar)) {
                        g0.a("ResumeDownManager", "subscribe: already subscribe");
                    } else {
                        linkedHashSet3.add(rVar);
                    }
                }
                Intent intent3 = new Intent(this, (Class<?>) CotaService.class);
                intent3.setAction("oplus.intent.action.COTA_FROM_NETWORKING_TIPS");
                startService(intent3);
                COUILoadingButton cOUILoadingButton = this.Y;
                if (cOUILoadingButton.f3060j0 == null) {
                    cOUILoadingButton.addTextChangedListener(new com.google.android.material.textfield.a(4, cOUILoadingButton));
                    h4.e eVar = new h4.e(cOUILoadingButton, 0);
                    ValueAnimator valueAnimatorM = COUILoadingButton.m(51.0f, 127.5f, 133L, 0L, eVar);
                    ValueAnimator valueAnimatorM2 = COUILoadingButton.m(127.5f, 255.0f, 67L, 133L, eVar);
                    ValueAnimator valueAnimatorM3 = COUILoadingButton.m(255.0f, 127.5f, 67L, 467L, eVar);
                    ValueAnimator valueAnimatorM4 = COUILoadingButton.m(127.5f, 51.0f, 133L, 533L, eVar);
                    h4.e eVar2 = new h4.e(cOUILoadingButton, 1);
                    ValueAnimator valueAnimatorM5 = COUILoadingButton.m(51.0f, 127.5f, 133L, 333L, eVar2);
                    ValueAnimator valueAnimatorM6 = COUILoadingButton.m(127.5f, 255.0f, 67L, 466L, eVar2);
                    ValueAnimator valueAnimatorM7 = COUILoadingButton.m(255.0f, 127.5f, 67L, 800L, eVar2);
                    ValueAnimator valueAnimatorM8 = COUILoadingButton.m(127.5f, 51.0f, 133L, 866L, eVar2);
                    h4.e eVar3 = new h4.e(cOUILoadingButton, 2);
                    ValueAnimator valueAnimatorM9 = COUILoadingButton.m(51.0f, 127.5f, 133L, 666L, eVar3);
                    ValueAnimator valueAnimatorM10 = COUILoadingButton.m(127.5f, 255.0f, 67L, 799L, eVar3);
                    ValueAnimator valueAnimatorM11 = COUILoadingButton.m(255.0f, 127.5f, 67L, 1133L, eVar3);
                    ValueAnimator valueAnimatorM12 = COUILoadingButton.m(127.5f, 51.0f, 133L, 1199L, eVar3);
                    AnimatorSet animatorSet = new AnimatorSet();
                    cOUILoadingButton.f3060j0 = animatorSet;
                    animatorSet.playTogether(valueAnimatorM, valueAnimatorM2, valueAnimatorM3, valueAnimatorM4, valueAnimatorM5, valueAnimatorM6, valueAnimatorM7, valueAnimatorM8, valueAnimatorM9, valueAnimatorM10, valueAnimatorM11, valueAnimatorM12);
                    cOUILoadingButton.f3060j0.setInterpolator(new x3.c());
                    cOUILoadingButton.f3060j0.addListener(new d(8, cOUILoadingButton));
                }
                if (cOUILoadingButton.U == 0) {
                    cOUILoadingButton.U = 1;
                    cOUILoadingButton.setText("");
                    cOUILoadingButton.f3060j0.start();
                }
                break;
            case R.id.recommended_apps_back_btn /* 2131296862 */:
                g0.a("GuideActivity", "back btn click");
                if (a.O0(this.f5261z)) {
                    f0.j(this.f5261z).m();
                    x();
                    ((r8.x) a.f8516f.get(bVar3)).e(Boolean.TRUE, "historical_download_failure_reported");
                    a.k(this.f5261z);
                    a.A1(false);
                } else {
                    h9.a.b(getContentResolver(), "cota_has_update", 1);
                }
                LinkedHashSet linkedHashSet4 = u.f8647a;
                u.a(this.f5261z, 4);
                z();
                break;
            case R.id.recommended_apps_install_btn /* 2131296865 */:
                g0.a("GuideActivity", "install btn click");
                if (!this.L) {
                    LinkedHashSet linkedHashSet5 = u.f8647a;
                    u.a(this.f5261z, 2);
                    if (a.E0(this.f5261z)) {
                        B(this.f5261z);
                    } else if (!a.F0(this.f5261z)) {
                        z7.e.k().s(2, false);
                        SparseArray sparseArray2 = new SparseArray();
                        sparseArray2.put(2, new a8.q(0));
                        z7.e.k().h(getApplicationContext(), 2, sparseArray2);
                        A();
                    } else {
                        C(this.f5261z, z7.e.k().m(2).b(this.f5261z));
                    }
                } else {
                    this.L = true;
                }
                break;
            case R.id.recommended_apps_skip /* 2131296867 */:
                g0.a("GuideActivity", "skip btn click");
                x();
                LinkedHashSet linkedHashSet6 = u.f8647a;
                u.a(this.f5261z, 1);
                ((r8.x) a.f8516f.get(bVar3)).e(Boolean.TRUE, "historical_download_failure_reported");
                a.k(this.f5261z);
                a.A1(false);
                A();
                break;
            case R.id.tv_update_later /* 2131297088 */:
                if (a.I0()) {
                    a.w1(this.f5261z);
                    if (a.k0(this.f5261z)) {
                        g0.c("GuideActivity", "showUpdateConfigurationDialog user has skip to download POM");
                        a.u(1, getApplicationContext(), "refuse");
                        a.g1(this.f5261z);
                        a.u1("click_from_guide");
                        z11 = false;
                        h9.a.b(getContentResolver(), "cota_has_update", 0);
                    } else {
                        z11 = false;
                        a.s1(this.f5261z, "click_from_guide");
                    }
                    a.z1(z11);
                    if (!a.h0()) {
                        setResult(1, this.G);
                        finish();
                    } else {
                        w();
                    }
                }
                break;
            case R.id.wifi_appointment /* 2131297125 */:
                GuideActivity guideActivity3 = this.f5261z;
                this.P = f8.c.f5728a;
                q.b().c(guideActivity3, 8, false, new j(3), new x(this, guideActivity3, 0));
                break;
            case R.id.wlan_name /* 2131297129 */:
                g0.a("GuideActivity", "startWifiSettings");
                this.Z.c();
                break;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        View decorView;
        h hVar;
        final int i7 = 0;
        final int i10 = 1;
        super.onCreate(bundle);
        this.f208g.a(this, new a8.a(2, this));
        w0 w0Var = (w0) t();
        if (!w0Var.f447p) {
            w0Var.f447p = true;
            w0Var.e(false);
        }
        this.f5261z = this;
        Intent intent = getIntent();
        if (intent != null) {
            this.G = new Intent(intent);
            this.N = intent.getBooleanExtra("fromCompany", false);
            this.R = !TextUtils.isEmpty(intent.getStringExtra("next_action"));
            g0.a("GuideActivity", "mIsNewJumpMethod:" + this.R);
        }
        if ((a.N0() || a.B0(this.f5261z)) && (this.N || a.A0())) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        if (h0.g() && !a.O0(this.f5261z) && (!a.H0(this.f5261z) || s.b() == null)) {
            this.Q = new o(this);
            a.l0(getWindow());
            if (a.z0()) {
                setContentView(R.layout.company_networking_tips);
            } else {
                setContentView(R.layout.export_company_networking_tips);
            }
            this.Y = (COUILoadingButton) findViewById(R.id.company_continue);
            this.T = (COUITextView) findViewById(R.id.wlan_name);
            this.U = (COUITextView) findViewById(R.id.mobile_data_text);
            this.V = (COUISwitch) findViewById(R.id.mobile_data_switch);
            this.X = findViewById(R.id.mobile_data_switch_touch_interceptor);
            this.T.setOnClickListener(this);
            this.V.setOnClickListener(this);
            this.V.setOnCheckedChangeListener(new z(i7, this));
            this.Y.setOnClickListener(this);
            getWindow().setBackgroundDrawable(pa.e.n(this, R.drawable.bootreg_page_background_color));
            if (a.z0()) {
                COUITextView cOUITextView = (COUITextView) findViewById(R.id.company_apps_title);
                cOUITextView.setText(R.string.networking_tips);
                cOUITextView.getViewTreeObserver().addOnGlobalLayoutListener(new a8.a0(cOUITextView, 0));
                COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.toolbar);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cOUIToolbar.getLayoutParams();
                layoutParams.topMargin = a.b0(this);
                cOUIToolbar.setLayoutParams(layoutParams);
                cOUIToolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: a8.p

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ GuideActivity f163b;

                    {
                        this.f163b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GuideActivity guideActivity = this.f163b;
                        switch (i7) {
                            case 0:
                                int i11 = GuideActivity.f5255g0;
                                guideActivity.z();
                                break;
                            default:
                                int i12 = GuideActivity.f5255g0;
                                guideActivity.getClass();
                                r8.a.Q0(false);
                                guideActivity.z();
                                break;
                        }
                    }
                });
                o oVar = this.Q;
                oVar.f10179e = Boolean.TRUE;
                View viewFindViewById = findViewById(R.id.progressBar);
                if (viewFindViewById != null) {
                    oVar.f10185l = viewFindViewById;
                }
                this.Q.e();
                EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById(R.id.icon);
                effectiveAnimationView.setAnimation(0);
                effectiveAnimationView.setImageResource(R.drawable.icon_network_domestic);
            } else {
                ((ImageView) findViewById(R.id.icon)).setImageResource(R.drawable.icon_network);
                COUITextView cOUITextView2 = (COUITextView) findViewById(R.id.guide_title);
                cOUITextView2.setText(R.string.networking_tips);
                cOUITextView2.getViewTreeObserver().addOnGlobalLayoutListener(new a8.a0(cOUITextView2, 1));
                if (!a.O0(this.f5261z)) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.bottom_button_layout);
                    androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) constraintLayout.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = getResources().getDimensionPixelSize(R.dimen.navigation_bar_height) + ((ViewGroup.MarginLayoutParams) cVar).bottomMargin;
                    constraintLayout.setLayoutParams(cVar);
                }
            }
            this.Z = new p0(this);
            this.f5256a0 = new c(this);
            p0 p0Var = this.Z;
            p0Var.f8593b.registerReceiver(p0Var.f8597g, p0Var.f8594c, 2);
            this.Z.f8596f = this;
            this.f5256a0.d();
            this.f5256a0.f5638b = this;
            this.d0 = new c0(this, this, 0);
            this.f5260f0 = true;
            return;
        }
        if (a.E0(this.f5261z) || a.k0(this.f5261z)) {
            if (a.o0() && !a.L0() && !a.g0()) {
                g0.a("GuideActivity", "should ignore low battery with pac.");
            } else if (a.k0(this.f5261z)) {
                g0.a("GuideActivity", "skip pom, ignore it.");
                setResult(1, this.G);
                finish();
                return;
            }
        }
        if (!a.z0() || (a.z0() && !a.f0())) {
            setContentView(R.layout.export_guide_layout);
            this.B = (TextView) findViewById(R.id.guide_title);
            COUIButton cOUIButton = (COUIButton) findViewById(R.id.btn_guide_right);
            this.C = cOUIButton;
            cOUIButton.setOnClickListener(this);
            COUIButton cOUIButton2 = (COUIButton) findViewById(R.id.btn_guide_left);
            this.D = cOUIButton2;
            cOUIButton2.setOnClickListener(this);
            if (!a.O0(this.f5261z)) {
                ConstraintLayout constraintLayout2 = (ConstraintLayout) findViewById(R.id.bottom_button_layout);
                androidx.constraintlayout.widget.c cVar2 = (androidx.constraintlayout.widget.c) constraintLayout2.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin = getResources().getDimensionPixelSize(R.dimen.navigation_bar_height) + ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin;
                constraintLayout2.setLayoutParams(cVar2);
            }
        }
        if (a.o0() && ((!a.g0() && !a.O0(this.f5261z)) || (!this.N && a.O0(this.f5261z)))) {
            b bVar = b.TYPE_PAC;
            this.S = bVar;
            if (a.L0()) {
                g0.d("GuideActivity", "jump to InterceptActivity");
                h9.a.b(getContentResolver(), "cota_has_update", 0);
                if (SystemProperties.getBoolean("ro.oplus.cota.force_show_intercept_activity", false)) {
                    g0.a("GuideActivity", "force show intercept activity.");
                    g0.a("GuideActivity", "setting intercept activity timer=60000");
                    new Timer().schedule(new v(this, 0), 60000L);
                } else {
                    z7.e eVarK = z7.e.k();
                    synchronized (eVarK.f11097i) {
                        hVar = (h) eVarK.f11097i.get(2);
                    }
                    if (hVar == null) {
                        g0.a("GuideActivity", "no download thread running, return");
                        A();
                    } else {
                        int i11 = hVar.f11122w;
                        if (i11 == 5 || i11 == 9) {
                            g0.a("GuideActivity", "img downloading or installing... ... cancel");
                            if (i11 == 5) {
                                g0.a("GuideActivity", "img downloading... ... cancel");
                                r8.r rVarF = s.f();
                                if (a.i(rVarF) || !TextUtils.isEmpty(rVarF.f8623r)) {
                                    a.h1(this.f5261z, hVar.j);
                                }
                            }
                            String str = hVar.f11118s;
                            hVar.f11109i = true;
                            if (a.U(this.f5261z, str) != null) {
                                g0.a("GuideActivity", "the last package has been installed: " + hVar.f11118s);
                                A();
                            } else if (i11 == 9) {
                                new Timer().schedule(new v(this, 1), com.heytap.mcssdk.constant.a.f5015r);
                                OplusOperatorManager.getInstance().registerCotaObserver(new w(this, str));
                                g0.a("GuideActivity", "img create and rename... ... wait");
                            } else {
                                g0.a("GuideActivity", "the package is downloading: " + hVar.f11118s);
                                A();
                            }
                        } else if (i11 == 10) {
                            g0.a("GuideActivity", "img install finish... ... finish");
                            A();
                        } else if (i11 == 8) {
                            g0.a("GuideActivity", "img error... ... finish");
                            A();
                        } else if (i11 == 7) {
                            g0.a("GuideActivity", "img installing... ... wait");
                            A();
                        } else if (i11 == 3) {
                            g0.a("GuideActivity", "img start... ... interrupt and finish");
                            hVar.f11109i = true;
                            A();
                        } else if (i11 == 1 || i11 == 2) {
                            g0.a("GuideActivity", "img none or wait start... ... intercept and finish");
                            hVar.f11109i = true;
                            A();
                        } else {
                            g0.a("GuideActivity", "img unknown case:" + z2.i.d(i11) + "... ... finish");
                            A();
                        }
                    }
                }
                System.currentTimeMillis();
                String str2 = s5.b.f8968b;
                s5.a.f8967a.a(this);
                setTheme(R.style.DarkForceStyle);
                setContentView(R.layout.activity_intercept);
                a.l0(getWindow());
                return;
            }
            g0.a("GuideActivity", "common pac flow.");
            findViewById(R.id.pac_content).setVisibility(0);
            ((ImageView) findViewById(R.id.icon)).setImageResource(R.drawable.icon_pac);
            getWindow().setStatusBarColor(x1.j.d(this.f5261z, R.attr.couiColorBackgroundWithCard));
            h9.a.b(getContentResolver(), "cota_has_update", 0);
            if (a.O0(this.f5261z) && !((Boolean) ((r8.x) a.f8516f.get(bVar)).a(Boolean.FALSE, "pac_wlan_notification")).booleanValue()) {
                LinkedHashSet linkedHashSet = u.f8647a;
                u.a(this.f5261z, 7);
            }
            a.A1(false);
            if (!a.q0()) {
                g0.b("GuideActivity", "app icon download not finish.");
                A();
                return;
            }
            System.currentTimeMillis();
            String str3 = s5.b.f8968b;
            s5.a.f8967a.a(this);
            setTheme(R.style.PacGuideActivityTheme);
            this.I = findViewById(R.id.recommended_apps_driver);
            this.B.setText(R.string.recommended_apps_title);
            this.B.getViewTreeObserver().addOnGlobalLayoutListener(new a8.s(this, 0));
            this.C.setText(R.string.install);
            this.D.setVisibility(0);
            if (a.O0(this.f5261z)) {
                this.D.setText(R.string.cancel);
                a.m0(getWindow());
            } else {
                this.D.setText(R.string.button_skip);
                Window window = getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    decorView.setSystemUiVisibility(8192);
                    decorView.setOnSystemUiVisibilityChangeListener(new r8.c(window));
                }
                getWindow().setNavigationBarColor(x1.j.d(this.f5261z, R.attr.couiColorBackgroundWithCard));
            }
            this.H = (RecyclerView) findViewById(R.id.recommended_apps_list);
            ArrayList arrayList = new ArrayList();
            int iIntValue = ((Integer) ((r8.x) a.f8516f.get(b.TYPE_APP_ICON)).b("count")).intValue();
            for (int i12 = 0; i12 < iIntValue; i12++) {
                String str4 = (String) ((r8.x) a.f8516f.get(b.TYPE_APP_ICON)).b("item_" + i12);
                g0.a("GuideActivity", "from share pref: " + str4);
                if (!TextUtils.isEmpty(str4)) {
                    String[] strArrSplit = str4.split(",");
                    String str5 = strArrSplit[0];
                    if (strArrSplit[1].equals(strArrSplit[2])) {
                        arrayList.add(str5);
                    }
                }
            }
            f8.e eVarM = z7.e.k().m(2);
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                f8.d dVarE = eVarM.e((String) arrayList.get(i13));
                if (dVarE != null) {
                    arrayList2.add(dVarE);
                }
            }
            this.K = arrayList2;
            if (arrayList2.isEmpty()) {
                A();
                return;
            }
            g0.a("GuideActivity", "setting recyclerview.");
            if (a.B0(this.f5261z)) {
                this.H.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.dimen_486dp);
            }
            this.O = true;
            HashMap map = a.f8516f;
            b bVar2 = b.TYPE_PAC;
            ((r8.x) map.get(bVar2)).e(Boolean.TRUE, "triggered_has_pac");
            ((r8.x) a.f8516f.get(bVar2)).e(Boolean.FALSE, "pac_wlan_notification");
            g gVar = new g(this, this.K);
            this.H.setAdapter(gVar);
            this.H.addOnLayoutChangeListener(new a8.u(i7, this, gVar));
            this.H.setLayoutManager(new LinearLayoutManager(1));
            if (a.G0(this.f5261z, this.D, this.C) && this.D.getVisibility() == 0 && this.C.getVisibility() == 0) {
                this.D.setWidth(getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width));
                this.C.setWidth(getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width));
                androidx.constraintlayout.widget.c cVar3 = (androidx.constraintlayout.widget.c) this.C.getLayoutParams();
                cVar3.bottomToTop = R.id.btn_guide_left;
                cVar3.startToStart = 0;
                ((ViewGroup.MarginLayoutParams) cVar3).bottomMargin = getResources().getDimensionPixelSize(R.dimen.export_bottom_button_margin_bottom);
                this.C.setLayoutParams(cVar3);
                androidx.constraintlayout.widget.c cVar4 = (androidx.constraintlayout.widget.c) this.D.getLayoutParams();
                cVar4.endToEnd = 0;
                cVar4.setMarginEnd(0);
                this.D.setLayoutParams(cVar4);
                return;
            }
            return;
        }
        if ((!(this.N && a.A0()) && (!a.A0() || a.O0(this.f5261z))) || !a.f0()) {
            this.S = b.TYPE_CARRIER;
            String str6 = s5.b.f8968b;
            s5.a.f8967a.a(this);
            setTheme(R.style.DarkForceStyle);
            this.A = (TextView) findViewById(R.id.tv_download_hint_message);
            this.F = (TextView) findViewById(R.id.tv_download_free_message);
            this.E = (TextView) findViewById(R.id.wifi_appointment);
            String strI = new com.coui.appcompat.progressbar.q(4, this.f5261z).i(a.P(), R.string.actionbar_title);
            if (a.A0()) {
                strI = getString(R.string.actionbar_title_enterprise);
            }
            if (a.J0() && !a.p0(this.f5261z)) {
                strI = strI.replace("Vodafone", "Carrier");
            }
            findViewById(R.id.carrier_content).setVisibility(0);
            this.B.setText(strI);
            this.B.getViewTreeObserver().addOnGlobalLayoutListener(new a8.s(this, 1));
            this.C.setText(("Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) ? getString(R.string.button_update_vodafong) : getString(R.string.button_update));
            String strI2 = new com.coui.appcompat.progressbar.q(4, this.f5261z).i(a.P(), R.string.guideActivity_info_text);
            if (a.A0()) {
                strI2 = getString(R.string.guideActivity_info_text_enterprise);
            }
            String strReplace = String.format(strI2, a.P());
            if (a.J0() && !a.p0(this.f5261z)) {
                strReplace = strReplace.replace("Vodafone", "Carrier");
            }
            this.A.setText(strReplace);
            int iN = a.N(this.f5261z);
            r8.r rVarA = s.a();
            if (!a.i(rVarA)) {
                if (!rVarA.f8630y && !a.C0() && iN != 2) {
                    this.E.setVisibility(0);
                    this.E.setOnClickListener(this);
                }
                if (a.C0() && iN != 2) {
                    this.F.setVisibility(0);
                }
            }
            if (a.I0()) {
                this.D.setText(R.string.button_skip);
                this.D.setVisibility(0);
            }
            Intent intent2 = new Intent("com.oplus.cota.START_SERVICE");
            intent2.putExtra("removeProvisionedMsg", true);
            D(intent2);
            if (a.G0(this.f5261z, this.D, this.C) && this.D.getVisibility() == 0 && this.C.getVisibility() == 0) {
                this.D.setWidth(getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width));
                this.C.setWidth(getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width));
                androidx.constraintlayout.widget.c cVar5 = (androidx.constraintlayout.widget.c) this.C.getLayoutParams();
                cVar5.bottomToTop = R.id.btn_guide_left;
                cVar5.startToStart = 0;
                ((ViewGroup.MarginLayoutParams) cVar5).bottomMargin = getResources().getDimensionPixelSize(R.dimen.export_bottom_button_margin_bottom);
                this.C.setLayoutParams(cVar5);
                androidx.constraintlayout.widget.c cVar6 = (androidx.constraintlayout.widget.c) this.D.getLayoutParams();
                cVar6.endToEnd = 0;
                cVar6.setMarginEnd(0);
                this.D.setLayoutParams(cVar6);
            }
            a.l0(getWindow());
            getWindow().setStatusBarColor(x1.j.d(this.f5261z, R.attr.couiColorBackground));
            t.b().d = true;
            if (!"de".equals(this.f5261z.getResources().getConfiguration().locale.getLanguage()) || "Vodafone".equals(a.P()) || "Vodacom".equals(a.P())) {
                this.B.setTextSize(32.0f);
                return;
            } else {
                this.B.setText("Update der Netzbetreiber-\neinstellungen und neue Apps");
                this.B.setTextSize(22.0f);
                return;
            }
        }
        b bVar3 = b.TYPE_COMPANY;
        this.S = bVar3;
        this.M = a.r0();
        z7.e.k().f11098k = 1;
        if (!a.z0()) {
            if (this.M || a.O0(this.f5261z)) {
                a.m0(getWindow());
            }
            getWindow().setNavigationBarColor(x1.j.d(this.f5261z, R.attr.couiColorBackgroundWithCard));
            getWindow().setStatusBarColor(x1.j.d(this.f5261z, R.attr.couiColorBackgroundWithCard));
            ConstraintLayout constraintLayout3 = (ConstraintLayout) findViewById(R.id.company_content);
            constraintLayout3.setVisibility(0);
            androidx.constraintlayout.widget.c cVar7 = (androidx.constraintlayout.widget.c) constraintLayout3.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) cVar7).bottomMargin = getResources().getDimensionPixelSize(R.dimen.export_wizard_content_margin_bottom);
            constraintLayout3.setLayoutParams(cVar7);
            this.C.setText(R.string.company_apps_update_now);
            this.B.setText(R.string.company_apps_title);
            this.B.getViewTreeObserver().addOnGlobalLayoutListener(new a8.s(this, 2));
            this.D.setText(R.string.back);
            if (this.M) {
                ((r8.x) a.f8516f.get(bVar3)).e(Boolean.TRUE, "pref.company_force_upgrade");
                ((r8.x) a.f8516f.get(bVar3)).e("guide", "pref.company_force_upgrade_resume_from");
                a.Q0(true);
            } else if (!a.O0(this.f5261z)) {
                this.D.setVisibility(0);
                this.D.setText(R.string.button_skip);
            }
            COUITextView cOUITextView3 = (COUITextView) findViewById(R.id.company_apps_version_text);
            COUITextView cOUITextView4 = (COUITextView) findViewById(R.id.company_apps_version_build_time_text);
            COUITextView cOUITextView5 = (COUITextView) findViewById(R.id.company_apps_img_size_text);
            COUITextView cOUITextView6 = (COUITextView) findViewById(R.id.company_apps_update_desc_text);
            v((COUITextView) findViewById(R.id.company_apps_statement_text1));
            ((COUICheckBox) findViewById(R.id.company_apps_statement_cb)).setOnStateChangeListener(new n1.d(i10, this));
            r8.r rVarB = s.b();
            cOUITextView3.setText(rVarB.f8619n);
            cOUITextView4.setText(new SimpleDateFormat("yyyy/MM/dd").format(new Date(rVarB.f8616k)));
            cOUITextView5.setText(Formatter.formatFileSize(this.f5261z, Long.parseLong(rVarB.f8611e)));
            cOUITextView6.setText(rVarB.j);
            Intent intent3 = new Intent("com.oplus.cota.START_SERVICE");
            intent3.putExtra("removeProvisionedMsg", true);
            D(intent3);
            if (a.G0(this.f5261z, this.D, this.C) && this.D.getVisibility() == 0 && this.C.getVisibility() == 0) {
                this.D.setWidth(getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width));
                this.C.setWidth(getResources().getDimensionPixelSize(R.dimen.export_wizard_single_button_max_width));
                androidx.constraintlayout.widget.c cVar8 = (androidx.constraintlayout.widget.c) this.C.getLayoutParams();
                cVar8.bottomToTop = R.id.btn_guide_left;
                cVar8.startToStart = 0;
                ((ViewGroup.MarginLayoutParams) cVar8).bottomMargin = getResources().getDimensionPixelSize(R.dimen.export_bottom_button_margin_bottom);
                this.C.setLayoutParams(cVar8);
                androidx.constraintlayout.widget.c cVar9 = (androidx.constraintlayout.widget.c) this.D.getLayoutParams();
                cVar9.endToEnd = 0;
                cVar9.setMarginEnd(0);
                this.D.setLayoutParams(cVar9);
                if (a.O0(this.f5261z)) {
                    return;
                }
                ConstraintLayout constraintLayout4 = (ConstraintLayout) findViewById(R.id.bottom_button_layout);
                androidx.constraintlayout.widget.c cVar10 = (androidx.constraintlayout.widget.c) constraintLayout4.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) cVar10).bottomMargin -= getResources().getDimensionPixelSize(R.dimen.company_button_two_line_margin_height);
                constraintLayout4.setLayoutParams(cVar10);
                return;
            }
            return;
        }
        getWindow().setBackgroundDrawable(pa.e.n(this, R.drawable.bootreg_page_background_color));
        a.m0(getWindow());
        getWindow().setStatusBarColor(x1.j.d(this.f5261z, R.attr.couiColorBackgroundWithCard));
        setContentView(R.layout.company_layout_wizard);
        findViewById(R.id.company_content).setVisibility(0);
        this.J = (COUIButton) findViewById(R.id.company_apps_update);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.company_apps_button);
        androidx.constraintlayout.widget.c cVar11 = (a.N0() || a.B0(this.f5261z) || linearLayout == null) ? null : (androidx.constraintlayout.widget.c) linearLayout.getLayoutParams();
        this.J.setOnClickListener(this);
        COUITextView cOUITextView7 = (COUITextView) findViewById(R.id.company_apps_title);
        cOUITextView7.getViewTreeObserver().addOnGlobalLayoutListener(new a8.a0(cOUITextView7, 2));
        COUIButton cOUIButton3 = (COUIButton) findViewById(R.id.company_apps_back_btn);
        cOUIButton3.setOnClickListener(this);
        cOUIButton3.setText(R.string.button_skip);
        COUIToolbar cOUIToolbar2 = (COUIToolbar) findViewById(R.id.toolbar);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) cOUIToolbar2.getLayoutParams();
        layoutParams2.topMargin = a.b0(this.f5261z);
        cOUIToolbar2.setLayoutParams(layoutParams2);
        cOUIToolbar2.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: a8.p

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ GuideActivity f163b;

            {
                this.f163b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GuideActivity guideActivity = this.f163b;
                switch (i10) {
                    case 0:
                        int i14 = GuideActivity.f5255g0;
                        guideActivity.z();
                        break;
                    default:
                        int i15 = GuideActivity.f5255g0;
                        guideActivity.getClass();
                        r8.a.Q0(false);
                        guideActivity.z();
                        break;
                }
            }
        });
        if (this.M) {
            if (a.O0(this.f5261z)) {
                cOUIToolbar2.setVisibility(4);
            }
            ((r8.x) a.f8516f.get(bVar3)).e(Boolean.TRUE, "pref.company_force_upgrade");
            ((r8.x) a.f8516f.get(bVar3)).e("guide", "pref.company_force_upgrade_resume_from");
            a.Q0(true);
            if (a.N0() || a.B0(this.f5261z)) {
                if (this.J.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) this.J.getLayoutParams()).weight = 0.0f;
                }
                this.J.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.dimen_296dp);
            } else if (cVar11 != null) {
                cVar11.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
                cVar11.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
            }
        } else if (a.O0(this.f5261z)) {
            cOUIToolbar2.setVisibility(4);
            if (a.B0(this.f5261z) || a.N0()) {
                if (this.J.getLayoutParams() instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) this.J.getLayoutParams()).weight = 0.0f;
                }
                this.J.getLayoutParams().width = getResources().getDimensionPixelSize(R.dimen.wizard_single_btn_width);
            } else if (cVar11 != null) {
                cVar11.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
                cVar11.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dimen_32dp));
            }
        } else {
            cOUIButton3.setVisibility(0);
        }
        COUITextView cOUITextView8 = (COUITextView) findViewById(R.id.company_apps_version_text);
        COUITextView cOUITextView9 = (COUITextView) findViewById(R.id.company_apps_version_build_time_text);
        COUITextView cOUITextView10 = (COUITextView) findViewById(R.id.company_apps_img_size_text);
        COUITextView cOUITextView11 = (COUITextView) findViewById(R.id.company_apps_update_desc_text);
        v((COUITextView) findViewById(R.id.company_apps_statement_text1));
        ((COUICheckBox) findViewById(R.id.company_apps_statement_cb)).setOnStateChangeListener(new n1.c(i10, this));
        r8.r rVarB2 = s.b();
        cOUITextView8.setText(rVarB2.f8619n);
        cOUITextView9.setText(new SimpleDateFormat("yyyy/MM/dd").format(new Date(rVarB2.f8616k)));
        cOUITextView10.setText(Formatter.formatFileSize(this.f5261z, Long.parseLong(rVarB2.f8611e)));
        if (getResources().getConfiguration().fontScale > 1.0f) {
            LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.company_apps_statement_ll);
            androidx.constraintlayout.widget.c cVar12 = (androidx.constraintlayout.widget.c) linearLayout2.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) cVar12).bottomMargin = getResources().getDimensionPixelSize(R.dimen.dimen_10dp);
            linearLayout2.setLayoutParams(cVar12);
        }
        cOUITextView11.setText(rVarB2.j);
        Intent intent4 = new Intent("com.oplus.cota.START_SERVICE");
        intent4.putExtra("removeProvisionedMsg", true);
        D(intent4);
        EffectiveAnimationView effectiveAnimationView2 = (EffectiveAnimationView) findViewById(R.id.icon);
        if (a.O0(this.f5261z)) {
            findViewById(R.id.progressBarBackground).setVisibility(4);
            effectiveAnimationView2.setAnimation(0);
            effectiveAnimationView2.setImageResource(R.drawable.icon_carrier);
            return;
        }
        o oVar2 = new o(this);
        this.Q = oVar2;
        if (bundle != null) {
            oVar2.f10179e = Boolean.TRUE;
            View viewFindViewById2 = findViewById(R.id.progressBar);
            if (viewFindViewById2 != null) {
                oVar2.f10185l = viewFindViewById2;
            }
            this.Q.e();
            effectiveAnimationView2.e();
            return;
        }
        if (effectiveAnimationView2 != null) {
            oVar2.f10183i = effectiveAnimationView2;
        }
        oVar2.j = cOUITextView7;
        View viewFindViewById3 = findViewById(R.id.company_content);
        if (viewFindViewById3 != null) {
            oVar2.f10184k = viewFindViewById3;
        }
        o oVar3 = this.Q;
        View viewFindViewById4 = findViewById(R.id.progressBar);
        if (viewFindViewById4 != null) {
            oVar3.f10185l = viewFindViewById4;
        } else {
            oVar3.getClass();
        }
        o oVar4 = this.Q;
        if (linearLayout != null) {
            oVar4.f10186m = linearLayout;
        } else {
            oVar4.getClass();
        }
        this.Q.e();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        g0.a("GuideActivity", "----------------onDestroy");
        t.b().d = false;
        p0 p0Var = this.Z;
        if (p0Var != null) {
            androidx.appcompat.app.f0 f0Var = p0Var.f8597g;
            if (f0Var != null) {
                p0Var.f8593b.unregisterReceiver(f0Var);
                p0Var.f8597g = null;
            }
            this.Z.f8596f = null;
        }
        c cVar = this.f5256a0;
        if (cVar != null) {
            cVar.f5638b = null;
            androidx.appcompat.app.f0 f0Var2 = (androidx.appcompat.app.f0) cVar.f5641f;
            FragmentActivity fragmentActivity = (FragmentActivity) cVar.f5639c;
            if (f0Var2 != null) {
                fragmentActivity.unregisterReceiver(f0Var2);
                cVar.f5641f = null;
            }
            if (((n0.a) cVar.f5640e) != null) {
                fragmentActivity.getContentResolver().unregisterContentObserver((n0.a) cVar.f5640e);
                cVar.f5640e = null;
            }
        }
        if (this.f5259e0 != null) {
            Object obj = i0.f8561b;
            i0 i0VarK = a.K();
            r rVar = this.f5259e0;
            i0VarK.getClass();
            i.e(rVar, "observer");
            i0VarK.f8562a.remove(rVar);
        }
        c0 c0Var = this.d0;
        if (c0Var != null) {
            c0Var.removeCallbacksAndMessages(null);
        }
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        f8.c cVar = (f8.c) bundle.getSerializable("guide_dialog_type", f8.c.class);
        if (cVar != null) {
            int iOrdinal = cVar.ordinal();
            if (iOrdinal == 0) {
                GuideActivity guideActivity = this.f5261z;
                this.P = f8.c.f5728a;
                q.b().c(guideActivity, 8, false, new j(3), new x(this, guideActivity, 0));
            } else {
                if (iOrdinal == 1) {
                    C(this.f5261z, z7.e.k().m(2).b(this.f5261z));
                    return;
                }
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        return;
                    }
                    B(this.f5261z);
                } else {
                    GuideActivity guideActivity2 = this.f5261z;
                    this.P = f8.c.f5730c;
                    q.b().c(guideActivity2, 10, false, null, null);
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        g0.a("GuideActivity", "onResume");
        super.onResume();
        this.L = false;
        if (this.K != null && this.C != null) {
            int i7 = 0;
            for (int i10 = 0; i10 < this.K.size(); i10++) {
                if (!((f8.d) this.K.get(i10)).f5748s) {
                    i7++;
                }
            }
            if (i7 == this.K.size()) {
                this.C.setEnabled(false);
            }
        }
        if (a.A0()) {
            t.b().d = true;
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        f8.c cVar = this.P;
        if (cVar != null) {
            bundle.putSerializable("guide_dialog_type", cVar);
        }
        if (a.z0()) {
            bundle.putBoolean("is_need_transition", false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (a.A0()) {
            t.b().d = false;
        }
        g0.a("GuideActivity", "----------------onStop");
    }

    public final void v(COUITextView cOUITextView) {
        String string = getString((SystemProperties.getInt("ro.product.first_api_level", 0) >= 37 || "OPPO".equalsIgnoreCase(SystemProperties.get("ro.oplus.version.display_entity", ""))) ? R.string.company_apps_statement_title_new : R.string.company_apps_statement_text2);
        String string2 = getString(R.string.company_apps_statement_text1, string);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        int color = getResources().getColor(R.color.coui_color_primary_text_blue);
        b0 b0Var = new b0(0, this);
        l0 l0Var = new l0();
        l0Var.f8574a = color;
        l0Var.f8575b = b0Var;
        spannableStringBuilder.setSpan(l0Var, string2.indexOf(string), string.length() + string2.indexOf(string), 18);
        cOUITextView.setMovementMethod(LinkMovementMethod.getInstance());
        cOUITextView.setText(spannableStringBuilder);
    }

    public final void w() {
        g0.a("GuideActivity", "recreate activity.");
        if (a.g0()) {
            z7.e.k().f11098k = 1;
        }
        recreate();
    }

    public final void x() {
        f8.e eVarM = z7.e.k().m(2);
        ArrayList arrayListA = eVarM.a(this.f5261z);
        ArrayList arrayListC = eVarM.c(this.f5261z);
        String str = (String) ((r8.x) a.f8516f.get(b.TYPE_APP_ICON)).a("", "apk_icon_download_failure_list");
        if (!arrayListA.isEmpty()) {
            for (int i7 = 0; i7 < arrayListA.size(); i7++) {
                a.k1(this.f5261z, ((f8.d) arrayListA.get(i7)).f5736f);
            }
        }
        if (arrayListC.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < arrayListC.size(); i10++) {
            f8.d dVar = (f8.d) arrayListC.get(i10);
            if (str.contains(dVar.f5736f)) {
                g0.a("GuideActivity", "Icon download for " + dVar.f5736f + " failed,ignore it");
            } else {
                a.k1(this.f5261z, dVar.f5736f);
            }
        }
    }

    public final void y(int i7, Object obj) {
        g0.a("GuideActivity", "sendMessage:type=" + i7 + ",obj=" + obj);
        if (this.d0.hasMessages(i7)) {
            this.d0.removeMessages(i7);
        }
        Message messageObtainMessage = this.d0.obtainMessage(i7);
        messageObtainMessage.obj = obj;
        this.d0.sendMessage(messageObtainMessage);
    }

    public final void z() {
        g0.a("GuideActivity", "set Back result");
        if (a.z0() && this.R) {
            g0.a("GuideActivity", "set Back result company");
            finishAfterTransition();
        } else {
            setResult(0, this.G);
            finish();
        }
    }
}
