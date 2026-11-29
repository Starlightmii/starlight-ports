package com.oplus.otaui.activity;

import a2.a0;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.f;
import androidx.emoji2.text.k;
import androidx.view.b;
import com.allawn.cryptography.Session;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.ota.R;
import com.oplus.otaui.web.js.d;
import dd.a;
import hd.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import jd.n;
import n8.g;
import n8.h;
import n8.i;
import n8.l;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;
import r.c;
import w1.e;

/* JADX INFO: loaded from: classes2.dex */
public class ContributorsListActivity extends BaseActivity implements d {
    public static final /* synthetic */ int V = 0;
    public ContributorsListActivity G;
    public sd.d H;
    public COUIToolbar I;
    public COUIToolbar J;
    public View K;
    public COUIHorizontalProgressBar L;
    public f M;
    public AppBarLayout N;
    public RelativeLayout O;
    public String R;
    public int S;
    public TextView P = null;
    public EffectiveAnimationView Q = null;
    public long T = 0;
    public int U = 0;

    @Override // com.oplus.otaui.web.js.d
    public final void G() {
        finish();
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject L(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                ArrayList arrayList = a.f8590a;
                Session sessionA = id.a.a();
                try {
                    String strT = a.t(strOptString, sessionA);
                    id.a.i(sessionA);
                    jSONObject2.put(next, strT);
                } catch (Throwable th) {
                    id.a.i(sessionA);
                    throw th;
                }
            } catch (Exception e3) {
                l.c("ContributorsListActivity", e3.getMessage());
            }
        }
        return jSONObject2;
    }

    @Override // com.oplus.otaui.web.js.d
    public final void Y(String str) {
        dc.a.p("log from webview: ", str, "ContributorsListActivity");
    }

    @Override // com.oplus.otaui.web.js.d
    public final void Z(String str, String str2, String str3) {
        e eVar = new e(this.G, 2131820873);
        eVar.t(str);
        eVar.r(true, b3.d.f2616a);
        n nVar = new n(this, 0);
        androidx.appcompat.app.e eVar2 = (androidx.appcompat.app.e) eVar.f477b;
        eVar2.f408l = str2;
        eVar2.f409m = nVar;
        eVar.D = true;
        eVar.f(str3, new m(4));
        eVar.a().show();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void c0(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // com.oplus.otaui.web.js.d
    public final boolean d() {
        return i.c(this.G);
    }

    @Override // android.app.Activity
    public final void finish() {
        boolean zContains;
        sd.d dVar = this.H;
        if (TextUtils.isEmpty(dVar.f13071b)) {
            zContains = false;
        } else {
            WebView webView = dVar.f13070a;
            String url = webView != null ? webView.getUrl() : "";
            zContains = (url != null ? url : "").contains("from=h5");
        }
        if (!zContains) {
            super.finish();
        } else {
            l.c("ContributorsListActivity", "onOptionsItemSelected: action back");
            this.H.a("javascript:history.go(-1)");
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void h(boolean z10) {
        if (!z10) {
            this.M.removeMessages(1);
            this.L.setProgress(100, true);
            this.L.postDelayed(new b(this, 23), 100L);
        } else if (isFinishing()) {
            l.c("ContributorsListActivity", "activity is finishing...");
        } else {
            this.M.sendEmptyMessage(1);
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void l(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("clickAction");
        strOptString.getClass();
        if (strOptString.equals("hidetoolbar")) {
            this.K.setVisibility(8);
        } else if (strOptString.equals("showtoolbar")) {
            this.K.setVisibility(0);
        } else {
            l.i("ContributorsListActivity", "onClickButtonFromH5 action error".concat(strOptString));
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void o(String str, String str2, String str3) {
        e eVar = new e(this.G, 2131820878);
        eVar.C(str);
        eVar.t(str2);
        eVar.r(true, b3.d.f2616a);
        ((androidx.appcompat.app.e) eVar.f477b).f410n = false;
        eVar.f(str3, new n(this, 1));
        eVar.a().show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        t0();
        int measuredHeight = this.N.getMeasuredHeight();
        ContributorsListActivity contributorsListActivity = this.G;
        int iE = g.E(contributorsListActivity, g.e0(contributorsListActivity));
        RelativeLayout relativeLayout = this.O;
        relativeLayout.setPadding(relativeLayout.getPaddingLeft(), measuredHeight, this.O.getPaddingRight(), iE);
        this.O.requestLayout();
        u0();
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.contributors_activity);
        this.G = this;
        f fVar = new f(Looper.getMainLooper());
        fVar.f424b = new WeakReference(this);
        this.M = fVar;
        this.R = hd.b.f9626b;
        this.S = e9.a.D(this.G);
        h.L(this.G);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.ver_toolbar);
        this.I = cOUIToolbar;
        cOUIToolbar.setBackgroundColor(a8.e.v(R.color.new_background_color, this.G));
        this.I.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
        this.I.setNavigationIcon(R.drawable.coui_back_arrow);
        this.I.setNavigationOnClickListener(new a0(this, 12));
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.loading_toolbar_container);
        ContextThemeWrapper contextThemeWrapperR0 = r0();
        COUIToolbar cOUIToolbar2 = new COUIToolbar(contextThemeWrapperR0);
        cOUIToolbar2.setForceDarkAllowed(false);
        cOUIToolbar2.setNavigationIcon(c.b(contextThemeWrapperR0, R.drawable.logo_contributors_exit));
        frameLayout.addView(cOUIToolbar2, new FrameLayout.LayoutParams(-1, -2));
        this.J = cOUIToolbar2;
        cOUIToolbar2.setNavigationOnClickListener(new c2.b(this, 2));
        this.K = findViewById(R.id.linear_top_loading_area);
        this.L = (COUIHorizontalProgressBar) findViewById(R.id.h5_loading_progress);
        sd.d dVar = new sd.d(this);
        this.H = dVar;
        dVar.f13070a.getSettings().setMediaPlaybackRequiresUserGesture(true);
        dVar.f13070a.setForceDarkAllowed(false);
        if (!g.W0(this.G)) {
            this.H.f13070a.setBackgroundColor(-16777216);
        }
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.ver_oplusAppBarLayout);
        this.N = appBarLayout;
        appBarLayout.setVisibility(8);
        ImageView imageViewC0 = g.C0(this);
        this.N.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.root);
        this.O = relativeLayout;
        relativeLayout.setBackgroundColor(-16777216);
        u0();
        this.O.post(new db.d(this, 15));
        TextView textView = (TextView) findViewById(R.id.info_nowifi);
        this.P = textView;
        textView.setVisibility(8);
        EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) findViewById(R.id.img);
        this.Q = effectiveAnimationView;
        effectiveAnimationView.setVisibility(8);
        if (i.c(this.G)) {
            h(true);
        } else {
            s0(getString(R.string.no_network_connect_str));
        }
        this.H.d = new w9.a(this);
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        l.c("ContributorsListActivity", "onDestroy().");
        h(false);
        this.M.removeMessages(1);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        l.c("ContributorsListActivity", "onOptionsItemSelected: ");
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        l.c("ContributorsListActivity", "onPause().");
        super.onPause();
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.T) / 1000;
        ContributorsListActivity contributorsListActivity = this.G;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("stay_time", String.valueOf(jCurrentTimeMillis));
        arrayMap.put("test_mode", String.valueOf(g.D0()));
        arrayMap.put("ota_status", String.valueOf(ic.f.f9938f.e(-1, "update_state")));
        dc.a.d(arrayMap, new StringBuilder("report quit contributor page: "), "DcsUtil", "2002").onCommon(contributorsListActivity, "ota_report", "quit_contributor_page", arrayMap);
        if (isFinishing()) {
            l.c("ContributorsListActivity", "onPause() finishing.");
            getWindow().setStatusBarColor(0);
            sd.d dVar = this.H;
            if (dVar != null) {
                dVar.b();
                h(false);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        l.c("ContributorsListActivity", "onResume().");
        this.T = System.currentTimeMillis();
        ContributorsListActivity contributorsListActivity = this.G;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("ota_status", String.valueOf(ic.f.f9938f.e(-1, "update_state")));
        arrayMap.put("test_mode", String.valueOf(g.D0()));
        dc.a.d(arrayMap, new StringBuilder("report enter contributor page: "), "DcsUtil", "2002").onCommon(contributorsListActivity, "ota_report", "enter_contributor_page", arrayMap);
        Window window = getWindow();
        window.getDecorView().setSystemUiVisibility(Segment.SHARE_MINIMUM);
        window.setNavigationBarColor(-16777216);
        if (i.c(this.G)) {
            window.setStatusBarColor(getResources().getColor(R.color.contributors_background_color_black));
        } else if (g.W0(this.G)) {
            this.O.setBackgroundColor(getResources().getColor(R.color.contributors_background_color_black));
            window.setStatusBarColor(getResources().getColor(R.color.contributors_background_color_black));
        } else {
            window.setStatusBarColor(getResources().getColor(R.color.contributors_background_color));
            window.setNavigationBarColor(getResources().getColor(R.color.contributors_background_color));
            this.O.setBackgroundColor(getResources().getColor(R.color.contributors_background_color));
            e9.a.c0(this);
        }
        COUIToolbar cOUIToolbar = this.J;
        if (cOUIToolbar == null) {
            return;
        }
        cOUIToolbar.setNavigationIcon(c.b(r0(), R.drawable.logo_contributors_exit));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        l.c("ContributorsListActivity", "onStop().");
        getWindow().setNavigationBarColor(0);
    }

    public final ContextThemeWrapper r0() {
        if (!i.c(this.G) && !g.W0(this.G)) {
            return this;
        }
        Configuration configuration = new Configuration(getResources().getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | 32;
        return new ContextThemeWrapper(createConfigurationContext(configuration), 2131821483);
    }

    public final void s0(String str) {
        l.c("ContributorsListActivity", "no available net!!!");
        this.P.setVisibility(0);
        this.H.f13070a.setVisibility(8);
        this.P.setText(str);
        if (g.W0(this.G)) {
            l.c("ContributorsListActivity", " isDarkMode : " + g.W0(this.G) + " , set imageView alpha");
            this.Q.setAnimation(R.raw.no_connection_dark);
            this.Q.d();
        }
        this.Q.setVisibility(0);
        h(false);
        COUIToolbar cOUIToolbar = this.J;
        if (cOUIToolbar != null) {
            cOUIToolbar.setNavigationIcon(c.b(r0(), R.drawable.logo_contributors_exit));
        }
        u0();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void t(String str) {
        this.I.setTitle(str);
        this.I.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.N.setVisibility(0);
    }

    public final void t0() {
        int iD = e9.a.D(this.G);
        l.c("ContributorsListActivity", "oldSmallestScreenWidthDp = " + this.S + " ,newSmallestScreenWidthDp = " + iD);
        if (this.S != iD) {
            this.S = iD;
            if (!i.c(this.G)) {
                s0(getString(R.string.no_network_connect_str));
                return;
            }
            WebView webView = this.H.f13070a;
            if (webView != null) {
                webView.evaluateJavascript(dc.a.h(new StringBuilder("javascript:setScreen("), this.S, ")"), new jd.f(2));
            }
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject u() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("model", h.z());
            String strA = hd.f.a(this.G);
            jSONObject.put("uLang", g.b0(this.G));
            jSONObject.put("newLanguage", g.h0());
            jSONObject.put("romVersion", h.D());
            jSONObject.put("androidVersion", h.a());
            jSONObject.put("colorOSVersion", g.k0());
            jSONObject.put("smallestWidth", this.S);
            jSONObject.put("apiVersion", 1);
            jSONObject.put("isRTL", g.w1(this.G));
            l.c("ContributorsListActivity", "ContributorsListActivity json string = " + jSONObject.toString());
            jSONObject.put(Fields.IMEI_FIELD, g.v0(strA));
            jSONObject.put("otaVersion", h.x());
            jSONObject.put("phonePerformanceType", n8.a.a(this.G));
            jSONObject.put("effectEnable", g.k1(this.G));
            jSONObject.put("curOSVersion", g.r0(h.k()));
            l.h("ContributorsListActivity", "print is " + h.x(), null);
        } catch (JSONException e3) {
            l.c("ContributorsListActivity", e3.getMessage());
            l.d("ContributorsListActivity", "ContributorsListActivityContributorsListActivity JSONException.");
        }
        return jSONObject;
    }

    public final void u0() {
        View viewFindViewById = findViewById(R.id.loading_ll);
        View viewFindViewById2 = findViewById(R.id.no_connection_center_guideline);
        if (viewFindViewById == null || viewFindViewById2 == null || this.K == null) {
            return;
        }
        viewFindViewById.post(new k(this, 14, viewFindViewById, viewFindViewById2));
    }
}
