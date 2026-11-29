package com.oplus.otaui.activity;

import a2.a0;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.v;
import androidx.view.e;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.customer.feedback.sdk.model.RequestData;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.mcssdk.mode.Message;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.R;
import com.oplus.otaui.web.js.d;
import dc.a;
import ic.f;
import ic.i;
import jd.b;
import jd.o;
import n8.g;
import n8.h;
import n8.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class DescriptionActivity extends BaseActivity implements d {
    public static final /* synthetic */ int U = 0;
    public int G;
    public DescriptionActivity H;
    public COUIToolbar I;
    public AppBarLayout J;
    public WebView K;
    public View L;
    public View M;
    public View N;
    public String O;
    public int P;
    public ScreenUtil$ScreenType Q;
    public long R = 0;
    public boolean S = false;
    public boolean T;

    @Override // com.oplus.otaui.web.js.d
    public final boolean B() {
        return false;
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject L(JSONObject jSONObject) {
        return null;
    }

    @Override // com.oplus.otaui.web.js.d
    public final void P() {
        l.c("DescriptionActivity", "showNoWifi");
        s0();
    }

    @Override // com.oplus.otaui.activity.BaseActivity, com.oplus.otaui.web.js.d
    public final void S() {
        l.c("DescriptionActivity", "hideNavBar()");
        super.S();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void U() {
        l.c("DescriptionActivity", "showWebView");
        this.N.setVisibility(8);
        this.K.setVisibility(0);
        this.M.setVisibility(8);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void V() {
        l.c("DescriptionActivity", "setFullScreen()");
        this.S = true;
        q0();
        WindowInsetsController insetsController = getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
            insetsController.setSystemBarsBehavior(2);
        }
        this.J.setVisibility(8);
        this.L.setPaddingRelative(0, 0, 0, 0);
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject a() {
        String str;
        String strI;
        String str2;
        OTAApplication oTAApplicationB = OTAApplication.b();
        JSONObject jSONObject = new JSONObject();
        String strI2 = f.v().i("old_timestampH5");
        String strI3 = f.v().i("old_first_title");
        String strZ = h.z();
        String strP = h.p();
        String strY = h.y();
        int iD0 = g.D0();
        String strM0 = g.m0();
        String strQ0 = g.A1(oTAApplicationB) ? g.q0(oTAApplicationB) : g.p0(oTAApplicationB);
        if (com.oplus.ota.shelf.g.r()) {
            str = "DescriptionActivity";
            strI = f.v().i("new_version_type");
            if (strI.isEmpty()) {
                g.L2(oTAApplicationB);
                strI = f.v().i("new_version_type");
            }
        } else {
            str = "DescriptionActivity";
            strI = f.v().i("old_versionTypeH5");
        }
        String str3 = SystemProperties.get("persist.sys.oplus.ota_ver_display", g.a());
        try {
            jSONObject.put(Message.TYPE, 0);
            jSONObject.put("curVersion", h.x());
            jSONObject.put("size", "");
            jSONObject.put("curOSVersion", strM0);
            jSONObject.put("OplusOSVersion", g.k0());
            jSONObject.put("androidVersion", g.z0());
            jSONObject.put("versionType", strI);
            jSONObject.put("versionTime", strI2);
            jSONObject.put(Message.MESSAGE, strI3);
            jSONObject.put("language", g.b0(this.H));
            jSONObject.put("newLanguage", g.h0());
            jSONObject.put(RequestData.TYPE_BRAND, h.c());
            jSONObject.put("darkMode", g.W0(this.H));
            jSONObject.put("otaVersion", strQ0);
            jSONObject.put("romVersion", str3);
            jSONObject.put("model", strZ);
            jSONObject.put("mode", iD0);
            jSONObject.put("nvCarrier", strP);
            jSONObject.put("infVersion", "1");
            jSONObject.put("pipelineKey", strY);
            String strI4 = f.v().i("video");
            String strI5 = f.v().i("poster");
            jSONObject.put("recordLink", strI4);
            jSONObject.put("poster", strI5);
            jSONObject.put("smallestWidth", this.P);
            jSONObject.put("screenType", this.Q.toString());
            jSONObject.put("apiVersion", 7);
            jSONObject.put("isRTL", g.w1(this.H));
            jSONObject.put("cotaVersion", f.v().j("app_show_cota_version", ""));
            jSONObject.put("bigVersion", g.Q0(this.H));
            jSONObject.put("maskOtaVersion", i.v().j("mask_ota_version", h.x()));
            if (com.oplus.ota.shelf.g.r()) {
                String strF = com.oplus.ota.shelf.g.f();
                JSONArray jSONArray = new JSONArray(i.v().j("sota_update_list", ""));
                jSONObject.put("deviceId", h.m(this.H));
                jSONObject.put("sotaProtocolVersion", "2");
                jSONObject.put("sotaVersion", strF);
                jSONObject.put("sota", jSONArray);
                jSONObject.put("osType", h.i());
            }
            str2 = str;
        } catch (JSONException e3) {
            str2 = str;
            a.t(e3, new StringBuilder("JSONException : "), str2);
        }
        l.c(str2, "DescriptionActivity json string = " + jSONObject.toString());
        return jSONObject;
    }

    @Override // com.oplus.otaui.web.js.d
    public final boolean d() {
        return false;
    }

    @Override // com.oplus.otaui.activity.BaseActivity, com.oplus.otaui.web.js.d
    public final void d0() {
        l.c("DescriptionActivity", "showNavBar()");
        super.d0();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void j() {
        l.c("DescriptionActivity", "exitFullScreen()");
        this.S = false;
        p0();
        new Handler().postDelayed(new o(this, 1), 10L);
        int i9 = Settings.Global.getInt(getContentResolver(), "oplus_system_folding_mode", -1);
        boolean zL = h.L(this);
        if (h.J() || i9 == -1 || !zL) {
            return;
        }
        r0();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void k(int i9, String str) {
        if (this.H != null) {
            a.m(i9, "showToast: duration is ", "DescriptionActivity");
            Toast.makeText(this.H, str, 0).show();
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity
    public final boolean o0() {
        return this.S;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i9 = Settings.Global.getInt(getContentResolver(), "oplus_system_folding_mode", -1);
        boolean zL = h.L(this);
        boolean zJ = h.J();
        boolean z10 = this.F;
        boolean zO = h.O();
        l.c("DescriptionActivity", "onConfigurationChanged, isFlip:" + zJ + ", folderState:" + i9 + ", isFoldedChange:" + z10 + ", isFolded:" + zL + ", isTableDevice:" + zO);
        if (zJ) {
            l.c("DescriptionActivity", "flip device, do not answer onConfigurationChanged");
            return;
        }
        if (i9 == -1 && !zO) {
            l.c("DescriptionActivity", "device is not foldable, do not answer onConfigurationChanged");
        } else if (z10 || i9 == 1 || zO) {
            r0();
        } else {
            l.c("DescriptionActivity", "no foldedChange, do not answer onConfigurationChanged");
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        l.c("DescriptionActivity", "onCreate()");
        super.onCreate(bundle);
        setContentView(R.layout.description_activity);
        this.H = this;
        this.P = e9.a.E(this);
        this.Q = e9.a.C(this.H);
        e9.a.c0(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.toolbar);
        this.I = cOUIToolbar;
        cOUIToolbar.setTitle(R.string.version_detail);
        this.I.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
        m0(this.I);
        this.I.setNavigationIcon(R.drawable.coui_back_arrow);
        this.I.setNavigationOnClickListener(new a0(this, 13));
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.colorAppBarLayout);
        this.J = appBarLayout;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.J.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        this.L = findViewById(R.id.content_place);
        this.J.post(new o(this, 0));
        WebView webView = (WebView) findViewById(R.id.webview);
        this.K = webView;
        webView.setVisibility(8);
        this.K.setVerticalScrollBarEnabled(false);
        WebSettings settings = this.K.getSettings();
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setJavaScriptEnabled(true);
        settings.setAllowContentAccess(false);
        this.K.setWebViewClient(new jd.a(this));
        sd.d dVar = new sd.d();
        WebView webView2 = this.K;
        dVar.f13070a = webView2;
        webView2.setWebChromeClient(dVar.f13077j);
        dVar.f13072e = this;
        H5ThemeHelper.initTheme(this.K, false);
        this.N = findViewById(R.id.progress_bar);
        this.M = findViewById(R.id.no_network_layout);
        if (com.oplus.ota.shelf.g.r()) {
            this.O = f.f9938f.i("shelf_main_ui_url");
        } else {
            this.O = f.f9938f.i("old_description");
        }
        if (this.O.startsWith("http:")) {
            l.c("DescriptionActivity", "replace to https");
            this.O = this.O.replace("http:", "https:");
        }
        l.c("DescriptionActivity", "mVersionDescription = " + this.O);
        if (TextUtils.isEmpty(this.O)) {
            finish();
        } else {
            new b(this, this.H, 1).execute(new Integer[0]);
        }
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new v(this, 2));
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        l.c("DescriptionActivity", "onDestroy()");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        l.c("DescriptionActivity", "onPause()");
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        l.c("DescriptionActivity", "onResume()");
        this.R = System.currentTimeMillis();
        DescriptionActivity descriptionActivity = this.H;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("ota_status", String.valueOf(f.f9938f.e(-1, "update_state")));
        arrayMap.put("test_mode", String.valueOf(g.D0()));
        a.d(arrayMap, new StringBuilder("report enter description page: "), "DcsUtil", "2002").onCommon(descriptionActivity, "ota_report", "enter_description_page", arrayMap);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        l.c("DescriptionActivity", "onStop()");
        super.onStop();
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.R) / 1000;
        DescriptionActivity descriptionActivity = this.H;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("stay_time", String.valueOf(jCurrentTimeMillis));
        arrayMap.put("test_mode", String.valueOf(g.D0()));
        arrayMap.put("ota_status", String.valueOf(f.f9938f.e(-1, "update_state")));
        a.d(arrayMap, new StringBuilder("report quit description page: "), "DcsUtil", "2002").onCommon(descriptionActivity, "ota_report", "quit_description_page", arrayMap);
    }

    public final void r0() {
        int iE = e9.a.E(this);
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(this);
        StringBuilder sb2 = new StringBuilder("oldSmallestScreenWidthDp = ");
        e.A(sb2, this.P, ", newSmallestScreenWidthDp = ", iE, ",oldScreenType = ");
        sb2.append(this.Q);
        sb2.append(",newScreenType = ");
        sb2.append(screenUtil$ScreenTypeC);
        l.c("DescriptionActivity", sb2.toString());
        if (this.P == iE && this.Q == screenUtil$ScreenTypeC) {
            return;
        }
        this.P = iE;
        this.Q = screenUtil$ScreenTypeC;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("smallestWidth", this.P);
            jSONObject.put("screenType", this.Q.toString());
        } catch (JSONException e3) {
            a.t(e3, new StringBuilder(" JSONException : "), "DescriptionActivity");
        }
        l.c("DescriptionActivity", "FragmentBusy setScreen json string = " + jSONObject.toString());
        this.F = false;
        this.K.evaluateJavascript("javascript:setScreen(" + jSONObject + ")", new jd.f(4));
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject s() {
        l.c("DescriptionActivity", "getNetStatus()");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("netStatus", n8.i.b(this.H));
        } catch (JSONException e3) {
            a.t(e3, new StringBuilder(" JSONException : "), "DescriptionActivity");
        }
        return jSONObject;
    }

    public final void s0() {
        this.N.setVisibility(8);
        this.K.setVisibility(8);
        this.M.setVisibility(0);
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject u() {
        JSONObject jSONObject = new JSONObject();
        String str = SystemProperties.get("persist.sys.oplus.ota_ver_display", g.a());
        try {
            jSONObject.put(Message.TYPE, 0);
            jSONObject.put("androidVersion", g.z0());
            String strP0 = g.p0(this.H);
            if (g.A1(this.H)) {
                strP0 = g.q0(this.H);
            }
            jSONObject.put("curVersion", strP0);
            jSONObject.put("curOSVersion", g.m0());
            jSONObject.put("OplusOSVersion", g.k0());
            jSONObject.put("romVersion", str);
            jSONObject.put("language", g.b0(this.H));
            jSONObject.put("newLanguage", g.h0());
            jSONObject.put(RequestData.TYPE_BRAND, h.c());
            jSONObject.put("darkMode", g.W0(this.H));
            jSONObject.put("model", h.z());
            jSONObject.put("mode", g.D0());
            jSONObject.put("nvCarrier", h.p());
            jSONObject.put("pipelineKey", h.y());
            jSONObject.put("smallestWidth", this.P);
            jSONObject.put("screenType", this.Q.toString());
            jSONObject.put("apiVersion", 7);
            jSONObject.put("isRTL", g.w1(this.H));
            jSONObject.put("cotaVersion", f.v().j("app_show_cota_version", ""));
            jSONObject.put("bigVersion", g.Q0(this.H));
            jSONObject.put("maskOtaVersion", i.v().j("mask_ota_version", h.x()));
            if (com.oplus.ota.shelf.g.r()) {
                String strF = com.oplus.ota.shelf.g.f();
                JSONArray jSONArray = new JSONArray(i.v().j("sota_update_list", ""));
                String strI = f.v().i("new_version_type");
                if (strI.isEmpty()) {
                    g.L2(this.H);
                    strI = f.v().i("new_version_type");
                }
                jSONObject.put("versionType", strI);
                jSONObject.put("deviceId", h.m(this.H));
                jSONObject.put("sotaProtocolVersion", "2");
                jSONObject.put("sotaVersion", strF);
                jSONObject.put("sota", jSONArray);
                jSONObject.put("osType", h.i());
            }
        } catch (JSONException e3) {
            a.t(e3, new StringBuilder(" JSONException : "), "DescriptionActivity");
        }
        return jSONObject;
    }
}
