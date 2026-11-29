package com.oplus.otaui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.j;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.mcssdk.mode.Message;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.os.OplusBuild;
import com.oplus.ota.R;
import com.oplus.otaui.web.js.d;
import dd.a;
import ic.f;
import jd.h0;
import n8.g;
import n8.h;
import n8.i;
import n8.l;
import okio.Segment;
import org.json.JSONException;
import org.json.JSONObject;
import qd.b;
import w1.e;

/* JADX INFO: loaded from: classes2.dex */
public class UpgradeInviteActivity extends BaseActivity implements d {
    public static final /* synthetic */ int T = 0;
    public sd.d H;
    public COUIToolbar I;
    public AppBarLayout J;
    public RelativeLayout K;
    public int L;
    public ScreenUtil$ScreenType M;
    public boolean N;
    public UpgradeInviteActivity G = null;
    public String O = null;
    public boolean P = false;
    public String Q = null;
    public final Handler R = new Handler();
    public final h0 S = new h0(this, 0);

    @Override // com.oplus.otaui.web.js.d
    public final void A() {
        this.P = true;
        int iE = f.f9938f.e(-1, "update_state");
        if (iE != 6 && iE != 12) {
            Intent intentK = g.K(this.G, new Intent("com.oplus.ota.MAIN"));
            if (intentK == null) {
                l.c("UpgradeInviteActivity", "entry ui is not exist!!");
                finish();
                return;
            }
            Intent intent = new Intent(intentK);
            intent.setFlags(603979776);
            intent.putExtra("button_click", "manualDownloadStart");
            intent.putExtra("enter_from_any", 4);
            intent.putExtra("downloadType", "upgradeInviteManualDownloadInstall");
            intent.setPackage("com.oplus.ota");
            this.G.startActivity(intent);
        } else if (g.v(this.G, "upgrade_invite_install")) {
            a.E(this.G, "upgrade_invite_install");
        }
        finish();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void U() {
        WebView webView;
        l.c("UpgradeInviteActivity", "showWebView");
        sd.d dVar = this.H;
        if (dVar == null || (webView = dVar.f13070a) == null || webView.getVisibility() == 0) {
            return;
        }
        l.c("UpgradeInviteActivity", "set webview visible");
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setFillAfter(true);
        String strH0 = g.H0(0, "backgroundColor");
        l.c("UpgradeInviteActivity", "bgColor = " + strH0);
        if (!TextUtils.isEmpty(strH0)) {
            this.K.setBackgroundColor(Color.parseColor(strH0));
        }
        this.H.f13070a.setAnimation(alphaAnimation);
        this.H.f13070a.setVisibility(0);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void W() {
        this.P = true;
        finish();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void c() {
        l.c("UpgradeInviteActivity", "jumpToMainUI");
        Intent intent = new Intent(this.G, (Class<?>) EntryActivity.class);
        intent.setFlags(32768);
        this.G.startActivity(intent);
        finish();
    }

    @Override // com.oplus.otaui.web.js.d
    public final boolean d() {
        return i.c(this.G);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void h(boolean z10) {
        if (!z10) {
            qd.f fVarD = qd.f.d();
            j jVar = (j) fVarD.f12668b;
            if (jVar != null) {
                jVar.dismiss();
                fVarD.f12668b = null;
            }
            if (((e) fVarD.f12676l) != null) {
                fVarD.f12676l = null;
            }
            Handler handler = this.R;
            if (handler != null) {
                handler.removeCallbacks(this.S);
                return;
            }
            return;
        }
        if (isFinishing()) {
            l.c("UpgradeInviteActivity", "activity is finishing...");
            Handler handler2 = this.R;
            if (handler2 != null) {
                handler2.removeCallbacks(this.S);
                return;
            }
            return;
        }
        qd.f fVarD2 = qd.f.d();
        UpgradeInviteActivity upgradeInviteActivity = this.G;
        if (((j) fVarD2.f12668b) == null) {
            fVarD2.f12668b = fVarD2.b(0, upgradeInviteActivity);
            if (((e) fVarD2.f12676l) != null) {
                l.c("OTADialogHelper", "show rotating dialog!");
                ((j) fVarD2.f12668b).show();
                ((e) fVarD2.f12676l).G();
                EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) ((j) fVarD2.f12668b).findViewById(R.id.progress);
                if (effectiveAnimationView != null) {
                    effectiveAnimationView.d();
                }
                ((j) fVarD2.f12668b).setOnDismissListener(new b(fVarD2, 4));
            }
        }
        Handler handler3 = this.R;
        if (handler3 != null) {
            handler3.postDelayed(this.S, 20000L);
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void m(String str, String str2) {
        if (!str2.equals("upgradeInviteDownloadOrInstallButton")) {
            if (str2.equals("upgradeInviteShowLaterButton")) {
                ed.a.I(this.G, "104", str);
            }
        } else {
            int iE = f.f9938f.e(-1, "update_state");
            if (iE == 6 || iE == 12) {
                ed.a.I(this.G, "102", str);
            } else {
                ed.a.I(this.G, "103", str);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i9 = Settings.Global.getInt(getContentResolver(), "oplus_system_folding_mode", -1);
        boolean zJ = h.J();
        boolean z10 = this.F;
        l.c("UpgradeInviteActivity", "onConfigurationChanged, isFlip:" + zJ + ", folderState:" + i9 + ", isFoldedChange:" + z10 + ", isTableDevice:" + this.N);
        if (zJ) {
            l.c("UpgradeInviteActivity", "flip device, do not answer onConfigurationChanged");
            return;
        }
        if (i9 == -1 && !this.N) {
            l.c("UpgradeInviteActivity", "device is not foldable, do not answer onConfigurationChanged");
            return;
        }
        if (!z10 && i9 != 1 && !this.N) {
            l.c("UpgradeInviteActivity", "no foldedChange, do not answer onConfigurationChanged");
            return;
        }
        int iE = e9.a.E(this.G);
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(this.G);
        StringBuilder sb2 = new StringBuilder("oldSmallestScreenWidthDp = ");
        androidx.view.e.A(sb2, this.L, ", newSmallestScreenWidthDp = ", iE, ",oldScreenType = ");
        sb2.append(this.M);
        sb2.append(",newScreenType = ");
        sb2.append(screenUtil$ScreenTypeC);
        sb2.append(",isTableDevice = ");
        sb2.append(this.N);
        l.c("UpgradeInviteActivity", sb2.toString());
        if (this.L == iE && this.M == screenUtil$ScreenTypeC) {
            return;
        }
        this.L = iE;
        this.M = screenUtil$ScreenTypeC;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("smallestWidth", this.L);
            jSONObject.put("screenType", this.M.toString());
            jSONObject.put("isTabletDevice", this.N);
        } catch (JSONException e3) {
            dc.a.t(e3, new StringBuilder("setScreen JSONException : "), "UpgradeInviteActivity");
        }
        l.c("UpgradeInviteActivity", "setScreen json string = " + jSONObject.toString());
        WebView webView = this.H.f13070a;
        if (webView != null) {
            webView.evaluateJavascript("javascript:setScreen(" + jSONObject + ")", new jd.f(5));
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.upgrade_invite_activity);
        this.G = this;
        setTheme(R.style.AppNoTitleLightThemeSingleInstanceWithCard);
        this.L = e9.a.E(this.G);
        this.M = e9.a.C(this.G);
        this.N = h.O();
        this.O = f.f9938f.i("upgrade_invite_h5_url");
        l.c("UpgradeInviteActivity", "url!" + this.O);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.ver_toolbar);
        this.I = cOUIToolbar;
        cOUIToolbar.setBackgroundColor(a8.e.v(R.color.new_background_color, this.G));
        this.I.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
        m0(this.I);
        o9.e eVarK0 = k0();
        if (eVarK0 != null) {
            eVarK0.d0();
        }
        getWindow().getDecorView().setSystemUiVisibility(Segment.SIZE);
        sd.d dVar = new sd.d(this);
        this.H = dVar;
        dVar.d = new a0.d(this);
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.ver_oplusAppBarLayout);
        this.J = appBarLayout;
        String stringExtra = null;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.J.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        if (i.c(this.G)) {
            o9.e eVarK1 = k0();
            if (eVarK1 != null) {
                eVarK1.x();
            }
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.root);
            this.K = relativeLayout;
            relativeLayout.post(new h0(this, 1));
            h(true);
        } else {
            r0();
        }
        Intent intent = getIntent();
        if (intent != null) {
            try {
                stringExtra = intent.getStringExtra("button_click");
                intent.getBooleanExtra("upgrade_invite_show_download", false);
            } catch (Exception unused) {
                l.c("UpgradeInviteActivity", "get button_click error!");
            }
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            if (stringExtra.equals("enter_upgrade_invite_from_notification")) {
                ed.a.I(this.G, "101", "notify_click");
                return;
            }
            if (stringExtra.equals("enter_upgrade_invite_from_notification_highlight")) {
                String str = (String) f.f9938f.l("1,3,5,7,7,7", "upgrade_download_notify_time_interval");
                int iE = f.f9938f.e(0, "show_download_notify_count_dcs");
                ArrayMap arrayMap = new ArrayMap();
                arrayMap.put("notification_type", String.valueOf(2));
                arrayMap.put("frequency", str);
                arrayMap.put("notify_cur_index", String.valueOf(iE));
                arrayMap.put("click_type", String.valueOf(6));
                ed.a.n(this.G, arrayMap);
            }
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        l.c("UpgradeInviteActivity", "onDestroy().");
        if (!this.P) {
            ed.a.I(this.G, "105", this.Q);
        }
        h(false);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        l.c("UpgradeInviteActivity", "onPause().");
        super.onPause();
        if (isFinishing()) {
            l.c("UpgradeInviteActivity", "onPause() finishing.");
            sd.d dVar = this.H;
            if (dVar != null) {
                WebView webView = dVar.f13070a;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:onBeforeCloseH5()", new i3.b(this, 1));
                }
                this.H.b();
                h(false);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        WebView webView;
        sd.d dVar = this.H;
        if (dVar != null && (webView = dVar.f13070a) != null) {
            webView.evaluateJavascript("javascript:onBeforeCloseH5()", new i3.b(this, 1));
        }
        super.onStop();
    }

    public final void r0() {
        l.c("UpgradeInviteActivity", "load upgrade invite h5 failed!!!");
        h(false);
        sd.d dVar = this.H;
        if (dVar != null) {
            dVar.f13070a.setVisibility(8);
        }
        c();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0082 A[Catch: JSONException -> 0x007f, TryCatch #1 {JSONException -> 0x007f, blocks: (B:4:0x0017, B:17:0x0079, B:22:0x00a3, B:20:0x0082, B:21:0x0093), top: B:29:0x0017 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0093 A[Catch: JSONException -> 0x007f, TryCatch #1 {JSONException -> 0x007f, blocks: (B:4:0x0017, B:17:0x0079, B:22:0x00a3, B:20:0x0082, B:21:0x0093), top: B:29:0x0017 }] */
    @Override // com.oplus.otaui.web.js.d
    public final JSONObject z() {
        String strI = f.f9938f.i("upgrade_invite_h5_message");
        dc.a.p("message = ", strI, "UpgradeInviteActivity");
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("androidVersion", h.a());
                jSONObject2.put("colorOSVersion", g.l0(OplusBuild.VERSION.RELEASE));
                jSONObject2.put(Message.MESSAGE, strI);
                jSONObject2.put("showLater", this.G.getResources().getString(R.string.apply_result_exit));
                jSONObject2.put("smallestWidth", this.L);
                jSONObject2.put("screenType", this.M.toString());
                jSONObject2.put("isTabletDevice", this.N);
                int iE = f.f9938f.e(-1, "update_state");
                if (iE == 1) {
                    jSONObject2.put("downloadOrInstall", this.G.getResources().getString(R.string.download_and_install));
                } else if (iE == 12) {
                    jSONObject2.put("downloadOrInstall", this.G.getResources().getString(R.string.reboot_now_button));
                } else if (iE == 3 || iE == 4 || iE == 5) {
                    jSONObject2.put("downloadOrInstall", this.G.getResources().getString(R.string.download_and_install));
                } else if (iE != 6) {
                    jSONObject2.put("downloadOrInstall", "");
                } else {
                    jSONObject2.put("downloadOrInstall", this.G.getResources().getString(R.string.reboot_now_button));
                }
                jSONObject2.put("isRTL", g.w1(this.G));
                jSONObject2.put(Message.TITLE, this.G.getResources().getString(R.string.highlights_function));
                jSONObject2.put("titleBg", g.H0(0, "backgroundColor"));
                l.c("UpgradeInviteActivity", "origin localJSONObject = " + jSONObject2);
                return jSONObject2;
            } catch (JSONException e3) {
                e = e3;
                jSONObject = jSONObject2;
                dc.a.t(e, new StringBuilder(" getUpgradeInviteH5Message JSONException : "), "UpgradeInviteActivity");
                return jSONObject;
            }
        } catch (JSONException e10) {
            e = e10;
        }
    }
}
