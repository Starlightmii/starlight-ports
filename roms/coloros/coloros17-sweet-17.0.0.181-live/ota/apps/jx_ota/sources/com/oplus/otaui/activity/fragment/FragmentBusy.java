package com.oplus.otaui.activity.fragment;

import aa.e;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.transition.TransitionInflater;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.v;
import androidx.core.view.k0;
import androidx.core.view.l0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.mcssdk.mode.Message;
import com.heytap.webview.extension.theme.H5ThemeHelper;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.R;
import com.oplus.ota.db.OtaConnectHelper;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.otaui.activity.UpgradeInviteActivity;
import com.oplus.otaui.view.MaterialLoadingView;
import com.oplus.otaui.web.js.d;
import hg.c;
import ic.b;
import ic.f;
import ic.i;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.WeakHashMap;
import jd.a0;
import jd.g0;
import jd.r;
import kd.j;
import n8.g;
import n8.h;
import n8.k;
import n8.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBusy extends Fragment implements g0, d, a0 {
    public static final /* synthetic */ int N = 0;
    public boolean A;
    public boolean B;
    public String C;
    public ObjectAnimator D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f8262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EntryActivity f8263b;
    public String c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ScreenUtil$ScreenType f8265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f8266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f8267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WebView f8268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public sd.d f8269j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewGroup f8270p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f8271r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public View f8272s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8276w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8277y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f8278z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f8273t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f8274u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile boolean f8275v = false;
    public boolean x = true;
    public e E = null;
    public boolean F = false;
    public boolean G = false;
    public boolean H = true;
    public int I = 0;
    public final j J = new j(this, 1);
    public final j K = new j(this, 2);
    public final j L = new j(this, 3);
    public final j M = new j(this, 4);

    public static float A0(long j2, long j3) {
        if (0 == j3) {
            return 0.0f;
        }
        float f3 = ((j2 * 1.0f) / j3) * 100.0f;
        if (g.s(f3)) {
            f3 = 99.9f;
        }
        if (f.f9938f.c("status_verify_ota_package", false)) {
            return 100.0f;
        }
        return f3;
    }

    public static String g0() {
        String strI;
        if (f.f9938f.e(-1, "update_state") >= 1) {
            strI = com.oplus.ota.shelf.g.q() ? f.f9938f.i("shelf_main_ui_url") : f.f9938f.i("new_description");
        } else {
            strI = com.oplus.ota.shelf.g.r() ? f.f9938f.i("shelf_main_ui_url") : f.f9938f.i("new_description");
        }
        if (TextUtils.isEmpty(strI) || !strI.startsWith("http:")) {
            return strI;
        }
        l.c("FragmentBusy", "replace to https");
        return strI.replace("http:", "https:");
    }

    public static float z0(float f3) {
        float f10 = f3 * 100.0f;
        if (g.s(f10)) {
            f10 = 100.0f;
        }
        if (f.f9938f.c("status_verify_ota_package", false)) {
            return 100.0f;
        }
        return f10;
    }

    @Override // com.oplus.otaui.web.js.d
    public final boolean B() {
        return false;
    }

    public final void B0() {
        if (f.f9938f.e(-1, "update_state") != 14) {
            boolean z10 = false;
            if (!this.f8276w) {
                boolean zC = f.f9938f.c("has_higher_version", false);
                if (!this.f8273t && this.f8268i != null) {
                    String strG0 = g0();
                    if (TextUtils.isEmpty(strG0)) {
                        l.c("FragmentBusy", "loadVersionDescriptionIfNeeded: description is empty");
                    } else {
                        this.c = strG0;
                        j0(strG0);
                        z10 = true;
                    }
                }
                if (!z10 && !this.f8273t && TextUtils.isEmpty(g0())) {
                    l.c("FragmentBusy", "updateView: description is empty, change to idle");
                    EntryActivity entryActivity = this.f8263b;
                    entryActivity.getClass();
                    l.c("EntryActivity", "changeIdleFragment: ");
                    entryActivity.C0(entryActivity.K);
                    return;
                }
                if (zC) {
                    if (this.f8273t) {
                        l.c("FragmentBusy", "updateOtaInfo");
                        WebView webView = this.f8268i;
                        if (webView != null) {
                            webView.evaluateJavascript("javascript:updateOtaInfo()", new jd.f(6));
                        }
                    }
                    if (z10 || this.f8273t) {
                        f.f9938f.m("has_higher_version");
                    }
                }
                View view = this.f8266g;
                if (view != null) {
                    view.post(new db.d(this, 18));
                    return;
                }
                return;
            }
            this.f8276w = false;
        }
        w0();
        View view2 = this.f8266g;
        if (view2 != null) {
            view2.post(new db.d(this, 18));
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void F() {
        l.c("FragmentBusy", "cancelTimeOutLogic");
        this.E.removeMessages(1);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.otaui.web.js.d
    public final void J(JSONObject jSONObject) {
        String str;
        boolean zC2;
        byte b4;
        String str2 = "App not installed: ";
        if (jSONObject == null) {
            i0(3, "", "h5 jsonString error", "");
            return;
        }
        try {
            String strOptString = jSONObject.optString(Message.TYPE);
            String strOptString2 = jSONObject.optString("pkg");
            String strOptString3 = jSONObject.optString("url");
            String strOptString4 = jSONObject.optString("extra");
            str = strOptString + "#" + strOptString2 + "#" + strOptString3 + "+" + strOptString4;
            try {
                l.d("FragmentBusy", " jumpType : " + strOptString + " jumpPackage : " + strOptString2 + " jumpLink : " + strOptString3 + " extra : " + strOptString4);
                if (!strOptString.isEmpty() && !strOptString2.isEmpty() && !strOptString3.isEmpty()) {
                    Activity activity = this.f8262a;
                    String str3 = g.f11863a;
                    if (!TextUtils.isEmpty(strOptString2) && activity != null) {
                        try {
                            if (activity.getPackageManager().getPackageInfo(strOptString2, 0) == null) {
                                l.d("CommonUtil", "App not installed:packageInfo == null");
                                str2 = str2;
                            } else {
                                zC2 = g.C2(activity, strOptString2);
                                if (zC2) {
                                    if (!g.u1(this.f8262a, strOptString2)) {
                                        str2 = zC2;
                                        i0(2, str, "jumpPackage is disable", "");
                                        return;
                                    }
                                    int iHashCode = strOptString.hashCode();
                                    if (iHashCode != -1422950858) {
                                        if (iHashCode != -9888733) {
                                            if (iHashCode != 3212) {
                                                str2 = zC2;
                                            } else if (strOptString.equals("dp")) {
                                                b4 = 2;
                                            }
                                            str2 = zC2;
                                            str2 = zC2;
                                            str2 = zC2;
                                            b4 = -1;
                                        } else if (strOptString.equals("className")) {
                                            b4 = 0;
                                        } else {
                                            str2 = zC2;
                                            str2 = zC2;
                                            str2 = zC2;
                                            b4 = -1;
                                        }
                                    } else if (strOptString.equals("action")) {
                                        b4 = 1;
                                    } else {
                                        str2 = zC2;
                                        str2 = zC2;
                                        str2 = zC2;
                                        b4 = -1;
                                    }
                                    if (b4 == 0) {
                                        str2 = zC2;
                                        str2 = zC2;
                                        str2 = zC2;
                                        Intent intent = new Intent();
                                        intent.setClassName(strOptString2, strOptString3);
                                        intent.putExtra("extra", strOptString4);
                                        this.f8262a.startActivity(intent);
                                    } else if (b4 == 1) {
                                        Intent intent2 = new Intent(strOptString3);
                                        intent2.setPackage(strOptString2);
                                        intent2.putExtra("extra", strOptString4);
                                        this.f8262a.startActivity(intent2);
                                    } else {
                                        if (b4 != 2) {
                                            i0(3, str, "jumpType is undefine", "");
                                            return;
                                        }
                                        Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(strOptString3));
                                        intent3.setPackage(strOptString2);
                                        intent3.putExtra("extra", strOptString4);
                                        this.f8262a.startActivity(intent3);
                                    }
                                    i0(0, str, "", "");
                                    return;
                                }
                            }
                            str2 = zC2;
                        } catch (PackageManager.NameNotFoundException e3) {
                            l.e("CommonUtil", str2.concat(strOptString2), e3);
                        }
                    }
                    i0(1, str, "jumpPackage is uninstall", "");
                    return;
                }
                i0(3, str, "url error", "");
            } catch (Exception e10) {
                e = e10;
                String message = e.getMessage() != null ? e.getMessage() : "";
                i0(3, str, "exception", message);
                l.d("FragmentBusy", "jumpToPkg JSONException : " + message);
            }
        } catch (Exception e11) {
            e = e11;
            str = "";
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject L(JSONObject jSONObject) {
        return null;
    }

    @Override // com.oplus.otaui.web.js.d
    public final void P() {
        l.c("FragmentBusy", "showNoWifi");
        this.f8263b.D0();
    }

    public final JSONObject Q(int i9) {
        if (4 != i9 && 5 != i9 && 2 != i9) {
            l.c("FragmentBusy", "state: " + i9 + "is wrong, not change to has update view");
            return new JSONObject();
        }
        long jM = b.f9933g.m();
        long jN = b.f9933g.n();
        if (jN == 0) {
            jN = 1;
            jM = 0;
        }
        float fA0 = A0(jM, jN);
        if (4 == i9 || 5 == i9) {
            return x0(this.f8262a.getString(R.string.btn_continue), "", fA0, "", String.valueOf(0));
        }
        if (!ec.g.r() || OtaConnectHelper.callGetUpdateEngineState(OTAApplication.f7930i) != 5) {
            return x0(e0(this.f8262a.getString(R.string.btn_downloading), fA0, true), "", fA0, "", String.valueOf(1));
        }
        float fZ0 = z0(f.f9938f.d("ab_finalizing_progress_float"));
        return x0(e0(this.f8262a.getString(R.string.installing), fZ0, false), "", fZ0, "", String.valueOf(2));
    }

    @Override // com.oplus.otaui.web.js.d
    public final void S() {
        l.c("FragmentBusy", "hideNavBar()");
        this.F = true;
        r0();
        EntryActivity entryActivity = this.f8263b;
        if (entryActivity != null) {
            WindowInsetsController insetsController = entryActivity.getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                insetsController.setSystemBarsBehavior(2);
            }
            entryActivity.Q.setVisibility(8);
        }
        u0(true);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void U() {
        View view;
        long j2;
        l.c("FragmentBusy", "showWebView");
        if (this.f8266g == null || (view = this.f8271r) == null || view.getVisibility() != 0) {
            return;
        }
        this.f8275v = true;
        this.f8271r.setLayerType(2, null);
        this.f8266g.post(new j(this, 0));
        s0(true);
        this.f8266g.removeCallbacks(this.J);
        this.f8266g.removeCallbacks(this.K);
        this.f8266g.removeCallbacks(this.L);
        this.f8277y = true;
        this.B = false;
        if (this.x) {
            this.x = false;
            j2 = 600;
        } else {
            j2 = 300;
        }
        this.f8266g.postDelayed(this.K, j2);
        if (this.A) {
            q0();
        } else {
            this.f8266g.postDelayed(this.L, j2 + 1200);
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void V() {
        l.c("FragmentBusy", "setFullScreen()");
        this.G = true;
        r0();
        EntryActivity entryActivity = this.f8263b;
        if (entryActivity != null) {
            entryActivity.q0();
            EntryActivity entryActivity2 = this.f8263b;
            WindowInsetsController insetsController = entryActivity2.getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                insetsController.setSystemBarsBehavior(2);
            }
            entryActivity2.Q.setVisibility(8);
        }
        u0(true);
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject a() {
        Object objZ0;
        Object obj;
        String strB;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        String str;
        String strJ;
        boolean z10;
        boolean zIsInMultiWindowMode;
        Object objI;
        Object objI2;
        Object objI3;
        Object objZ1;
        String str2 = "1";
        if (!isAdded()) {
            l.c("FragmentBusy", "FragmentBusy is not added to its Activity, return null!");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Object objY = g.Y(this.f8262a, b.e().n());
        Object objI4 = f.v().i("new_timestamp_h5");
        Object objI5 = f.v().i("new_firstTitle");
        Object objI6 = f.v().i("video");
        Object objI7 = f.v().i("poster");
        Object objZ = h.z();
        Object objP = h.p();
        Object objY2 = h.y();
        int iD0 = g.D0();
        String strI = f.v().i("new_version_type");
        int iF = f.v().f("update_state");
        if (iF >= 1) {
            if (com.oplus.ota.shelf.g.q()) {
                objI3 = f.v().i("new_shelf_version");
                objI = g.m0();
                objZ1 = g.z0();
                if (strI.isEmpty()) {
                    g.L2(this.f8262a);
                    strI = f.v().i("new_version_type");
                }
                objI2 = h.x();
            } else {
                Object objI8 = f.v().i("new_romVer");
                objI = f.v().i("new_colorosVersion");
                Object objI9 = f.v().i("new_androidVersion");
                objI2 = f.v().i("new_otaVersion");
                objI3 = objI8;
                objZ1 = objI9;
            }
            Object obj6 = objI2;
            Object obj7 = objI3;
            strB = f.v().i("realOsVersion");
            obj5 = obj6;
            obj2 = objI;
            obj3 = strI;
            obj4 = obj7;
            objZ0 = objZ1;
            obj = obj4;
        } else {
            str2 = "1";
            Object obj8 = SystemProperties.get("persist.sys.oplus.ota_ver_display", g.a());
            Object objF = com.oplus.ota.shelf.g.r() ? com.oplus.ota.shelf.g.f() : obj8;
            Object objM0 = g.m0();
            objZ0 = g.z0();
            obj = objF;
            strB = h.B();
            obj2 = objM0;
            obj3 = strI;
            obj4 = obj8;
            obj5 = "";
        }
        Object obj9 = TextUtils.isEmpty(strB) ? obj2 : strB;
        Object objQ0 = g.A1(this.f8262a) ? g.q0(this.f8262a) : g.p0(this.f8262a);
        Object obj10 = obj4;
        String strI2 = f.v().i("opexVersionName");
        String strI3 = f.v().i("opexTitle");
        String strI4 = f.v().i("opexContent");
        try {
            if (iF >= 1) {
                jSONObject.put(Message.TYPE, 1);
            } else {
                jSONObject.put(Message.TYPE, 0);
                jSONObject.put("isSupportJump", 1);
            }
            jSONObject.put("curVersion", objQ0);
            jSONObject.put("newVersion", obj5);
            jSONObject.put("size", objY);
            jSONObject.put("osVersion", obj2);
            jSONObject.put("curOSVersion", g.r0(h.k()));
            jSONObject.put("OplusOSVersion", g.k0());
            jSONObject.put("androidVersion", objZ0);
            jSONObject.put("versionType", obj3);
            jSONObject.put("versionTime", objI4);
            jSONObject.put(Message.MESSAGE, objI5);
            jSONObject.put("recordLink", objI6);
            jSONObject.put("poster", objI7);
            jSONObject.put("language", g.b0(this.f8262a));
            jSONObject.put("newLanguage", g.h0());
            jSONObject.put(RequestData.TYPE_BRAND, h.c());
            jSONObject.put("darkMode", g.W0(this.f8262a));
            jSONObject.put("otaVersion", obj5);
            jSONObject.put("romVersion", obj10);
            jSONObject.put("model", objZ);
            jSONObject.put("mode", iD0);
            jSONObject.put("nvCarrier", objP);
            Object obj11 = str2;
            jSONObject.put("infVersion", obj11);
            jSONObject.put("pipelineKey", objY2);
            jSONObject.put("smallestWidth", this.f8264e);
            jSONObject.put("screenType", this.f8265f.toString());
            jSONObject.put("apiVersion", 7);
            jSONObject.put("isRTL", g.w1(this.f8262a));
            jSONObject.put("cotaVersion", f.v().j("app_show_cota_version", ""));
            jSONObject.put("bigVersion", g.Q0(this.f8262a));
            jSONObject.put("maskOtaVersion", i.v().j("mask_ota_version", h.x()));
            if (com.oplus.ota.opex.f.k()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("opexVersionName", strI2);
                jSONObject2.put(Message.TITLE, strI3);
                jSONObject2.put("content", strI4);
                jSONObject.put("opex", jSONObject2);
            }
            if (iF >= 1) {
                if (com.oplus.ota.shelf.g.q()) {
                    strJ = i.v().j("sota_update_list", "");
                    z10 = true;
                } else {
                    boolean zIsEmpty = TextUtils.isEmpty(i.v().j("newTasteOtaVersion", ""));
                    jSONObject.put("isSupportCombine", obj11);
                    jSONObject.put("lastAndroidVer", g.z0());
                    jSONObject.put("isTasteVer", zIsEmpty);
                    strJ = "";
                    z10 = false;
                }
            } else if (com.oplus.ota.shelf.g.r()) {
                strJ = i.v().j("sota_update_success_list", "");
                z10 = true;
            } else {
                Object string = Settings.Global.getString(this.f8262a.getContentResolver(), "lastOtaVer");
                Object string2 = Settings.Global.getString(this.f8262a.getContentResolver(), "lastAndroidVer");
                String string3 = Settings.Global.getString(this.f8262a.getContentResolver(), "tasteVersionName");
                boolean z11 = !TextUtils.isEmpty(string3) && TextUtils.equals(string3, h.x());
                jSONObject.put("isSupportCombine", obj11);
                jSONObject.put("lastOtaVer", string);
                jSONObject.put("lastAndroidVer", string2);
                jSONObject.put("isTasteVer", z11);
                strJ = "";
                z10 = false;
            }
            if (z10) {
                String strJ2 = i.v().j("sota_no_update_list", "");
                if (strJ2 != null && !strJ2.isEmpty()) {
                    jSONObject.put("sotaNoUpdate", new JSONArray(strJ2));
                }
                if (strJ != null && !strJ.isEmpty()) {
                    jSONObject.put("sota", new JSONArray(strJ));
                }
                jSONObject.put("sotaProtocolVersion", "2");
                jSONObject.put("sotaVersion", obj);
                jSONObject.put("osType", h.i());
            }
            jSONObject.put("deviceId", h.m(this.f8262a));
            jSONObject.put("crossVersion", g.p1(getContext()));
            jSONObject.put("updateButton", f0(iF));
            jSONObject.put("marketName", h.o());
            jSONObject.put("deviceType", h.j());
            jSONObject.put("isExpVersion", h.I());
            jSONObject.put("highLight", g.h(this.f8262a, this.f8263b.f8219h0));
            jSONObject.put("cardHeight", g.Q(this.f8262a, this.f8265f, false));
            jSONObject.put("webViewHeight", h0());
            jSONObject.put("screenHeight", g.I0(this.f8263b, this.f8266g, false));
            try {
                zIsInMultiWindowMode = this.f8263b.isInMultiWindowMode();
            } catch (Exception unused) {
                zIsInMultiWindowMode = false;
            }
            jSONObject.put("inMultiWindowMode", zIsInMultiWindowMode);
            jSONObject.put("realOSversion", obj9);
            jSONObject.put("projectNumber", h.A());
            jSONObject.put("h5LinkVersion", 7);
            String strI5 = i.v().i("curVersionTypeId");
            String strI6 = f.v().i("versionTypeId");
            if (k.f11872h.contains(Integer.valueOf(iF))) {
                jSONObject.put("versionTypeId", strI6);
                jSONObject.put("showBetaIcon", g.J0(strI6));
            } else {
                jSONObject.put("versionTypeId", strI5);
                jSONObject.put("showBetaIcon", g.J0(strI5));
            }
            jSONObject.put("sotaProtocolVersionNew", com.oplus.ota.shelf.g.o(this.f8262a));
            if (g.V0()) {
                jSONObject.put("displaySoftVersion", obj10);
            } else {
                jSONObject.put("displaySoftVersion", g.A0());
            }
            jSONObject.put("isHighEndPhone", n8.a.b(this.f8262a));
            jSONObject.put("phonePerformanceType", n8.a.a(this.f8262a));
            jSONObject.put("effectEnable", g.k1(this.f8262a));
            l0(jSONObject);
            str = "FragmentBusy";
        } catch (JSONException e3) {
            str = "FragmentBusy";
            dc.a.t(e3, new StringBuilder(" JSONException : "), str);
        }
        l.h(str, "FragmentBusy json string = " + jSONObject.toString(), null);
        return jSONObject;
    }

    @Override // jd.a0
    public final void b(boolean z10) {
        EntryActivity entryActivity = this.f8263b;
        if (entryActivity != null) {
            k0(g.l1(entryActivity));
        }
        u0(true);
    }

    @Override // com.oplus.otaui.web.js.d
    public final boolean d() {
        return false;
    }

    @Override // com.oplus.otaui.web.js.d
    public final void d0() {
        l.c("FragmentBusy", "showNavBar()");
        this.F = false;
        r0();
        EntryActivity entryActivity = this.f8263b;
        if (entryActivity != null) {
            WindowInsetsController insetsController = entryActivity.getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.show(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                insetsController.setSystemBarsBehavior(1);
            }
            entryActivity.Q.setVisibility(0);
        }
        u0(true);
    }

    public final String e0(String str, float f3, boolean z10) {
        String str2;
        try {
            str2 = new DecimalFormat("##0.0").format(f3);
        } catch (Exception e3) {
            l.e("FragmentBusy", "Error formatting progress: " + e3.getMessage(), e3);
            str2 = "0";
        }
        if (!z10) {
            StringBuilder sbS = androidx.view.e.s(str2);
            sbS.append(g.s0(this.f8262a));
            return String.format(str, sbS.toString());
        }
        return str + " " + str2 + g.s0(this.f8262a);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x0204  */
    /* JADX WARN: Code duplicated, block: B:53:0x0223  */
    public final JSONObject f0(int i9) {
        JSONObject jSONObjectX0;
        JSONObject jSONObject = new JSONObject();
        if (this.f8266g == null) {
            return jSONObject;
        }
        if (i9 == 14) {
            l.g("FragmentBusy", "STATUS_LOCAL_UPDATE_CHECKING");
            return jSONObject;
        }
        if (i9 == 17) {
            return v(i9);
        }
        if (i9 != 30) {
            if (i9 == 31) {
                return x0(this.f8262a.getString(R.string.main_card_tip_loading), "", -1.0f, "", String.valueOf(2));
            }
            if (i9 != 33) {
                if (i9 == 34) {
                    float fZ0 = z0((float) (((double) ((float) (((double) (com.oplus.ota.shelf.g.q() ? f.f9938f.d("sota_finalizing_progress_float") : f.f9938f.d("ab_verifying_progress_float"))) * 0.1d))) + 0.7d));
                    return x0(e0(this.f8262a.getString(R.string.installing), fZ0, false), "", fZ0, "", String.valueOf(2));
                }
                switch (i9) {
                    case 1:
                        if (1 == i9) {
                            g.k2(this.f8263b, false);
                            jSONObjectX0 = !hd.b.f9634l ? x0(this.f8262a.getString(R.string.download_and_install), "", -1.0f, "", String.valueOf(0)) : x0(this.f8262a.getString(R.string.download_and_install), this.f8262a.getString(R.string.later_show), -1.0f, "", String.valueOf(0));
                        } else {
                            l.c("FragmentBusy", "state: " + i9 + "is wrong, not change to has update view");
                            jSONObjectX0 = new JSONObject();
                        }
                        break;
                    case 2:
                        return Q(i9);
                    case 3:
                        return v(i9);
                    case 4:
                    case 5:
                        return Q(i9);
                    case 6:
                        return v(i9);
                    case 7:
                        return x0(this.f8262a.getString(R.string.btn_continue), "", -1.0f, "", String.valueOf(0));
                    case 8:
                        g.k2(this.f8263b, false);
                        float fA0 = A0(0L, 100L);
                        return x0(e0(this.f8262a.getString(R.string.installing), fA0, false), "", fA0, "", String.valueOf(2));
                    case 9:
                        float fZ1 = z0((float) (((double) (com.oplus.ota.shelf.g.q() ? f.f9938f.d("sota_update_progress_float") : f.f9938f.d("ab_update_progress_float"))) * 0.7d));
                        return x0(e0(this.f8262a.getString(R.string.installing), fZ1, false), "", fZ1, "", String.valueOf(2));
                    case 10:
                        g.k2(this.f8263b, true);
                        return x0(this.f8262a.getString(R.string.btn_retry), "", 100.0f, this.f8262a.getResources().getString(R.string.notify_install_fail), String.valueOf(0));
                    case 11:
                        float fZ2 = z0((float) (((double) ((float) (((double) (com.oplus.ota.shelf.g.q() ? f.f9938f.d("sota_finalizing_progress_float") : f.f9938f.d("ab_finalizing_progress_float"))) * 0.2d))) + 0.8d));
                        return x0(e0(this.f8262a.getString(R.string.installing), fZ2, false), "", fZ2, "", String.valueOf(2));
                    case 12:
                        return x0(this.f8262a.getString(R.string.reboot_now_button), "", -1.0f, "", String.valueOf(0));
                    default:
                        return jSONObject;
                }
            } else if (ec.g.m()) {
                jSONObjectX0 = x0(this.f8262a.getString(R.string.btn_retry), "", -1.0f, this.f8262a.getResources().getString(R.string.notify_install_fail), String.valueOf(0));
            } else {
                jSONObjectX0 = x0(this.f8262a.getString(R.string.btn_retry), "", -1.0f, this.f8262a.getResources().getString(R.string.device_data_space_intall_noenough), String.valueOf(0));
            }
        } else if (ec.g.m()) {
            jSONObjectX0 = x0(this.f8262a.getString(R.string.btn_retry), "", -1.0f, this.f8262a.getResources().getString(R.string.notify_install_fail), String.valueOf(0));
        } else {
            jSONObjectX0 = x0(this.f8262a.getString(R.string.btn_retry), "", -1.0f, this.f8262a.getResources().getString(R.string.device_data_space_intall_noenough), String.valueOf(0));
        }
        return jSONObjectX0;
    }

    public final int h0() {
        int iHeight = ((WindowManager) this.f8262a.getSystemService("window")).getCurrentWindowMetrics().getBounds().height();
        int[] iArr = new int[2];
        this.f8266g.getLocationInWindow(iArr);
        int i9 = iHeight - iArr[1];
        if (g.N0(this.f8262a)) {
            View view = this.f8266g;
            WeakHashMap weakHashMap = t0.f1408a;
            n1 n1VarA = l0.a(view);
            if (n1VarA != null) {
                i9 -= n1VarA.f1401a.f(7).d;
            }
        }
        return g.T1(i9, this.f8262a);
    }

    public final void i0(int i9, String str, String str2, String str3) {
        if (i9 == 1) {
            Toast.makeText(this.f8263b, R.string.toast_app_not_installed, 0).show();
        } else if (i9 == 2) {
            Toast.makeText(this.f8263b, R.string.toast_app_not_unenable, 0).show();
        } else if (i9 == 3) {
            Toast.makeText(this.f8263b, R.string.toast_app_url_error, 0).show();
        }
        if (TextUtils.isEmpty(str2)) {
            ed.a.I(this.f8262a, "240", str);
            return;
        }
        if (!TextUtils.isEmpty(str3) && "exception".equals(str2)) {
            str2 = dc.a.e(str2, ": ", str3);
        }
        Activity activity = this.f8262a;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("clicked_button", "240");
        arrayMap.put("button_type", str);
        arrayMap.put("failReason", str2);
        arrayMap.put("test_mode", String.valueOf(g.D0()));
        arrayMap.put("new_version_name", g.v0(f.f9938f.i("new_otaVersion")));
        dc.a.d(arrayMap, new StringBuilder("report global dialog click: "), "DcsUtil", "2002").onCommon(activity, "ota_report", "button_clicked_data", arrayMap);
        EntryActivity entryActivity = this.f8263b;
        if (entryActivity != null) {
            entryActivity.H0(str, str2);
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void j() {
        l.c("FragmentBusy", "exitFullScreen()");
        this.G = false;
        r0();
        EntryActivity entryActivity = this.f8263b;
        if (entryActivity != null) {
            entryActivity.p0();
            EntryActivity entryActivity2 = this.f8263b;
            WindowInsetsController insetsController = entryActivity2.getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.show(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                insetsController.setSystemBarsBehavior(1);
            }
            entryActivity2.Q.setVisibility(0);
        }
        EntryActivity entryActivity3 = this.f8263b;
        if (entryActivity3 == null) {
            l.c("FragmentBusy", "mActivity is null");
            return;
        }
        int i9 = Settings.Global.getInt(entryActivity3.getContentResolver(), "oplus_system_folding_mode", -1);
        boolean zL = h.L(this.f8263b);
        if (h.J() || i9 == -1 || !zL) {
            u0(true);
        } else {
            u0(false);
        }
    }

    public final void j0(String str) {
        if (this.f8268i != null && !TextUtils.isEmpty(str)) {
            this.C = str;
            View view = this.f8266g;
            j jVar = this.M;
            if (view != null) {
                view.removeCallbacks(jVar);
                this.f8266g.post(jVar);
            } else {
                jVar.run();
            }
        }
        dc.a.p("urlStr: ", str, "FragmentBusy");
    }

    @Override // com.oplus.otaui.web.js.d
    public final void k(int i9, String str) {
        if (this.f8263b != null) {
            dc.a.m(i9, "showToast: duration is ", "FragmentBusy");
            Toast.makeText(this.f8263b, str, 0).show();
        }
    }

    public final void k0(boolean z10) {
        View view;
        if (this.f8270p == null) {
            return;
        }
        View view2 = this.f8271r;
        if (view2 != null && view2.getVisibility() != 0) {
            l.c("FragmentBusy", "maybeSwitchLoadingLayout: overlay hidden, skip");
            return;
        }
        View view3 = this.f8271r;
        boolean z11 = false;
        int visibility = view3 != null ? view3.getVisibility() : 0;
        int visibility2 = this.f8270p.getVisibility();
        boolean zY2 = g.y2(this.f8263b);
        View view4 = this.f8271r;
        boolean z12 = (view4 == null || view4.findViewById(R.id.loading_immersive_gap) == null) ? false : true;
        l.c("FragmentBusy", "maybeSwitchLoadingLayout: mLoadingView：" + this.f8271r + " wantImmersive: " + zY2 + " hasImmersive: " + z12);
        if (this.f8271r == null || zY2 != z12) {
            l.c("FragmentBusy", "maybeSwitchLoadingLayout: inflateLoadingLayout");
            ViewGroup viewGroup = this.f8270p;
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                View viewInflate = LayoutInflater.from(getActivity()).inflate(g.y2(this.f8263b) ? R.layout.fragment_loading_immersive : R.layout.fragment_loading, this.f8270p, false);
                this.f8271r = viewInflate;
                this.f8270p.addView(viewInflate);
            }
            View view5 = this.f8271r;
            if (view5 != null) {
                ((TextView) view5.findViewById(R.id.card_market)).setText(h.o());
                ((TextView) this.f8271r.findViewById(R.id.tv_version_title)).setText(R.string.software_version);
                if (g.V0()) {
                    ((TextView) this.f8271r.findViewById(R.id.tv_version_message)).setText(SystemProperties.get("persist.sys.oplus.ota_ver_display", g.a()));
                } else {
                    ((TextView) this.f8271r.findViewById(R.id.tv_version_message)).setText(g.u(SystemProperties.get("persist.sys.oplus.ota_ver_display", g.t0()), SystemProperties.get("persist.sys.oplus.sota_ver_curr", ""), false));
                }
                this.f8271r.findViewById(R.id.check_update_root);
                this.f8271r.findViewById(R.id.layout_logo_area);
                View viewFindViewById = this.f8271r.findViewById(R.id.relativelayout_check_update_message);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(0);
                }
                g.l2(this.f8271r);
                g.O0(this.f8263b, this.f8271r, false);
                n0(z10);
            }
        } else {
            l.c("FragmentBusy", "maybeSwitchLoadingLayout: relayoutLoadingLayout");
            n0(z10);
        }
        ViewGroup viewGroup2 = this.f8270p;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(visibility2);
        }
        View view6 = this.f8271r;
        if (view6 != null) {
            view6.setVisibility(visibility);
        }
        if (this.f8267h == null) {
            return;
        }
        boolean z13 = (this.f8273t || (view = this.f8271r) == null || view.getVisibility() != 0) ? false : true;
        EntryActivity entryActivity = this.f8263b;
        if (entryActivity != null && this.f8262a != null && g.l1(entryActivity) && e9.a.C(this.f8262a) == ScreenUtil$ScreenType.SMALL) {
            z11 = true;
        }
        if (!z13) {
            if (this.f8273t && !z11 && this.D == null) {
                this.f8267h.setAlpha(1.0f);
                return;
            }
            return;
        }
        this.f8267h.animate().cancel();
        if (z11) {
            this.f8267h.setAlpha(0.0f);
            this.f8267h.bringToFront();
        } else {
            ViewGroup viewGroup3 = this.f8270p;
            if (viewGroup3 != null) {
                viewGroup3.bringToFront();
            }
            this.f8267h.setAlpha(1.0f);
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void l(JSONObject jSONObject) {
        int i9 = 2;
        String strOptString = jSONObject.optString(Message.TYPE);
        if (TextUtils.isEmpty(strOptString)) {
        }
        ed.a.I(this.f8263b, strOptString, strOptString);
        strOptString.getClass();
        switch (strOptString) {
            case "highLight":
                EntryActivity entryActivity = this.f8263b;
                entryActivity.getClass();
                if (k.f11872h.contains(Integer.valueOf(f.f9938f.e(-1, "update_state")))) {
                    if (g.C1(entryActivity.I)) {
                        ed.a.I(entryActivity.I, "211", "highLightState");
                        EntryActivity entryActivity2 = entryActivity.I;
                        int i10 = UpgradeInviteActivity.T;
                        Intent intent = new Intent(entryActivity2, (Class<?>) UpgradeInviteActivity.class);
                        intent.addFlags(268435456);
                        entryActivity2.startActivity(intent);
                    }
                    break;
                } else {
                    if (g.i(entryActivity.I)) {
                        ed.a.I(entryActivity.I, "213", "highLightState");
                        g.O1(entryActivity.I);
                    } else if (c.c(entryActivity.I)) {
                        ed.a.I(entryActivity.I, "212", "highLightState");
                        g.N1(entryActivity.I);
                    }
                    break;
                }
                break;
            case "negativeButton":
                this.f8263b.finish();
                break;
            case "positiveButton":
                int iE = f.f9938f.e(-1, "update_state");
                dc.a.v(iE, "click status=", "FragmentBusy");
                EntryActivity entryActivity3 = this.f8263b;
                if (entryActivity3 != null) {
                    if (iE == 10) {
                        entryActivity3.E0();
                    } else if (iE != 12) {
                        if (iE != 17) {
                            if (iE != 30) {
                                if (iE != 32 && iE != 33) {
                                    switch (iE) {
                                        case 0:
                                            new jd.b(entryActivity3, entryActivity3.f8224n0, i9).execute(new Integer[0]);
                                            break;
                                        case 1:
                                            if (entryActivity3.f8219h0) {
                                                ed.a.I(this.f8262a, "48", "tasteUpgradeNow");
                                            } else {
                                                ed.a.I(this.f8262a, "28", "uiview_button");
                                            }
                                            if (g.z1()) {
                                                qd.f.d().j(123478, this.f8262a);
                                            } else if (g.v(this.f8262a, "UIManualDownloadInstall")) {
                                                f.f9938f.u("ui_download", "shelf_download_entry");
                                                this.f8263b.S0("UIManualDownloadInstall");
                                            }
                                            break;
                                        case 2:
                                            if (ec.g.r() && OtaConnectHelper.callGetUpdateEngineState(OTAApplication.f7930i) == 5) {
                                                l.c("FragmentBusy", "StreamingDownload finalizing can't click");
                                            } else if (!f.f9938f.c("status_verify_ota_package", false)) {
                                                this.f8263b.Q0();
                                            } else {
                                                l.i("FragmentBusy", "ota in verify, can't click");
                                            }
                                            break;
                                        case 3:
                                            entryActivity3.B0();
                                            if (g.z1()) {
                                                qd.f.d().j(123478, this.f8262a);
                                            } else if (!f.f9938f.c("clear_data_query_again", false)) {
                                                f.f9938f.u("ui_download", "shelf_download_entry");
                                                this.f8263b.V0("UIManualDownloadInstall");
                                            } else {
                                                this.f8263b.E0();
                                            }
                                            break;
                                        case 4:
                                        case 5:
                                            if (!g.z1()) {
                                                f.f9938f.u("ui_download", "shelf_download_entry");
                                                this.f8263b.S0("uiDownloadContinue");
                                            } else {
                                                qd.f.d().j(123478, this.f8262a);
                                            }
                                            break;
                                    }
                                }
                            }
                            entryActivity3.T0();
                        }
                        if (g.v(this.f8262a, "ui_install")) {
                            f.f9938f.u("ui_install", "install_entry");
                            ed.a.I(this.f8262a, "29", "uiview_button");
                            this.f8263b.T0();
                        }
                    } else if (g.v(this.f8262a, "ui_install")) {
                        f.f9938f.u("ui_install", "install_entry");
                        ed.a.I(this.f8262a, "29", "uiview_button");
                        this.f8263b.U0();
                    }
                    break;
                }
                break;
        }
    }

    public final void l0(JSONObject jSONObject) {
        try {
            int iB0 = g.B0(this.f8262a);
            int iE0 = g.E0(this.f8263b);
            jSONObject.put("statusBarHeight", iB0);
            jSONObject.put("navigationBarHeight", g.T1(this.I, this.f8262a));
            jSONObject.put("toolbarHeight", iE0);
            l.c("FragmentBusy", " statusBarHeight : " + iB0 + " mNavBarBottom : " + this.I + " toolbarHeight : " + iE0);
        } catch (JSONException e3) {
            dc.a.t(e3, new StringBuilder(" JSONException : "), "FragmentBusy");
        }
    }

    public final void m0() {
        l.c("FragmentBusy", "updateTopBg: ");
        if (this.f8272s == null) {
            return;
        }
        boolean z10 = com.coui.appcompat.g.f3615q;
        dc.a.q("updateTopBg: blurEffectEnable=", "FragmentBusy", z10);
        if (z10 || !g.y2(this.f8262a)) {
            this.f8272s.setVisibility(8);
            return;
        }
        dc.a.q("relayoutBlurView", "FragmentBusy", z10);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f8272s.getLayoutParams();
        layoutParams.height = g.E(this.f8262a, g.E0(this.f8263b) + 10);
        this.f8272s.setLayoutParams(layoutParams);
        this.f8272s.setVisibility(0);
        this.f8272s.setBackground(r.c.b(this.f8262a, R.drawable.toorbar_gradient_bg));
    }

    @Override // com.oplus.otaui.web.js.d
    public final void n(JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject.optBoolean("isVersionDetailShow");
        this.f8274u = zOptBoolean;
        l.c("FragmentBusy", "setIsShowWebView: " + zOptBoolean);
        r0();
        EntryActivity entryActivity = this.f8263b;
        if (entryActivity.O == null || entryActivity.d0 == null) {
            return;
        }
        entryActivity.f8224n0.post(new r(entryActivity, 0, zOptBoolean));
    }

    public final void n0(boolean z10) {
        EntryActivity entryActivity;
        MaterialLoadingView materialLoadingView;
        View viewFindViewById;
        if (this.f8271r == null || (entryActivity = this.f8263b) == null) {
            return;
        }
        boolean zY2 = g.y2(entryActivity);
        g.U1(this.f8263b, this.f8271r, false);
        EntryActivity entryActivity2 = this.f8263b;
        LinearLayout linearLayout = (LinearLayout) this.f8271r.findViewById(R.id.layout_linear_version_area);
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(entryActivity2);
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (screenUtil$ScreenTypeC == ScreenUtil$ScreenType.LARGE) {
                    layoutParams2.removeRule(3);
                    layoutParams2.addRule(6, R.id.layout_logo_area);
                    layoutParams2.topMargin = g.E(entryActivity2, 27);
                    if (g.w1(entryActivity2)) {
                        linearLayout.setLayoutDirection(1);
                        layoutParams2.addRule(0, R.id.layout_logo_area);
                        layoutParams2.rightMargin = g.E(entryActivity2, 106);
                    } else {
                        linearLayout.setLayoutDirection(0);
                        layoutParams2.addRule(1, R.id.layout_logo_area);
                        layoutParams2.leftMargin = g.E(entryActivity2, 106);
                    }
                } else {
                    int iR = g.R(entryActivity2, screenUtil$ScreenTypeC, 0) + 16;
                    layoutParams2.removeRule(6);
                    layoutParams2.removeRule(0);
                    layoutParams2.removeRule(1);
                    layoutParams2.addRule(3, R.id.layout_logo_area);
                    layoutParams2.topMargin = g.E(entryActivity2, 23);
                    if (g.w1(entryActivity2)) {
                        linearLayout.setLayoutDirection(1);
                        layoutParams2.rightMargin = g.E(entryActivity2, iR);
                    } else {
                        linearLayout.setLayoutDirection(0);
                        layoutParams2.leftMargin = g.E(entryActivity2, iR);
                    }
                }
                linearLayout.setLayoutParams(layoutParams2);
            } else if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
                int iR2 = g.R(entryActivity2, screenUtil$ScreenTypeC, 0) + 16;
                layoutParams3.topMargin = g.E(entryActivity2, 23);
                if (g.w1(entryActivity2)) {
                    linearLayout.setLayoutDirection(1);
                    layoutParams3.rightMargin = g.E(entryActivity2, iR2);
                } else {
                    linearLayout.setLayoutDirection(0);
                    layoutParams3.leftMargin = g.E(entryActivity2, iR2);
                }
                linearLayout.setLayoutParams(layoutParams3);
            }
        }
        EntryActivity entryActivity3 = this.f8263b;
        View view = this.f8271r;
        if (entryActivity3 == null || view == null) {
            l.c("CommonUtil", "relayoutLogo: context or mRootView is null.");
        } else {
            ScreenUtil$ScreenType screenUtil$ScreenTypeC2 = e9.a.C(entryActivity3);
            int iS = g.S(entryActivity3, screenUtil$ScreenTypeC2);
            MaterialLoadingView materialLoadingView2 = (MaterialLoadingView) view.findViewById(R.id.check_update_root);
            if (materialLoadingView2 != null) {
                androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) materialLoadingView2.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) eVar).width = zY2 ? -1 : g.E(entryActivity3, iS);
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = 0;
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = zY2 ? g.E(entryActivity3, 16) : 0;
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = zY2 ? g.E(entryActivity3, 16) : 0;
                materialLoadingView2.setLayoutParams(eVar);
                View viewFindViewById2 = view.findViewById(R.id.layout_loading);
                View viewFindViewById3 = view.findViewById(R.id.loading_layout);
                if (zY2 && viewFindViewById2 != null) {
                    if (viewFindViewById3 == null) {
                        viewFindViewById3 = viewFindViewById2;
                    }
                    g.x2(viewFindViewById3, viewFindViewById2, 46.0f);
                } else if (viewFindViewById2 != null) {
                    if (viewFindViewById3 != null) {
                        g.q(viewFindViewById3);
                    }
                    g.q(viewFindViewById2);
                    g.c(viewFindViewById2, 0);
                }
                g.q(materialLoadingView2);
                l.c("CommonUtil", "relayoutLoadingView screenType:" + screenUtil$ScreenTypeC2 + " loadingWidth:" + iS + " isFloatingToolbar:" + zY2);
            }
        }
        View view2 = this.f8271r;
        if (view2 != null && (viewFindViewById = view2.findViewById(R.id.loading_layout)) != null) {
            if (zY2) {
                viewFindViewById.setBackground(g.O(viewFindViewById.getContext(), false));
            } else {
                viewFindViewById.setBackground(null);
            }
        }
        View view3 = this.f8271r;
        if (view3 != null && (materialLoadingView = (MaterialLoadingView) view3.findViewById(R.id.check_update_root)) != null) {
            View viewFindViewById4 = materialLoadingView.findViewById(R.id.relativelayout_check_update_message);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
            if (((TextView) materialLoadingView.findViewById(R.id.tv_check_update_message)) != null && ((COUICompProgressIndicator) materialLoadingView.findViewById(R.id.coui_loading)) != null) {
                if (zY2) {
                    materialLoadingView.setMaterialEnabled(-1);
                    materialLoadingView.f8308e = true;
                    materialLoadingView.f8309f = 0;
                    materialLoadingView.f8310g = 0;
                    materialLoadingView.h();
                    if (materialLoadingView.isAttachedToWindow() && materialLoadingView.c != 0 && !MaterialLoadingView.c() && (materialLoadingView.d || materialLoadingView.c == 1)) {
                        materialLoadingView.f(true);
                    }
                    materialLoadingView.invalidate();
                    materialLoadingView.setAlpha(1.0f);
                } else {
                    materialLoadingView.setMaterialEnabled(0);
                    if (materialLoadingView.f8308e) {
                        materialLoadingView.f8308e = false;
                        l.c("MaterialLoadingView", "disableMaterialMixBackground");
                        if (materialLoadingView.isAttachedToWindow() && MaterialLoadingView.d()) {
                            materialLoadingView.f(materialLoadingView.d);
                        }
                        materialLoadingView.invalidate();
                    }
                }
            }
        }
        g.X1(this.f8263b, this.f8271r, zY2, z10);
    }

    public final void o0() {
        View view = this.f8271r;
        if (view == null) {
            return;
        }
        view.animate().cancel();
        this.f8271r.setAlpha(1.0f);
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        l.c("FragmentBusy", "onAttach");
        super.onAttach(activity);
        this.f8262a = activity;
        this.f8263b = (EntryActivity) activity;
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l.c("FragmentBusy", "onConfigurationChanged");
        k0(g.l1(this.f8263b));
        if (this.G) {
            V();
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        l.c("FragmentBusy", "onCreate");
        this.f8265f = e9.a.C(this.f8262a);
        this.f8264e = e9.a.A(this.f8262a);
        TransitionInflater transitionInflaterFrom = TransitionInflater.from(getContext());
        setSharedElementEnterTransition(transitionInflaterFrom.inflateTransition(android.R.transition.fade).setDuration(600L));
        setSharedElementReturnTransition(transitionInflaterFrom.inflateTransition(android.R.transition.fade).setDuration(600L));
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        l.c("FragmentBusy", "onCreateView");
        int i9 = 0;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_busy, viewGroup, false);
        this.f8266g = viewInflate;
        this.x = true;
        View viewFindViewById = viewInflate.findViewById(R.id.busy_content_layout);
        this.f8267h = viewFindViewById;
        viewFindViewById.setVisibility(0);
        WebView webView = (WebView) this.f8267h.findViewById(R.id.webview);
        this.f8268i = webView;
        webView.setVerticalScrollBarEnabled(false);
        this.f8268i.setBackgroundColor(r.d.a(this.f8262a, android.R.color.transparent));
        WebView webView2 = this.f8268i;
        if (webView2 != null) {
            WebSettings settings = webView2.getSettings();
            settings.setPluginState(WebSettings.PluginState.ON);
            settings.setJavaScriptEnabled(true);
            settings.setAllowContentAccess(false);
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setDomStorageEnabled(true);
            sd.d dVar = new sd.d();
            this.f8269j = dVar;
            WebView webView3 = this.f8268i;
            dVar.f13070a = webView3;
            webView3.setWebChromeClient(dVar.f13077j);
            dVar.f13072e = this;
            this.f8268i.resumeTimers();
        }
        this.f8272s = this.f8266g.findViewById(R.id.blur_view);
        this.f8271r = null;
        this.f8270p = (ViewGroup) this.f8266g.findViewById(R.id.layout_loading_container);
        k0(g.l1(this.f8263b));
        t0(0);
        this.d = false;
        this.E = new e(this, 12);
        this.f8268i.setWebViewClient(new kd.k(this, i9));
        H5ThemeHelper.initTheme(this.f8268i, false);
        View view = this.f8267h;
        androidx.window.area.c cVar = new androidx.window.area.c(this, 11);
        WeakHashMap weakHashMap = t0.f1408a;
        k0.u(view, cVar);
        if (f.f9938f.e(-1, "update_state") != 14) {
            if (!this.f8276w) {
                this.c = g0();
                l.c("FragmentBusy", "mVersionDescription = " + this.c);
                g.l2(this.f8266g);
                if (TextUtils.isEmpty(this.c)) {
                    l.c("FragmentBusy", "mVersionDescription is empty, change to idle");
                    EntryActivity entryActivity = this.f8263b;
                    entryActivity.getClass();
                    l.c("EntryActivity", "changeIdleFragment: ");
                    entryActivity.C0(entryActivity.K);
                } else {
                    j0(this.c);
                }
                return this.f8266g;
            }
            this.f8276w = false;
        }
        l.c("FragmentBusy", "keep busy loading only");
        w0();
        return this.f8266g;
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        l.c("FragmentBusy", "onDestory");
        super.onDestroy();
        View view = this.f8266g;
        if (view != null) {
            view.removeCallbacks(this.J);
            this.f8266g.removeCallbacks(this.K);
            this.f8266g.removeCallbacks(this.L);
            this.f8266g.removeCallbacks(this.M);
        }
        WebView webView = this.f8268i;
        if (webView != null) {
            webView.setWebChromeClient(null);
            this.f8268i = null;
        }
        sd.d dVar = this.f8269j;
        if (dVar != null) {
            dVar.b();
        }
        this.f8275v = false;
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        j();
        ObjectAnimator objectAnimator = this.D;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        s0(false);
        this.f8274u = false;
        l.c("FragmentBusy", "setIsShowWebView: false");
        r0();
        this.E.removeMessages(1);
        p0();
        this.f8271r = null;
        this.f8270p = null;
        this.f8267h = null;
        this.f8272s = null;
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        l.c("FragmentBusy", "onDetach");
        super.onDetach();
    }

    @Override // android.app.Fragment
    public final void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        super.onMultiWindowModeChanged(z10, configuration);
        l.c("FragmentBusy", "onMultiWindowModeChanged: " + z10);
        u0(true);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        WebView webView;
        l.c("FragmentBusy", "onResume");
        super.onResume();
        if (this.f8273t && (webView = this.f8268i) != null) {
            webView.evaluateJavascript("javascript:notifyH5OnResume()", new jd.d(5));
        }
        try {
            View view = this.f8266g;
            if (view != null) {
                view.post(new db.d(this, 18));
            }
            if (g.h(this.f8262a, this.f8263b.f8219h0)) {
                ed.a.I(this.f8262a, "210", "highLightState");
            }
            g.i2(getContext(), this.f8266g);
        } catch (RuntimeException e3) {
            l.c("FragmentBusy", "RuntimeException" + e3.toString());
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        l.c("FragmentBusy", "onStart");
        if (this.f8275v) {
            this.f8275v = false;
            this.f8266g.removeCallbacks(this.J);
            this.f8266g.removeCallbacks(this.K);
            this.f8266g.removeCallbacks(this.L);
            ObjectAnimator objectAnimator = this.D;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            View view = this.f8267h;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            this.f8271r.clearAnimation();
            o0();
            t0(4);
        }
        super.onStart();
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        l.c("FragmentBusy", "onViewCreated");
        super.onViewCreated(view, bundle);
    }

    public final void p0() {
        this.C = null;
        this.f8277y = false;
        this.f8278z = false;
        this.A = false;
        this.B = false;
        View view = this.f8266g;
        if (view != null) {
            view.removeCallbacks(this.J);
            this.f8266g.removeCallbacks(this.K);
            this.f8266g.removeCallbacks(this.L);
            this.f8266g.removeCallbacks(this.M);
        }
    }

    public final void q0() {
        View view;
        WebView webView;
        j jVar;
        if (!this.f8277y || this.f8278z || !this.B || !this.A || (view = this.f8266g) == null || this.f8268i == null) {
            return;
        }
        this.f8278z = true;
        view.removeCallbacks(this.K);
        this.f8266g.removeCallbacks(this.L);
        if (this.f8266g == null || (webView = this.f8268i) == null || (jVar = this.J) == null) {
            return;
        }
        webView.postOnAnimation(new ae.c(this, 2, jVar, 4));
    }

    public final void r0() {
        boolean z10 = (this.f8274u || this.G || this.F) ? false : true;
        if (this.H != z10) {
            this.H = z10;
            EntryActivity entryActivity = this.f8263b;
            v vVar = entryActivity.f8221j0;
            if (z10) {
                entryActivity.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(vVar);
            } else {
                entryActivity.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, vVar);
            }
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject s() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("netStatus", n8.i.b(this.f8262a));
        } catch (JSONException e3) {
            dc.a.t(e3, new StringBuilder(" JSONException : "), "FragmentBusy");
        }
        return jSONObject;
    }

    public final void s0(boolean z10) {
        this.f8273t = z10;
        dc.a.q("setIsShowWebView: ", "FragmentBusy", z10);
    }

    public final void t0(int i9) {
        ViewGroup viewGroup = this.f8270p;
        if (viewGroup != null) {
            viewGroup.setVisibility(i9);
        }
        View view = this.f8271r;
        if (view != null) {
            view.setVisibility(i9);
        }
    }

    @Override // android.app.Fragment
    public final String toString() {
        return "FragmentBusy{}";
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject u() {
        String strI;
        String strF;
        String strM0;
        String strZ0;
        String str;
        String strJ;
        boolean zIsInMultiWindowMode;
        String strI2;
        String strI3;
        String strI4;
        int iF = f.v().f("update_state");
        boolean z10 = true;
        if (iF >= 1) {
            if (com.oplus.ota.shelf.g.q()) {
                strI = f.v().i("new_shelf_version");
                strI2 = g.m0();
                strI3 = g.z0();
                strI4 = h.x();
            } else {
                strI = f.v().i("new_romVer");
                strI2 = f.v().i("new_colorosVersion");
                strI3 = f.v().i("new_androidVersion");
                strI4 = f.v().i("new_otaVersion");
            }
            str = strI4;
            strZ0 = strI3;
            strM0 = strI2;
            strF = strI;
        } else {
            strI = SystemProperties.get("persist.sys.oplus.ota_ver_display", g.a());
            strF = com.oplus.ota.shelf.g.r() ? com.oplus.ota.shelf.g.f() : strI;
            strM0 = g.m0();
            strZ0 = g.z0();
            str = "";
        }
        String strQ0 = g.A1(this.f8262a) ? g.q0(this.f8262a) : g.p0(this.f8262a);
        JSONObject jSONObject = new JSONObject();
        int iF2 = f.v().f("update_state");
        try {
            if (iF2 >= 1) {
                jSONObject.put(Message.TYPE, 1);
            } else {
                jSONObject.put("isSupportJump", 1);
                jSONObject.put(Message.TYPE, 0);
            }
            jSONObject.put("androidVersion", strZ0);
            jSONObject.put("curVersion", strQ0);
            jSONObject.put("newVersion", str);
            jSONObject.put("curOSVersion", g.r0(h.k()));
            jSONObject.put("osVersion", g.j0(strM0));
            jSONObject.put("OplusOSVersion", g.k0());
            jSONObject.put("size", g.Y(this.f8262a, b.e().n()));
            jSONObject.put("romVersion", strI);
            jSONObject.put("language", g.b0(this.f8262a));
            jSONObject.put("newLanguage", g.h0());
            jSONObject.put(RequestData.TYPE_BRAND, h.c());
            jSONObject.put("darkMode", g.W0(this.f8262a));
            jSONObject.put("model", h.z());
            jSONObject.put("mode", g.D0());
            jSONObject.put("nvCarrier", h.p());
            jSONObject.put("pipelineKey", h.y());
            jSONObject.put("smallestWidth", this.f8264e);
            jSONObject.put("screenType", this.f8265f.toString());
            jSONObject.put("apiVersion", 7);
            jSONObject.put("isRTL", g.w1(this.f8262a));
            jSONObject.put("cotaVersion", f.v().j("app_show_cota_version", ""));
            jSONObject.put("bigVersion", g.Q0(this.f8262a));
            jSONObject.put("maskOtaVersion", i.v().j("mask_ota_version", h.x()));
            if (iF2 >= 1) {
                if (com.oplus.ota.shelf.g.q()) {
                    strJ = i.v().j("sota_update_list", "");
                    strI = strI;
                } else {
                    boolean zIsEmpty = TextUtils.isEmpty(i.v().j("newTasteOtaVersion", ""));
                    jSONObject.put("isSupportCombine", "1");
                    jSONObject.put("lastAndroidVer", g.z0());
                    jSONObject.put("isTasteVer", zIsEmpty);
                    strJ = "";
                    z10 = false;
                }
            } else if (com.oplus.ota.shelf.g.r()) {
                strJ = i.v().j("sota_update_success_list", "");
                strI = strI;
            } else {
                String string = Settings.Global.getString(this.f8262a.getContentResolver(), "lastOtaVer");
                String string2 = Settings.Global.getString(this.f8262a.getContentResolver(), "lastAndroidVer");
                String string3 = Settings.Global.getString(this.f8262a.getContentResolver(), "tasteVersionName");
                boolean z11 = !TextUtils.isEmpty(string3) && TextUtils.equals(string3, h.x());
                jSONObject.put("isSupportCombine", "1");
                jSONObject.put("lastOtaVer", string);
                jSONObject.put("lastAndroidVer", string2);
                jSONObject.put("isTasteVer", z11);
                strJ = "";
                z10 = false;
            }
            if (z10) {
                String strJ2 = i.v().j("sota_no_update_list", "");
                String strI5 = f.v().i("new_version_type");
                if (strI5.isEmpty()) {
                    g.L2(this.f8262a);
                    strI5 = f.v().i("new_version_type");
                }
                if (strJ2 != null && !strJ2.isEmpty()) {
                    jSONObject.put("sotaNoUpdate", new JSONArray(strJ2));
                }
                if (strJ != null && !strJ.isEmpty()) {
                    jSONObject.put("sota", new JSONArray(strJ));
                }
                jSONObject.put("versionType", strI5);
                jSONObject.put("sotaProtocolVersion", "2");
                jSONObject.put("sotaVersion", strF);
                jSONObject.put("osType", h.i());
            }
            jSONObject.put("deviceId", h.m(this.f8262a));
            jSONObject.put("updateButton", f0(iF2));
            jSONObject.put("marketName", h.o());
            jSONObject.put("deviceType", h.j());
            jSONObject.put("isExpVersion", h.I());
            jSONObject.put("highLight", g.h(this.f8262a, this.f8263b.f8219h0));
            jSONObject.put("cardHeight", g.Q(this.f8262a, this.f8265f, false));
            jSONObject.put("webViewHeight", h0());
            try {
                zIsInMultiWindowMode = this.f8263b.isInMultiWindowMode();
            } catch (Exception unused) {
                zIsInMultiWindowMode = false;
            }
            jSONObject.put("inMultiWindowMode", zIsInMultiWindowMode);
            jSONObject.put("screenHeight", g.I0(this.f8263b, this.f8266g, false));
            jSONObject.put("projectNumber", h.A());
            jSONObject.put("h5LinkVersion", 7);
            String strI6 = i.v().i("curVersionTypeId");
            String strI7 = f.v().i("versionTypeId");
            if (k.f11872h.contains(Integer.valueOf(iF))) {
                jSONObject.put("versionTypeId", strI7);
                jSONObject.put("showBetaIcon", g.J0(strI7));
            } else {
                jSONObject.put("versionTypeId", strI6);
                jSONObject.put("showBetaIcon", g.J0(strI6));
            }
            jSONObject.put("sotaProtocolVersionNew", com.oplus.ota.shelf.g.o(this.f8262a));
            if (g.V0()) {
                jSONObject.put("displaySoftVersion", strI);
            } else {
                jSONObject.put("displaySoftVersion", g.A0());
            }
            jSONObject.put("isHighEndPhone", n8.a.b(this.f8262a));
            jSONObject.put("phonePerformanceType", n8.a.a(this.f8262a));
            jSONObject.put("effectEnable", g.k1(this.f8262a));
        } catch (JSONException e3) {
            dc.a.t(e3, new StringBuilder(" JSONException : "), "FragmentBusy");
        }
        return jSONObject;
    }

    public final void u0(boolean z10) {
        boolean zIsInMultiWindowMode;
        boolean zIsInMultiWindowMode2;
        int iA = e9.a.A(this.f8262a);
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(this.f8262a);
        StringBuilder sb2 = new StringBuilder("oldSmallestScreenWidthDp = ");
        androidx.view.e.A(sb2, this.f8264e, ", newSmallestScreenWidthDp = ", iA, ",oldScreenType = ");
        sb2.append(this.f8265f);
        sb2.append(",newScreenType = ");
        sb2.append(screenUtil$ScreenTypeC);
        l.c("FragmentBusy", sb2.toString());
        if (this.f8265f != screenUtil$ScreenTypeC) {
            m0();
        }
        if (this.f8264e == iA && this.f8265f == screenUtil$ScreenTypeC && !z10) {
            try {
                zIsInMultiWindowMode2 = this.f8263b.isInMultiWindowMode();
            } catch (Exception unused) {
                zIsInMultiWindowMode2 = false;
            }
            if (!zIsInMultiWindowMode2) {
                return;
            }
        }
        this.f8264e = iA;
        this.f8265f = screenUtil$ScreenTypeC;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("smallestWidth", this.f8264e);
            jSONObject.put("screenType", this.f8265f.toString());
            jSONObject.put("webViewHeight", h0());
            jSONObject.put("screenHeight", g.I0(this.f8263b, this.f8266g, z10));
            try {
                zIsInMultiWindowMode = this.f8263b.isInMultiWindowMode();
            } catch (Exception unused2) {
                zIsInMultiWindowMode = false;
            }
            jSONObject.put("inMultiWindowMode", zIsInMultiWindowMode);
            l0(jSONObject);
        } catch (JSONException e3) {
            dc.a.t(e3, new StringBuilder(" JSONException : "), "FragmentBusy");
        }
        l.c("FragmentBusy", "FragmentBusy setScreen json string = " + jSONObject.toString());
        this.f8263b.F = false;
        WebView webView = this.f8268i;
        if (webView != null) {
            webView.evaluateJavascript("javascript:setScreen(" + jSONObject + ")", new jd.f(8));
        }
    }

    public final JSONObject v(int i9) {
        if (3 == i9 || 6 <= i9) {
            return 3 == i9 ? x0(this.f8262a.getString(R.string.btn_retry), "", -1.0f, this.f8262a.getResources().getString(R.string.download_fail_notice), String.valueOf(0)) : x0(this.f8262a.getString(R.string.btn_install), "", -1.0f, "", String.valueOf(0));
        }
        l.c("FragmentBusy", "state: " + i9 + "is wrong, not change to download result view");
        return new JSONObject();
    }

    public final void v0(int i9) {
        l.d("FragmentBusy", " setWebViewBottom bottomHeight = " + i9);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f8268i.getLayoutParams();
        layoutParams.bottomMargin = i9;
        this.f8268i.setLayoutParams(layoutParams);
    }

    public final void w0() {
        s0(false);
        p0();
        e eVar = this.E;
        if (eVar != null) {
            eVar.removeMessages(1);
        }
        o0();
        t0(0);
        k0(g.l1(this.f8263b));
    }

    public final JSONObject x0(String str, String str2, float f3, String str3, String str4) {
        String str5;
        JSONObject jSONObject = new JSONObject();
        if (f3 == -1.0f) {
            str5 = "";
        } else {
            try {
                str5 = new DecimalFormat("##0.0", DecimalFormatSymbols.getInstance(Locale.US)).format(f3);
            } catch (Exception e3) {
                l.e("FragmentBusy", "Error formatting progress: " + e3.getMessage(), e3);
                str5 = "0";
            }
        }
        try {
            jSONObject.put("positiveButton", str);
            jSONObject.put("negativeButton", str2);
            jSONObject.put("progress", str5);
            jSONObject.put("noticeContent", str3);
            jSONObject.put("positiveButtonState", str4);
        } catch (JSONException e10) {
            dc.a.t(e10, new StringBuilder(" JSONException : "), "FragmentBusy");
        }
        if (this.f8273t && !TextUtils.isEmpty(str3)) {
            this.f8263b.runOnUiThread(new p000if.c(5, this, str3));
        }
        return jSONObject;
    }

    @Override // jd.g0
    public final void y(int i9) {
        View view = this.f8266g;
        if (view == null) {
            return;
        }
        view.post(new com.google.android.material.appbar.f(this, i9, 3));
    }

    public final void y0(int i9) {
        if (this.f8262a == null || !isAdded() || !isResumed()) {
            l.i("FragmentBusy", "onStateChanged skip, added=" + isAdded() + " resumed=" + isResumed() + " state=" + i9);
            return;
        }
        JSONObject jSONObjectF0 = f0(i9);
        dc.a.m(i9, "updateH5ForState before eval, state=", "FragmentBusy");
        WebView webView = this.f8268i;
        if (webView == null) {
            l.c("FragmentBusy", "mWebView = null");
            return;
        }
        webView.evaluateJavascript("javascript:updateButton(" + jSONObjectF0 + ")", new jd.f(7));
    }
}
