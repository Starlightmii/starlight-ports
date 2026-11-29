package com.oplus.otaui.activity;

import a2.a0;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.core.view.k0;
import androidx.core.view.t0;
import androidx.fragment.app.d0;
import androidx.view.m;
import androidx.view.n;
import androidx.window.area.c;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.ota.R;
import e9.a;
import java.util.WeakHashMap;
import jd.b;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class AgreementActivity extends BaseActivity {
    public static final /* synthetic */ int P = 0;
    public AgreementActivity G;
    public COUIToolbar H;
    public AppBarLayout I;
    public WebView J;
    public View K;
    public View L;
    public EffectiveAnimationView M;
    public String N;
    public boolean O;

    @Override // com.oplus.otaui.activity.BaseActivity
    public final boolean o0() {
        return false;
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i9 = 0;
        l.c("AgreementActivity", "onCreate()");
        super.onCreate(bundle);
        setContentView(R.layout.agreement_activity);
        this.G = this;
        this.N = getIntent().getStringExtra("agreementUrl");
        a.c0(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.toolbar);
        this.H = cOUIToolbar;
        cOUIToolbar.setTitle(R.string.recruit_agreement_title);
        this.H.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
        m0(this.H);
        this.H.setNavigationIcon(R.drawable.coui_back_arrow);
        this.H.setNavigationOnClickListener(new a0(this, 10));
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.colorAppBarLayout);
        this.I = appBarLayout;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.I.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        WebView webView = (WebView) findViewById(R.id.webview);
        this.J = webView;
        webView.setVisibility(8);
        this.J.setVerticalScrollBarEnabled(false);
        WebSettings settings = this.J.getSettings();
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setAllowContentAccess(false);
        this.J.setWebViewClient(new jd.a(this));
        H5ThemeHelper.initTheme(this.J, false);
        this.L = findViewById(R.id.progress_bar);
        this.K = findViewById(R.id.no_network_layout);
        this.M = (EffectiveAnimationView) findViewById(R.id.img);
        WebView webView2 = this.J;
        c cVar = new c(this, 9);
        WeakHashMap weakHashMap = t0.f1408a;
        k0.u(webView2, cVar);
        if (TextUtils.isEmpty(this.N)) {
            r0();
        } else {
            new b(this, this.G, i9).execute(new Integer[0]);
        }
        d0 d0Var = new d0(this);
        n nVar = this.f315g;
        nVar.f346b.add(d0Var);
        d0Var.f1661b.add(new m(nVar, d0Var));
        nVar.c();
        d0Var.c = nVar.c;
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        l.c("AgreementActivity", "onDestroy()");
        WebView webView = this.J;
        if (webView != null) {
            webView.clearCache(true);
            this.J.loadUrl("javascript:localStorage.clear();");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        l.c("AgreementActivity", "onPause()");
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        l.c("AgreementActivity", "onResume()");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        l.c("AgreementActivity", "onStop()");
        super.onStop();
    }

    public final void r0() {
        this.L.setVisibility(8);
        this.J.setVisibility(8);
        this.K.setVisibility(0);
        if (this.M != null) {
            if (g.W0(this.G)) {
                l.c("AgreementActivity", " isDarkMode : " + g.W0(this.G) + " , set imageView alpha");
                this.M.setAnimation(R.raw.no_connection_dark);
            } else {
                this.M.setAnimation(R.raw.no_connection);
            }
            this.M.d();
        }
    }
}
