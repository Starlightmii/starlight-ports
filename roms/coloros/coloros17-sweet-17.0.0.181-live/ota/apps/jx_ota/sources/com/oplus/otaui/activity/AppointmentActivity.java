package com.oplus.otaui.activity;

import a2.a0;
import android.app.FragmentTransaction;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.f;
import androidx.appcompat.app.n;
import androidx.appcompat.app.v;
import androidx.core.view.k0;
import androidx.core.view.t0;
import androidx.fragment.app.h0;
import androidx.view.result.c;
import com.allawn.cryptography.Session;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.model.RequestData;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.backup.sdk.common.plugin.BRPluginConfig;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.common.ScreenUtil$ScreenType;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.os.OplusBuild;
import com.oplus.ota.R;
import com.oplus.ota.service.IOTAUICtrl;
import com.oplus.ota.service.OTAService;
import com.oplus.otaui.activity.fragment.FragmentLoadingForAppointment;
import com.oplus.otaui.web.js.d;
import com.oplus.otaui.web.js.h;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.ILogoutCallback;
import com.platform.usercenter.common.constants.AccountLoginStatus;
import ed.a;
import hd.b;
import ic.i;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import jd.e;
import jd.j;
import jd.k;
import jd.l;
import jd.m;
import n8.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AppointmentActivity extends BaseActivity implements d {
    public static final /* synthetic */ int m0 = 0;
    public AppointmentActivity H;
    public sd.d I;
    public COUIToolbar J;
    public AppBarLayout K;
    public RelativeLayout L;
    public String O;
    public int P;
    public ScreenUtil$ScreenType Q;
    public boolean R;
    public final f S;
    public long T;
    public FragmentLoadingForAppointment U;
    public b9.d V;
    public boolean W;
    public m X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Uri f8201a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public h f8202b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public c f8203c0;
    public a8.d d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f8204e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f8205f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f8206g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final e f8207h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public IOTAUICtrl f8208i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final j f8209j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final l f8210k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final jd.c f8211l0;
    public final SparseArray G = new SparseArray();
    public TextView M = null;
    public EffectiveAnimationView N = null;

    /* JADX WARN: Type inference failed for: r1v3, types: [jd.e] */
    public AppointmentActivity() {
        f fVar = new f(1);
        fVar.f424b = null;
        fVar.f424b = new WeakReference(this);
        this.S = fVar;
        this.T = 0L;
        this.U = null;
        this.W = false;
        this.Z = 0;
        this.f8205f0 = false;
        this.f8206g0 = false;
        this.f8207h0 = new ILogoutCallback() { // from class: jd.e
            @Override // com.platform.usercenter.account.ams.ILogoutCallback
            public final void onLogout() {
                this.f10462a.f8206g0 = false;
                n8.l.c("AppointmentActivity", "account logout, reset session authorized");
            }
        };
        this.f8208i0 = null;
        this.f8209j0 = new j(this);
        this.f8210k0 = new l(this);
        this.f8211l0 = new jd.c(this, 1);
    }

    @Override // com.oplus.otaui.web.js.d
    public final boolean B() {
        return ic.f.f9938f.e(-1, "update_state") > 1;
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject C() {
        JSONObject jSONObject = new JSONObject();
        try {
            boolean z10 = AcAccountManager.getAccountLoginStatus() == AccountLoginStatus.LOGIN;
            jSONObject.put("isLoginOPAccount", z10);
            n8.l.c("AppointmentActivity", "isLoginOPAccount from H5, loggedIn=" + z10);
        } catch (JSONException e3) {
            n8.l.c("AppointmentActivity", "isLoginOPAccount JSONException : " + e3.getMessage());
        }
        return jSONObject;
    }

    @Override // com.oplus.otaui.web.js.d
    public final void D() {
        n8.l.c("AppointmentActivity", "jumpToPrivacyPolicy");
        Intent intent = new Intent("com.oplus.bootreg.activity.statementpage");
        intent.setPackage("com.coloros.bootreg");
        intent.putExtra("statement_intent_flag", 2);
        intent.setFlags(268435456);
        this.H.startActivity(intent);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void E(JSONObject jSONObject) {
        if (jSONObject == null) {
            n8.l.c("AppointmentActivity", "jsonObject is null");
            return;
        }
        String strOptString = jSONObject.optString("recruit_show", "");
        String strOptString2 = jSONObject.optString("number", "");
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("recruit_show", strOptString);
        if (!TextUtils.isEmpty(strOptString2)) {
            arrayMap.put("number", strOptString2);
        }
        AppointmentActivity appointmentActivity = this.H;
        a.g(arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report recruitInfoFeedback: "), "DcsUtil", "2002").onCommon(appointmentActivity, "ota_report", "recruit_info_feedback", arrayMap);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void G() {
        z0();
        super.finish();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void H(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        n8.l.c("AppointmentActivity", "updateRecruitStateInfo : " + jSONObject);
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("recruitObject")) == null) {
            return;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        String string = "";
        String string2 = "";
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject2 == null) {
                    return;
                }
                if ("closedBeta".equalsIgnoreCase(next)) {
                    string2 = jSONObjectOptJSONObject2.toString();
                }
                if ("publicBeta".equalsIgnoreCase(next)) {
                    string = jSONObjectOptJSONObject2.toString();
                }
            }
        }
        String strI = i.f9941f.i("curVersionTypeId");
        AppointmentActivity appointmentActivity = this.H;
        if (appointmentActivity == null) {
            String str = g.f11863a;
            n8.l.i("CommonUtil", "parseAndUpdateRecruitState context is null");
            return;
        }
        int iJ0 = g.J0(strI);
        if (iJ0 == 0) {
            Settings.Secure.putString(appointmentActivity.getContentResolver(), "closedBeta", string2);
            Settings.Secure.putString(appointmentActivity.getContentResolver(), "publicBeta", string);
        } else if (iJ0 == 2) {
            Settings.Secure.putString(appointmentActivity.getContentResolver(), "closedBeta", string2);
        } else {
            if (iJ0 != 3) {
                return;
            }
            Settings.Secure.putString(appointmentActivity.getContentResolver(), "publicBeta", string);
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void I(JSONObject jSONObject) {
        if (g.B1()) {
            n8.l.c("AppointmentActivity", "sell mode prohibit check taste version");
            w0(0);
            return;
        }
        int iOptInt = jSONObject.optInt("triggerRecruitType");
        a.I(this.H, "47", "tasteQueryNewVer");
        Settings.Global.putInt(this.H.getContentResolver(), "oplus.ota.hasCheckUpdate", 0);
        if (iOptInt == 1) {
            int iE = ic.f.f9938f.e(-1, "update_state");
            Intent intent = getIntent();
            if (intent != null ? intent.getBooleanExtra("isTasteShowVerInfo", false) : false) {
                if (iE > 1) {
                    w0(0);
                    return;
                }
            } else if (iE >= 1) {
                w0(0);
                return;
            }
            i.f9941f.p("taste", true);
        }
        Intent intent2 = new Intent("oplus.intent.ota.OTA_CHECK_NEW_VERSION_UPDATE");
        intent2.addFlags(268435456);
        intent2.setPackage("com.oplus.ota");
        getApplicationContext().sendBroadcast(intent2, "oplus.permission.OPLUS_COMPONENT_SAFE");
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject K(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            String string = jSONObject.toString();
            ArrayList arrayList = dd.a.f8590a;
            Session sessionA = id.a.a();
            try {
                String strT = dd.a.t(string, sessionA);
                id.a.i(sessionA);
                jSONObject2.put(Constants.BODY, strT);
            } catch (Throwable th) {
                id.a.i(sessionA);
                throw th;
            }
        } catch (Exception e3) {
            n8.l.c("AppointmentActivity", e3.getMessage());
        }
        return jSONObject2;
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject L(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                ArrayList arrayList = dd.a.f8590a;
                Session sessionA = id.a.a();
                try {
                    String strT = dd.a.t(string, sessionA);
                    id.a.i(sessionA);
                    jSONObject2.put(next, strT);
                } catch (Throwable th) {
                    id.a.i(sessionA);
                    throw th;
                }
            } catch (Exception e3) {
                n8.l.c("AppointmentActivity", e3.getMessage());
            }
        }
        return jSONObject2;
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject M() {
        byte b4 = 4;
        String str = g.f11863a;
        String str2 = b.D;
        str2.getClass();
        switch (str2) {
            case "CN":
                b4 = 0;
                break;
            case "IN":
                b4 = 1;
                break;
            case "RU":
                break;
            case "SG":
                b4 = 3;
                break;
            case "VN":
                b4 = 2;
                break;
            default:
                b4 = -1;
                break;
        }
        boolean z10 = (TextUtils.isEmpty(str2) || b4 == -1) ? false : true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isSupport", z10);
        } catch (JSONException e3) {
            n8.l.c("AppointmentActivity", e3.getMessage());
        }
        return jSONObject;
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject N() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCurrentAccountAuthorizationed", this.f8206g0);
            n8.l.c("AppointmentActivity", "isCurrentAccountAuthorizationed from H5, authorized=" + this.f8206g0);
        } catch (JSONException e3) {
            n8.l.c("AppointmentActivity", "isCurrentAccountAuthorizationed JSONException : " + e3.getMessage());
        }
        return jSONObject;
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject O() {
        int iB0 = g.B0(this.H);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("statusBarHeight", iB0);
            jSONObject.put("navigationBarHeight", g.T1(this.f8204e0, this.H));
        } catch (JSONException e3) {
            n8.l.c("AppointmentActivity", e3.getMessage());
        }
        return jSONObject;
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject R(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            String strOptString = jSONObject.optString("groupLink");
            boolean zT0 = g.T0(this.H, jSONObject.optString("apkPackageName"));
            jSONObject2.put("isAppInstalled", zT0);
            if (zT0) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(strOptString));
                startActivity(intent);
            }
        } catch (JSONException e3) {
            n8.l.c("AppointmentActivity", e3.getMessage());
        }
        return jSONObject2;
    }

    @Override // com.oplus.otaui.web.js.d
    public final void T(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent(this.H, (Class<?>) AgreementActivity.class);
        intent.putExtra("agreementUrl", str);
        startActivityForResult(null, intent, DataTypeConstants.USER_ACTION, null);
        this.Z = 0;
    }

    @Override // com.oplus.otaui.web.js.d
    public final void U() {
        WebView webView;
        n8.l.c("AppointmentActivity", "showWebView");
        sd.d dVar = this.I;
        if (dVar == null || (webView = dVar.f13070a) == null || webView.getVisibility() == 0) {
            return;
        }
        n8.l.c("AppointmentActivity", "set webview visible");
        o9.e eVarK0 = k0();
        if (eVarK0 != null) {
            eVarK0.x();
        }
        this.L.setBackgroundColor(a8.e.v(R.attr.couiColorBackgroundWithCard, this));
        this.I.f13070a.setVisibility(0);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void X() {
        n8.l.c("AppointmentActivity", "jumpToUserAgreement");
        Intent intent = new Intent("com.oplus.bootreg.activity.statementpage");
        intent.setPackage("com.coloros.bootreg");
        intent.putExtra("statement_intent_flag", 1);
        intent.setFlags(268435456);
        this.H.startActivity(intent);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void Y(String str) {
        n8.l.h("AppointmentActivity", "log from webview: " + str, null);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void Z(String str, String str2, String str3) {
        w1.e eVar = new w1.e(this.H, 2131820873);
        eVar.t(str);
        eVar.r(true, b3.d.f2616a);
        k kVar = new k(this, 0);
        androidx.appcompat.app.e eVar2 = (androidx.appcompat.app.e) eVar.f477b;
        eVar2.f408l = str2;
        eVar2.f409m = kVar;
        eVar.D = true;
        eVar.f(str3, new hd.m(3));
        eVar.E();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void a0() {
        i.f9941f.p("recruit_account_info_agreed", true);
        this.f8206g0 = true;
        n8.l.c("AppointmentActivity", "agreeAccountInfo from H5, persisted=true");
    }

    @Override // com.oplus.otaui.web.js.d
    public final void b0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void c() {
        n8.l.c("AppointmentActivity", "jumpToMainUI");
        Intent intent = new Intent(this.H, (Class<?>) EntryActivity.class);
        intent.setFlags(32768);
        this.H.startActivity(intent);
        finish();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void c0(String str) {
        Toast.makeText(this, str, 0).show();
    }

    @Override // com.oplus.otaui.web.js.d
    public final boolean d() {
        return n8.i.c(this.H);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void e(int i9) {
        n8.l.c("AppointmentActivity", "setNotifyState from H5, state: " + i9);
        if (Settings.Global.getInt(getContentResolver(), "can_notice_recruit", 0) != i9) {
            OTAService.P(this.H, "6", null);
        }
        Settings.Global.putInt(getContentResolver(), "can_notice_recruit", i9);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void f() {
        try {
            startActivity(new Intent(this, (Class<?>) OtaFeedbackActivity.class));
        } catch (ActivityNotFoundException e3) {
            n8.l.d("AppointmentActivity", "openFeedback fail，" + e3.getMessage());
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        n8.l.c("AppointmentActivity", "onOptionsItemSelected: action back");
        sd.d dVar = this.I;
        if (dVar == null || !dVar.f13070a.canGoBack()) {
            super.finish();
        } else {
            this.I.a("javascript:onClickLeft()");
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject g(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(Constants.BODY, id.c.c(dd.a.q(jSONObject.getString(Constants.BODY)).getBytes()));
        } catch (Exception e3) {
            n8.l.c("AppointmentActivity", e3.getMessage());
        }
        return jSONObject2;
    }

    @Override // com.oplus.otaui.web.js.d
    public final JSONObject getVersionCode() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Fields.VERSION_CODE, this.Y);
        } catch (JSONException e3) {
            n8.l.c("AppointmentActivity", e3.getMessage());
        }
        return jSONObject;
    }

    @Override // com.oplus.otaui.web.js.d
    public final void h(boolean z10) {
        if (!z10) {
            f fVar = this.S;
            if (fVar != null) {
                fVar.removeCallbacks(this.f8211l0);
            }
            FragmentLoadingForAppointment fragmentLoadingForAppointment = this.U;
            if (fragmentLoadingForAppointment != null && fragmentLoadingForAppointment.isAdded()) {
                n8.l.c("AppointmentActivity", "try to dismissFragment ....FragmentLoadingForAppointment{}");
                FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentLoadingForAppointment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            return;
        }
        if (isFinishing()) {
            f fVar2 = this.S;
            if (fVar2 != null) {
                fVar2.removeCallbacks(this.f8211l0);
            }
            n8.l.c("AppointmentActivity", "activity is finishing...");
            return;
        }
        FragmentLoadingForAppointment fragmentLoadingForAppointment2 = this.U;
        if (fragmentLoadingForAppointment2 != null && !fragmentLoadingForAppointment2.isAdded()) {
            n8.l.c("AppointmentActivity", "try to showFragment ....FragmentLoadingForAppointment{}");
            FragmentTransaction fragmentTransactionBeginTransaction2 = getFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction2.replace(R.id.fragment_place, fragmentLoadingForAppointment2);
            fragmentTransactionBeginTransaction2.show(fragmentLoadingForAppointment2);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        }
        f fVar3 = this.S;
        if (fVar3 != null) {
            fVar3.postDelayed(this.f8211l0, 20000L);
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void i() {
        n8.l.c("AppointmentActivity", "requestAccountAuthorization from H5");
        if (!hg.c.E(this.H) && AcAccountManager.getClient("30477429") == null) {
            x0(-1, 0, "");
        } else {
            if (this.f8208i0 == null) {
                this.G.put(1000, "cache_query_account_info");
                return;
            }
            x0(0, 0, "");
            AcAccountManager.getClient("30477429").login(this.H, true, new jd.g(this));
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void l(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(Message.TYPE);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        strOptString.getClass();
        if (strOptString.equals("tasteUpgradeNow")) {
            a.I(this.H, "46", "tasteShowVerInfo");
            OTAService.P(this.H, "1", null);
            Intent intent = new Intent(this.H, (Class<?>) EntryActivity.class);
            intent.setFlags(32768);
            intent.putExtra("isTasteShowVerInfo", true);
            this.H.startActivity(intent);
            finish();
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void o(String str, String str2, String str3) {
        w1.e eVar = new w1.e(this.H, 2131820878);
        eVar.C(str);
        eVar.t(str2);
        eVar.r(true, b3.d.f2616a);
        eVar.f(str3, new k(this, 1));
        eVar.E();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i9, int i10, Intent intent) {
        super.onActivityResult(i9, i10, intent);
        if (i9 == 1001) {
            u0();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i9 = Settings.Global.getInt(getContentResolver(), "oplus_system_folding_mode", -1);
        boolean zJ = n8.h.J();
        boolean z10 = this.F;
        n8.l.c("AppointmentActivity", "onConfigurationChanged, isFlip:" + zJ + ", folderState:" + i9 + ", isFoldedChange:" + z10 + ", isTableDevice:" + this.R);
        if (zJ) {
            n8.l.c("AppointmentActivity", "flip device, do not answer onConfigurationChanged");
            return;
        }
        if (i9 == -1 && !this.R) {
            n8.l.c("AppointmentActivity", "device is not foldable, do not answer onConfigurationChanged");
            return;
        }
        if (!z10 && i9 != 1 && !this.R) {
            n8.l.c("AppointmentActivity", "no foldedChange, do not answer onConfigurationChanged");
            return;
        }
        int iE = e9.a.E(this.H);
        ScreenUtil$ScreenType screenUtil$ScreenTypeC = e9.a.C(this.H);
        StringBuilder sb2 = new StringBuilder("oldSmallestScreenWidthDp = ");
        androidx.view.e.A(sb2, this.P, ", newSmallestScreenWidthDp = ", iE, ",oldScreenType = ");
        sb2.append(this.Q);
        sb2.append(",newScreenType = ");
        sb2.append(screenUtil$ScreenTypeC);
        n8.l.c("AppointmentActivity", sb2.toString());
        if (this.P == iE && this.Q == screenUtil$ScreenTypeC) {
            return;
        }
        this.P = iE;
        this.Q = screenUtil$ScreenTypeC;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("smallestWidth", this.P);
            jSONObject.put("screenType", this.Q);
        } catch (JSONException e3) {
            dc.a.t(e3, new StringBuilder("setScreen JSONException : "), "AppointmentActivity");
        }
        n8.l.c("AppointmentActivity", "setScreen json string = " + jSONObject.toString());
        WebView webView = this.I.f13070a;
        if (webView != null) {
            webView.evaluateJavascript("javascript:setScreen(" + jSONObject + ")", new jd.f(1));
        }
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        byte b4;
        int i9 = 6;
        int i10 = -1;
        int i11 = 1;
        int i12 = 2;
        int i13 = 0;
        super.onCreate(bundle);
        setContentView(R.layout.appointment_activity);
        this.H = this;
        TextView textView = (TextView) findViewById(R.id.info_nowifi);
        this.M = textView;
        textView.setVisibility(8);
        this.N = (EffectiveAnimationView) findViewById(R.id.img);
        this.L = (RelativeLayout) findViewById(R.id.root);
        this.N.setVisibility(8);
        this.P = e9.a.E(this.H);
        this.Q = e9.a.C(this.H);
        this.R = n8.h.O();
        this.U = new FragmentLoadingForAppointment();
        this.O = b.d;
        b9.d dVar = new b9.d(this, new Handler(), 3);
        this.V = dVar;
        ContentResolver contentResolver = this.H.getContentResolver();
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Settings.Global.getUriFor("oplus.ota.hasCheckUpdate"), false, dVar);
        }
        m mVar = new m(this, new Handler(), i13);
        this.X = mVar;
        AppointmentActivity appointmentActivity = this.H;
        mVar.f10479b = appointmentActivity;
        ContentResolver contentResolver2 = appointmentActivity.getContentResolver();
        if (contentResolver2 != null) {
            contentResolver2.registerContentObserver(Settings.System.getUriFor("DarkMode_BackgroundMaxL_System"), false, mVar);
        }
        n8.l.c("AppointmentActivity", "url = " + this.O);
        if (hg.c.E(this.H)) {
            this.Y = 6;
        } else {
            this.Y = 3;
        }
        this.O += "?uLang=" + g.b0(this.H) + "&newLanguage=" + g.h0() + "&colorOSVersion=" + g.l0(OplusBuild.VERSION.RELEASE) + "&clientVersionCode=" + n8.h.x() + "&androidVersion=" + Build.VERSION.RELEASE + "&brand=" + n8.h.c() + "&productName=" + n8.h.z() + "&versionCode=" + this.Y;
        String str = b.D;
        str.getClass();
        switch (str) {
            case "CN":
                b4 = 0;
                break;
            case "IN":
                b4 = 1;
                break;
            case "RU":
                b4 = 4;
                break;
            case "SG":
                b4 = 3;
                break;
            case "VN":
                b4 = 2;
                break;
            default:
                b4 = -1;
                break;
        }
        if (!TextUtils.isEmpty(str) && b4 != -1) {
            AppointmentActivity appointmentActivity2 = this.H;
            String str2 = b.D;
            str2.getClass();
            switch (str2) {
                case "CN":
                    i10 = 0;
                    break;
                case "IN":
                    i10 = 1;
                    break;
                case "RU":
                    i10 = 4;
                    break;
                case "SG":
                    i10 = 3;
                    break;
                case "VN":
                    i10 = 2;
                    break;
            }
            FeedbackHelper.setDataSavedCountry(i10);
            FeedbackHelper.setNetworkUserAgree(true);
            if (n8.h.O()) {
                FeedbackHelper.getInstance(appointmentActivity2).setCommonOrientationType(2);
            }
            FeedbackHelper.setUserPrivacyBehaviorAgree(true, false);
            if (TextUtils.isEmpty(hd.f.f9661a) && appointmentActivity2 != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    new Thread(new n(appointmentActivity2, i9)).start();
                } else {
                    hd.f.b(appointmentActivity2);
                }
            }
            FeedbackHelper.setId(hd.f.f9661a);
        }
        t0();
        getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new v(this, i11));
        RelativeLayout relativeLayout = this.L;
        androidx.window.area.c cVar = new androidx.window.area.c(this, 10);
        WeakHashMap weakHashMap = t0.f1408a;
        k0.u(relativeLayout, cVar);
        this.f8203c0 = this.f317i.c("activity_rq#" + this.f316h.getAndIncrement(), this, new h0(i12), new jd.i(this));
        AcAccountManager.registerLogoutCallback(this.f8207h0);
    }

    @Override // com.oplus.otaui.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        n8.l.c("AppointmentActivity", "onDestroy().");
        h(false);
        AppointmentActivity appointmentActivity = this.H;
        if (appointmentActivity != null) {
            appointmentActivity.getContentResolver().unregisterContentObserver(this.V);
            this.H.getContentResolver().unregisterContentObserver(this.X);
        }
        IOTAUICtrl iOTAUICtrl = this.f8208i0;
        if (iOTAUICtrl != null) {
            try {
                iOTAUICtrl.unRegisterRecruitObserver(hashCode());
            } catch (RemoteException e3) {
                n8.l.c("AppointmentActivity", e3.getMessage());
            }
        }
        unbindService(this.f8209j0);
        n8.l.c("AppointmentActivity", "unbindService");
        sd.d dVar = this.I;
        if (dVar != null) {
            dVar.b();
        }
        h hVar = this.f8202b0;
        if (hVar != null) {
            hVar.f8347e.shutdownNow();
        }
        this.f8206g0 = false;
        AcAccountManager.unregisterLogoutCallback(this.f8207h0);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        sd.d dVar;
        WebView webView;
        super.onNewIntent(intent);
        n8.l.c("AppointmentActivity", "onNewIntent");
        setIntent(intent);
        if (!"EntryActivity".equals(intent.getStringExtra("from")) || (dVar = this.I) == null || (webView = dVar.f13070a) == null) {
            return;
        }
        webView.evaluateJavascript("javascript:refreshCheck()", new jd.d(0));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        n8.l.c("AppointmentActivity", "onOptionsItemSelected: ");
        if (menuItem.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        n8.l.c("AppointmentActivity", "onPause().");
        super.onPause();
        if (isFinishing()) {
            n8.l.c("AppointmentActivity", "onPause() finishing.");
            if (this.I != null) {
                h(false);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        int i9;
        WebView webView;
        this.T = System.currentTimeMillis();
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.getBooleanExtra("enter_recruit_from_notification", false)) {
                hd.g gVarJ = hd.g.j(this.H);
                gVarJ.getClass();
                n8.l.c("NotificationHelper", "cancel the appointment Notification");
                ((NotificationManager) gVarJ.f9669i).cancel(1987923);
                i9 = 2;
            } else {
                i9 = 1;
            }
            String stringExtra = intent.getStringExtra("enter_from");
            if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals("otaCard")) {
                n8.l.c("AppointmentActivity", "enter ota from otaCard");
                i9 = 5;
            }
        } else {
            i9 = 1;
        }
        AppointmentActivity appointmentActivity = this.H;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("enter_from", String.valueOf(i9));
        a.g(arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report enter recruit page: "), "DcsUtil", "2002").onCommon(appointmentActivity, "ota_report", "enter_recruit_page", arrayMap);
        i.f9941f.r(i.f9941f.e(0, "enter_recruit_page_number") + 1, "enter_recruit_page_number");
        g.f(-3, this.H);
        if (this.W) {
            t0();
        }
        sd.d dVar = this.I;
        if (dVar != null && (webView = dVar.f13070a) != null) {
            webView.invalidate();
        }
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        if (this.f8208i0 == null) {
            r0();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.T) / 1000;
        AppointmentActivity appointmentActivity = this.H;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("stay_time", String.valueOf(jCurrentTimeMillis));
        a.g(arrayMap);
        dc.a.d(arrayMap, new StringBuilder("report quit recruit page: "), "DcsUtil", "2002").onCommon(appointmentActivity, "ota_report", "quit_recruit_page", arrayMap);
        super.onStop();
    }

    @Override // com.oplus.otaui.web.js.d
    public final void p(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("OperationType");
        String strOptString = jSONObject.optString("recruitActivityID");
        String strOptString2 = jSONObject.optString("versionType");
        if (!TextUtils.isEmpty(strOptString2)) {
            try {
                strOptString = new JSONObject(Settings.Secure.getString(this.H.getContentResolver(), strOptString2)).optString("recruitActivityID");
            } catch (JSONException e3) {
                dc.a.t(e3, new StringBuilder("jumpToInteract JSONException : "), "AppointmentActivity");
            }
        }
        Intent intent = new Intent("com.oplus.operationManual.CUSTOM_LAUNCH");
        intent.setClassName("com.coloros.operationManual", "com.coloros.operationManual.feedbackandtips.view.activity.MainActivity");
        intent.addFlags(268435456);
        intent.putExtra("activity_id", strOptString);
        intent.putExtra("OperationType", iOptInt);
        startActivity(intent);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void q(String str) {
        String string = Settings.Global.getString(this.H.getContentResolver(), "recordOtaRecruitAid");
        if (string == null) {
            string = "";
        }
        if (!string.equals(TextUtils.isEmpty(str) ? "" : str)) {
            g.r();
        }
        g.G2(this.H, str);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void r() {
        Intent accountSettingIntent;
        AppointmentActivity appointmentActivity = this.H;
        if (appointmentActivity == null || (accountSettingIntent = AcAccountManager.getAccountSettingIntent(appointmentActivity)) == null) {
            return;
        }
        n8.l.c("AppointmentActivity", "logoutOPAccount from H5");
        this.H.startActivity(accountSettingIntent);
    }

    public final void r0() {
        n8.l.c("AppointmentActivity", "bindRecruitService");
        ComponentName componentName = new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService");
        Intent intent = new Intent();
        intent.setComponent(componentName);
        bindService(intent, this.f8209j0, 1);
    }

    public final void s0() {
        if (this.f8201a0 != null) {
            try {
                try {
                    getContentResolver().delete(this.f8201a0, null, null);
                    n8.l.c("AppointmentActivity", "Successfully deleted shared image: " + this.f8201a0);
                } catch (Exception e3) {
                    n8.l.d("AppointmentActivity", "Failed to delete shared image: " + e3.getMessage());
                }
            } finally {
                this.f8201a0 = null;
            }
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void t(String str) {
        this.J.setTitle(str);
        this.J.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
    }

    public final void t0() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R.id.ver_toolbar);
        this.J = cOUIToolbar;
        cOUIToolbar.setTitle(R.string.appointment_label);
        this.J.setBackgroundColor(a8.e.v(R.color.new_background_color, this.H));
        this.J.setTitleTextColor(getResources().getColor(R.color.coui_toolbar_title_text_color));
        this.J.setNavigationIcon(R.drawable.coui_back_arrow);
        this.J.setNavigationOnClickListener(new a0(this, 11));
        m0(this.J);
        e9.a.c0(this);
        sd.d dVar = new sd.d(this);
        this.I = dVar;
        WebSettings settings = dVar.f13070a.getSettings();
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        h hVar = new h(this.H, this, this.I.f13070a);
        this.f8202b0 = hVar;
        this.I.f13070a.addJavascriptInterface(hVar, "AndroidBridge");
        this.I.d = new androidx.core.view.h(this);
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.ver_oplusAppBarLayout);
        this.K = appBarLayout;
        appBarLayout.setBackground(null);
        ImageView imageViewC0 = g.C0(this);
        this.K.addView(imageViewC0, 0, imageViewC0.getLayoutParams());
        View viewFindViewById = findViewById(R.id.divider_line);
        if (getResources().getBoolean(R.bool.is_immersive_theme)) {
            viewFindViewById.setVisibility(8);
        }
        if (!n8.i.c(this.H)) {
            v0();
            return;
        }
        o9.e eVarK0 = k0();
        if (eVarK0 != null) {
            eVarK0.x();
        }
        this.L.post(new db.d(this, 14));
        h(true);
        this.W = false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0140  */
    /* JADX WARN: Code duplicated, block: B:42:0x015e  */
    @Override // com.oplus.otaui.web.js.d
    public final JSONObject u() {
        String strH;
        JSONObject jSONObject = new JSONObject();
        try {
            int i9 = 2;
            jSONObject.put(DcsCompatEventConverter.KEY_APP_VERSION, 2);
            jSONObject.put("otaVersion", n8.h.x());
            jSONObject.put("prjNum", n8.h.A());
            jSONObject.put("model", n8.h.z());
            String strA = hd.f.a(this.H);
            String strV0 = g.v0(strA);
            Session sessionA = id.a.a();
            try {
                try {
                    strA = dd.a.t(strA, sessionA);
                    strH = id.a.h(sessionA);
                    id.a.i(sessionA);
                } catch (Exception e3) {
                    n8.l.c("AppointmentActivity", e3.getMessage());
                    id.a.i(sessionA);
                    strH = "";
                }
                jSONObject.put("uLang", g.b0(this.H));
                jSONObject.put("newLanguage", g.h0());
                jSONObject.put("romVersion", n8.h.D());
                jSONObject.put("androidVersion", n8.h.a());
                jSONObject.put("colorOSVersion", g.l0(OplusBuild.VERSION.RELEASE));
                jSONObject.put("token", "");
                jSONObject.put("mode", g.D0());
                jSONObject.put(RequestData.TYPE_BRAND, n8.h.c());
                jSONObject.put("darkMode", g.W0(this.H));
                jSONObject.put("rsaVersion", "3");
                jSONObject.put(BRPluginConfig.VERSION, "3");
                jSONObject.put("x-otci-deviceId", strV0);
                jSONObject.put("x-otci-cipherInfo", strH);
                jSONObject.put("smallestWidth", this.P);
                jSONObject.put("screenType", this.Q.toString());
                jSONObject.put("nvCarrier", n8.h.p());
                jSONObject.put("apiVersion", 8);
                jSONObject.put("isRTL", g.w1(this.H));
                try {
                    jSONObject.put(Fields.VERSION_CODE, this.H.getPackageManager().getPackageInfo(this.H.getPackageName(), 0).getLongVersionCode());
                } catch (PackageManager.NameNotFoundException e10) {
                    e10.printStackTrace();
                }
                jSONObject.put("versionTypeId", i.f9941f.i("curVersionTypeId"));
                Intent intent = getIntent();
                boolean booleanExtra = intent != null ? intent.getBooleanExtra("isTasteShowVerInfo", false) : false;
                int iE = ic.f.f9938f.e(-1, "update_state");
                boolean z10 = true;
                if (booleanExtra) {
                    if (iE > 1) {
                        if (!g.G1(true)) {
                            i9 = 1;
                        }
                    } else if (ic.f.f9938f.c("taste_version_limit", false)) {
                        i9 = 3;
                    } else {
                        i9 = 0;
                    }
                } else if (iE >= 1) {
                    if (!g.G1(true)) {
                        i9 = 1;
                    }
                } else if (ic.f.f9938f.c("taste_version_limit", false)) {
                    i9 = 3;
                } else {
                    i9 = 0;
                }
                jSONObject.put(Message.TYPE, i9);
                jSONObject.put("recruitNotifyState", Settings.Global.getInt(getContentResolver(), "can_notice_recruit", 0));
                jSONObject.put("isExpVersion", n8.h.I());
                String string = Settings.Global.getString(this.H.getContentResolver(), "tasteVersionName");
                jSONObject.put("isTaste", (string == null || string.isEmpty()) ? false : true);
                jSONObject.put("displayVerName", string);
                jSONObject.put("marketName", Base64.getEncoder().encodeToString(n8.h.o().getBytes(StandardCharsets.UTF_8)));
                jSONObject.put("phonePerformanceType", n8.a.a(this.H));
                jSONObject.put("effectEnable", g.k1(this.H));
                jSONObject.put("isUnlocked", !g.X0());
                jSONObject.put("isRooted", g.Y0(this.H));
                if (AcAccountManager.getAccountLoginStatus() != AccountLoginStatus.LOGIN) {
                    z10 = false;
                }
                jSONObject.put("isLoginOPAccount", z10);
                jSONObject.put("agreeAccountInfo", i.f9941f.c("recruit_account_info_agreed", false));
                jSONObject.put("confidentialOSVersion", n8.h.q());
                jSONObject.put("firstApiLevel", n8.h.l());
                jSONObject.put("curOSVersion", g.r0(n8.h.k()));
                n8.l.h("AppointmentActivity", "AppointmentActivity json string = " + jSONObject.toString(), null);
                jSONObject.put(Fields.IMEI_FIELD, strA);
            } catch (Throwable th) {
                id.a.i(sessionA);
                throw th;
            }
        } catch (JSONException e11) {
            n8.l.c("AppointmentActivity", e11.getMessage());
            n8.l.d("AppointmentActivity", "AppointmentActivityAppointmentActivity JSONException.");
        }
        return jSONObject;
    }

    public final void u0() {
        int i9 = this.Z;
        if (i9 > 2) {
            n8.l.d("AppointmentActivity", "Max retries reached. Stopping retries.");
        } else {
            this.Z = i9 + 1;
            this.S.post(new jd.c(this, 0));
        }
    }

    public final void v0() {
        n8.l.c("AppointmentActivity", "no available net!!!");
        this.M.setVisibility(0);
        sd.d dVar = this.I;
        if (dVar != null) {
            dVar.f13070a.setVisibility(8);
        }
        this.M.setText(getString(R.string.no_network_connect_str));
        if (g.W0(this.H)) {
            n8.l.c("AppointmentActivity", " isDarkMode : " + g.W0(this.H) + " , set imageView alpha");
            this.N.setAnimation(R.raw.no_connection_dark);
        } else {
            this.N.setAnimation(R.raw.no_connection);
        }
        this.N.d();
        this.N.setVisibility(0);
        h(false);
    }

    @Override // com.oplus.otaui.web.js.d
    public final void w() {
        n8.l.c("AppointmentActivity", "updateRecruitState from H5");
        IOTAUICtrl iOTAUICtrl = this.f8208i0;
        if (iOTAUICtrl == null) {
            this.G.put(1000, "cache_query_recruit_info");
            return;
        }
        try {
            iOTAUICtrl.startQueryRecruitInfo();
        } catch (RemoteException e3) {
            n8.l.c("AppointmentActivity", "updateRecruitState RemoteException : " + e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023 A[PHI: r2
      0x0023: PHI (r2v4 int) = (r2v3 int), (r2v0 int) binds: [B:12:0x002e, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    public final void w0(int i9) {
        int i10 = 2;
        int i11 = 1;
        if (i9 != 1) {
            if (!n8.k.f11872h.contains(Integer.valueOf(ic.f.f9938f.e(-1, "update_state")))) {
                i11 = 0;
                if (ic.f.f9938f.c("taste_version_limit", false)) {
                    i10 = 3;
                } else {
                    i10 = i11;
                }
            } else if (!g.G1(true)) {
                i10 = i11;
            }
        }
        String strI = i.f9941f.i("curVersionTypeId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Message.TYPE, i10);
            jSONObject.put("versionTypeId", strI);
        } catch (JSONException e3) {
            dc.a.t(e3, new StringBuilder("notifyH5DetectState JSONException : "), "AppointmentActivity");
        }
        n8.l.c("AppointmentActivity", "notifyH5DetectState json string = " + jSONObject.toString());
        WebView webView = this.I.f13070a;
        if (webView != null) {
            webView.evaluateJavascript("javascript:notifyH5DetectState(" + jSONObject + ")", new jd.f(0));
        }
    }

    @Override // com.oplus.otaui.web.js.d
    public final void x(JSONObject jSONObject) {
        if (jSONObject == null) {
            n8.l.c("AppointmentActivity", "jsonObject is null");
            return;
        }
        String strOptString = jSONObject.optString("action", "");
        if (TextUtils.isEmpty(strOptString)) {
            n8.l.c("AppointmentActivity", "action is empty");
            return;
        }
        Intent intent = new Intent(strOptString);
        String strOptString2 = jSONObject.optString("package", "");
        if (TextUtils.isEmpty(strOptString2)) {
            intent.setPackage(strOptString2);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("category");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String strOptString3 = jSONObjectOptJSONObject.optString(itKeys.next());
                if (!TextUtils.isEmpty(strOptString3)) {
                    intent.addCategory(strOptString3);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("extraMap");
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                String strOptString4 = jSONObjectOptJSONObject2.optString(next);
                if (!TextUtils.isEmpty(strOptString4)) {
                    intent.putExtra(next, strOptString4);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(ClientDataEntity.COL_DATA);
        if (jSONObjectOptJSONObject3 != null) {
            String strOptString5 = jSONObjectOptJSONObject3.optString(Constants.URI);
            String strOptString6 = jSONObjectOptJSONObject3.optString("mimeType");
            if (!TextUtils.isEmpty(strOptString5) && !TextUtils.isEmpty(strOptString6)) {
                intent.setDataAndType(Uri.parse(strOptString5), strOptString6);
            } else if (!TextUtils.isEmpty(strOptString5) && TextUtils.isEmpty(strOptString6)) {
                intent.setData(Uri.parse(strOptString5));
            } else if (TextUtils.isEmpty(strOptString5) && !TextUtils.isEmpty(strOptString6)) {
                intent.setType(strOptString6);
            }
        }
        intent.setFlags(268468224);
        try {
            this.H.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            n8.l.d("AppointmentActivity", "Activity Not Found");
        }
    }

    public final void x0(int i9, int i10, String str) {
        String strOptString;
        String strOptString2;
        JSONObject jSONObject = new JSONObject();
        String string = "";
        try {
            jSONObject.put(CommandMessage.CODE, i9);
            jSONObject.put("accountInfo", str);
            JSONObject jSONObject2 = new JSONObject(str);
            strOptString = jSONObject2.optString("userId");
            try {
                strOptString2 = jSONObject2.optString("userName");
                try {
                    string = jSONObject2.getString("phone");
                } catch (JSONException e3) {
                    e = e3;
                    dc.a.t(e, new StringBuilder("setAccountInfo JSONException : "), "AppointmentActivity");
                }
            } catch (JSONException e10) {
                e = e10;
                strOptString2 = "";
            }
        } catch (JSONException e11) {
            e = e11;
            strOptString = "";
            strOptString2 = strOptString;
        }
        if (!TextUtils.isEmpty(strOptString) && e9.a.f0(strOptString)) {
            this.f8206g0 = false;
        }
        boolean zC = i.f9941f.c("recruit_account_info_agreed", false);
        if (zC) {
            this.f8206g0 = true;
        }
        try {
            jSONObject.put("isAgreed", zC);
        } catch (JSONException e12) {
            dc.a.t(e12, new StringBuilder("setAccountInfo JSONException : "), "AppointmentActivity");
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(strOptString)) {
            map.put(strOptString, "******");
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            map.put(strOptString2, "******");
        }
        if (string != null) {
            map.put(string, "********");
        }
        n8.l.h("AppointmentActivity", "setAccountInfo json string = " + str + " isAgreed = " + zC, map);
        this.S.post(new com.coui.appcompat.poplist.c(this, i9, i10, jSONObject));
    }

    public final void y0(int i9) {
        sd.d dVar = this.I;
        if (dVar == null || dVar.f13070a == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.bottomMargin = i9;
        this.I.f13070a.setLayoutParams(layoutParams);
    }

    public final void z0() {
        Intent intent = getIntent();
        if (intent != null ? intent.getBooleanExtra("isTasteShowVerInfo", false) : false) {
            int iE = ic.f.f9938f.e(-1, "update_state");
            Intent intent2 = new Intent(this.H, (Class<?>) EntryActivity.class);
            intent2.setFlags(32768);
            if (iE > 1) {
                intent2.putExtra("isTasteShowVerInfo", true);
            } else {
                intent2.putExtra("isTasteShowVerInfo", false);
            }
            this.H.startActivity(intent2);
        }
    }
}
