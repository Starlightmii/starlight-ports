package com.oplus.ota.query;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Looper;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.appcompat.app.n;
import com.allawn.cryptography.Session;
import com.allawn.cryptography.security.attestation.AttestationUtil;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.mcssdk.mode.Message;
import com.heytap.msp.okipc.Constants;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.drs.core.provider.DcsCompatEventConverter;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.service.OTAService;
import com.oplus.ota.shelf.ShelfInfo;
import com.oplus.ota.strategy.ConnectivityJobService;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.common.constants.AccountLoginStatus;
import java.io.File;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import n8.l;
import okhttp3.MediaType;
import okhttp3.f0;
import okhttp3.i0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static f0 A(Context context, String str) {
        String str2;
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/update/v6");
        l.c("RequestBuilder", "buildQueryOTAUpdateRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            l.c("RequestBuilder", "components num: " + n8.h.e().split(",").length);
            JSONArray jSONArrayI = I();
            if (jSONArrayI.length() > 0) {
                jSONObject.put("components", jSONArrayI);
            }
            jSONObject.put("mode", n8.g.D0());
            jSONObject.put("time", System.currentTimeMillis());
            boolean z10 = false;
            try {
                boolean zIsSupportAttestation = AttestationUtil.isSupportAttestation(0);
                l.c("CommonUtil", "isSupportAttestation result is:" + zIsSupportAttestation);
                z10 = zIsSupportAttestation;
            } catch (Exception e3) {
                dc.a.o(e3, new StringBuilder("isSupportPki exception: "), "CommonUtil");
            }
            jSONObject.put("isSuportPki", z10);
            if (ub.a.f(context)) {
                jSONObject.put("forbiddenUpdate", "1");
            }
            boolean z11 = n8.g.M0() == 101;
            jSONObject.put("isRooted", z11 ? "1" : "0");
            jSONObject.put("isLocked", n8.g.X0());
            boolean zC = ic.i.f9941f.c("last_install_failed", false);
            if (n8.g.a1() || ec.g.n()) {
                jSONObject.put(Message.TYPE, "1");
                str2 = "1";
            } else {
                str2 = (zC || z11) ? "1" : "0";
                jSONObject.put(Message.TYPE, str2);
            }
            jSONObject.put("registrationId", ic.i.f9941f.i("ota_register_trigger_id"));
            jSONObject.put("securityPatch", n8.h.n());
            jSONObject.put("securityPatchVendor", n8.h.F());
            String string = Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid");
            if (!TextUtils.isEmpty(string)) {
                l.c("RequestBuilder", "add recruitId: " + string);
                jSONObject.put("recruitId", string);
            }
            jSONObject.put("strategyVersion", ic.i.f9941f.i("check_cycle_stregy_version"));
            jSONObject.put("customizeName", n8.h.f());
            jSONObject.put("customizeType", n8.h.g());
            jSONObject.put("supportDLTaste", "1");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cotaVersion", hc.b.b());
            jSONObject2.put("cotaVersionName", hc.b.c());
            jSONObject2.put("buildType", hc.b.a());
            jSONObject.put("cota", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("check", com.oplus.ota.opex.f.m());
            jSONObject.put("opex", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            if (n8.g.d1()) {
                l.c("RequestBuilder", "isGameVersion, forbid sota!!!");
            } else {
                jSONObject4.put("sotaProtocolVersion", "2");
                jSONObject4.put("sotaProtocolVersionNew", com.oplus.ota.shelf.g.o(context));
            }
            jSONObject4.put("sotaVersion", com.oplus.ota.shelf.g.f());
            jSONObject4.put("otaUpdateTime", ic.i.f9941f.g("ota_update_time", -1L));
            jSONObject4.put("updateViaReboot", 2);
            jSONObject4.put("frameworkVer", n8.h.G());
            jSONObject4.put("supportLightH", "1");
            jSONObject.put("sota", jSONObject4);
            ed.a.x(context, str, str2);
            jSONObject.put("otaAppVersion", 17000003);
            jSONObject.put("deviceId", hd.f.a(context));
            if (TextUtils.isEmpty(hd.f.f9661a)) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    new Thread(new n(context, 6)).start();
                } else {
                    hd.f.b(context);
                }
            }
            jSONObject.put("duid", hd.f.f9661a);
            jSONObject.put("h5LinkVersion", 7);
            jSONObject.put("canUpgVer", "svt");
            l.c("RequestBuilder", "h5 link version : 7");
            JSONObject jSONObject5 = new JSONObject();
            String strI = ic.i.f9941f.i("pre_new_ota_version_id");
            String strI2 = ic.i.f9941f.i("pre_new_ota_version");
            long jG = ic.i.f9941f.g("check_new_ota_version_time", -1L);
            jSONObject5.put(Constants.ID, strI);
            jSONObject5.put("otaVersion", strI2);
            jSONObject5.put("checkOtaVersionTime", jG);
            String strI3 = ic.i.f9941f.i("pre_new_sota_version");
            long jG2 = ic.i.f9941f.g("check_New_Sota_Version_Time", -1L);
            jSONObject5.put("sotaVersion", strI3);
            jSONObject5.put("checkSotaVersionTime", jG2);
            jSONObject5.put("tasteSotaVersion", ic.i.f9941f.i("newTasteSotaVersion"));
            jSONObject.put("cacheVersion", jSONObject5);
            l.h("RequestBuilder", "buildQueryOTAUpdateRq origin json string = " + jSONObject, null);
        } catch (Exception unused) {
            l.d("RequestBuilder", "queryOTAUpdate JSONException.");
        }
        return D(jSONObject, uriW, context, false, str);
    }

    public static f0 B(Context context, String str) {
        URI uriW = hg.c.E(context) ? androidx.view.e.w(new StringBuilder(), hd.b.f9627e, "/recruit/checkV4") : androidx.view.e.w(new StringBuilder(), hd.b.f9627e, "/recruit/checkV2");
        l.c("RequestBuilder", "buildRecruitInfoRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        Session sessionA = id.a.a();
        f0 f0VarB = null;
        try {
            try {
                jSONObject.put("otaVersion", n8.h.x());
                jSONObject.put("model", n8.h.z());
                jSONObject.put("mode", n8.g.D0());
                jSONObject.put("trackRegion", "undefined");
                jSONObject.put("region", "");
                jSONObject.put("language", n8.g.b0(context));
                jSONObject.put("deviceId", dd.a.t(n8.h.m(context), sessionA));
                jSONObject.put("oppoAccount", "userAccountSsoid");
                jSONObject.put("prjNum", SystemProperties.get("ro.separate.soft", ""));
                jSONObject.put("nvCarrier", n8.h.p());
                jSONObject.put("customizeName", n8.h.f());
                jSONObject.put("customizeType", n8.h.g());
                jSONObject.put("isUnlocked", !n8.g.X0());
                jSONObject.put("isRooted", n8.g.Y0(context));
                if (hg.c.E(context)) {
                    jSONObject.put("checkMode", str);
                }
                l.h("RequestBuilder", "buildRecruitInfoRq localJSONObject = " + jSONObject, null);
                com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
                i0 i0VarCreate = i0.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString());
                id.a.c(bVar, context, sessionA);
                bVar.j(uriW.toString());
                bVar.e(i0VarCreate);
                f0VarB = bVar.b();
            } catch (Exception e3) {
                l.d("RequestBuilder", "buildRecruitInfoRq build Exception: " + e3);
            }
            return f0VarB;
        } finally {
            id.a.i(sessionA);
        }
    }

    public static f0 C(ConnectivityJobService connectivityJobService) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9627e, "/recruit/systemUpdateCardV4");
        l.c("RequestBuilder", "buildRecruitTypeRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        Session sessionA = id.a.a();
        f0 f0VarB = null;
        try {
            try {
                jSONObject.put("otaVersion", n8.h.x());
                jSONObject.put("model", n8.h.z());
                jSONObject.put("mode", n8.g.D0());
                jSONObject.put("trackRegion", "undefined");
                jSONObject.put("region", "");
                jSONObject.put("language", n8.g.b0(connectivityJobService));
                jSONObject.put("deviceId", dd.a.t(n8.h.m(connectivityJobService), sessionA));
                jSONObject.put("oppoAccount", "userAccountSsoid");
                jSONObject.put("prjNum", SystemProperties.get("ro.separate.soft", ""));
                jSONObject.put("nvCarrier", n8.h.p());
                jSONObject.put("customizeName", n8.h.f());
                jSONObject.put("customizeType", n8.h.g());
                l.h("RequestBuilder", "RecruitTypeRq localJSONObject = " + jSONObject, null);
                com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
                i0 i0VarCreate = i0.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString());
                id.a.c(bVar, connectivityJobService, sessionA);
                bVar.j(uriW.toString());
                bVar.e(i0VarCreate);
                f0VarB = bVar.b();
            } catch (Exception e3) {
                l.d("RequestBuilder", "buildRecruitTypeRq build Exception: " + e3);
            }
            return f0VarB;
        } finally {
            id.a.i(sessionA);
        }
    }

    public static f0 D(JSONObject jSONObject, URI uri, Context context, boolean z10, String str) {
        Session sessionA = id.a.a();
        try {
            return H(uri, dd.a.s(jSONObject, sessionA), context, z10, str, sessionA);
        } catch (Exception e3) {
            l.d("RequestBuilder", "RequestBuilderbuildRequest Exception." + e3.getMessage());
            return null;
        } finally {
            id.a.i(sessionA);
        }
    }

    public static f0 E(Context context, String str) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/sotaFeedback/v1");
        l.c("RequestBuilder", "RequestBuilderbuildCheckShelfOtaDownRq uri = " + uriW.toString());
        try {
            JSONObject jSONObject = new JSONObject(str);
            ic.i.f9941f.u(jSONObject.toString(), "shelf_result_feedback");
            l.h("RequestBuilder", "buildCheckShelfOtaRq origin json string = " + jSONObject.toString(), null);
            return D(jSONObject, uriW, context, false, "");
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderbuildCheckShelfOtaDownRq JSONException.");
            return null;
        }
    }

    public static f0 F(Context context, String str, String str2, String str3, JSONArray jSONArray, String str4) {
        String strF;
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/sotaFeedback/v1");
        l.c("RequestBuilder", "RequestBuilderbuildShelfOtaFeedbackRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject2 = new JSONObject();
            String strI = ic.f.f9938f.i("new_shelf_name");
            String strI2 = ic.f.f9938f.i("new_shelf_version");
            jSONObject2.put("sotaName", strI);
            if ("INSTALL_SUCC".equals(str3)) {
                strF = com.oplus.ota.shelf.g.i();
                strI2 = com.oplus.ota.shelf.g.f();
            } else {
                strF = com.oplus.ota.shelf.g.f();
            }
            map.put(strI2, n8.g.v0(strI2));
            map.put(strF, n8.g.v0(strF));
            jSONObject2.put("sotaVersion", strI2);
            jSONObject2.put("oldSotaVersion", strF);
            String strI3 = ic.f.f9938f.i("new_shelf_version_path_array");
            if (!TextUtils.isEmpty(strI3) || TextUtils.isEmpty(str4)) {
                str4 = strI3;
            }
            JSONArray jSONArray2 = new JSONArray();
            if (!TextUtils.isEmpty(str4)) {
                jSONArray2 = new JSONArray(str4);
            }
            jSONObject2.put("sotaVersionPath", jSONArray2);
            map.put(String.valueOf(jSONArray2), n8.g.v0(String.valueOf(jSONArray2)));
            jSONObject2.put("optCode", str3);
            jSONObject2.put("downloadType", str);
            jSONObject2.put("installType", str2);
            jSONObject.put("sotaUpgradeStats", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("deviceId", hd.f.a(context));
            jSONObject3.put("errorMsg", jSONArray);
            jSONObject3.put("time", System.currentTimeMillis());
            jSONObject3.put("regId", ic.i.f9941f.i("ota_register_trigger_id"));
            jSONObject.put(ClientDataEntity.COL_DATA, jSONObject3);
            ic.i.f9941f.u(jSONObject.toString(), "shelf_result_feedback");
            l.h("RequestBuilder", "buildShelfOtaFeedbackRq origin json string = " + jSONObject.toString(), map);
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderbuildShelfOtaFeedbackRq JSONException.");
        }
        return D(jSONObject, uriW, context, false, TextUtils.isEmpty((String) ic.i.f9941f.l("", "newTasteSotaVersion")) ? "default" : "taste");
    }

    public static f0 G(Context context, String str, String str2) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/query/taste/record");
        l.c("RequestBuilder", "buildTasteRecordRq uri = " + uriW);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", hd.f.a(context));
            String str3 = (String) ic.i.f9941f.l("", "recruit_account_user_id");
            boolean z10 = true;
            if (TextUtils.isEmpty(str3)) {
                if (AcAccountManager.getAccountLoginStatus() == AccountLoginStatus.LOGIN) {
                    str3 = "userAccountSsoid";
                }
            }
            jSONObject.put("oppoAccount", str3 != null ? str3 : "");
            String str4 = (String) ic.i.f9941f.l("", "recruit_account_user_name");
            jSONObject.put("nickName", str4 != null ? str4 : "");
            jSONObject.put("osVersion", n8.h.q());
            if (TextUtils.isEmpty(str2)) {
                str2 = Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid");
            }
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("recruitId", str2);
            jSONObject.put("model", n8.h.z());
            jSONObject.put("marketName", n8.h.o());
            jSONObject.put("subscribedInnerTest", String.valueOf(Settings.Global.getInt(context.getContentResolver(), "can_notice_recruit", 0)));
            jSONObject.put("subscribedTaste", "");
            jSONObject.put("isUnlock", !n8.g.X0() ? "1" : "0");
            if (n8.g.M0() != 101 && !n8.g.Y0(context)) {
                z10 = false;
            }
            jSONObject.put("isRooted", z10 ? "1" : "0");
            jSONObject.put("reportTime", System.currentTimeMillis());
            jSONObject.put("otaVersion", n8.h.x());
            if (str == null) {
                str = "";
            }
            jSONObject.put(DcsCompatEventConverter.EVT_EVENT_ID, str);
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(str3)) {
                map.put(str3, "******");
            }
            if (!TextUtils.isEmpty(str4)) {
                map.put(str4, "******");
            }
            l.h("RequestBuilder", "buildTasteRecordRq origin json string = " + jSONObject, map);
        } catch (Exception e3) {
            l.d("RequestBuilder", "buildTasteRecordRq JSONException: " + e3);
        }
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 H(URI uri, JSONObject jSONObject, Context context, boolean z10, String str, Session session) {
        try {
            com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
            i0 i0VarCreate = i0.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString());
            J(bVar, context, z10, str);
            id.a.b(bVar, context, session);
            StringBuilder sb2 = new StringBuilder("build header:\nversion : 3\nx-otci-deviceId:");
            sb2.append(n8.g.v0(hd.f.a(context)));
            sb2.append("\nx-otci-cipherInfo : ");
            ArrayList arrayList = dd.a.f8590a;
            sb2.append(id.a.h(session));
            l.c("RequestBuilder", sb2.toString());
            bVar.j(uri.toString());
            bVar.e(i0VarCreate);
            return bVar.b();
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("RequestBuildercreateOtaNetonRequest Exception."), "RequestBuilder");
            return null;
        }
    }

    public static JSONArray I() throws JSONException {
        String[] strArrSplit = n8.h.e().split(",");
        l.c("RequestBuilder", "components num: " + strArrSplit.length);
        JSONArray jSONArray = new JSONArray();
        for (String str : strArrSplit) {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                l.c("RequestBuilder", "componentName: " + str);
                String str2 = SystemProperties.get("ro.oplus.image." + str + ".version");
                if (hd.b.f9641s) {
                    dc.a.p("componentVersion: ", str2, "RequestBuilder");
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = SystemProperties.get("ro.oplus.version." + str);
                    dc.a.p("have no image version, manifest componentVersion: ", str2, "RequestBuilder");
                }
                if (str.equalsIgnoreCase("base")) {
                    str = "system_vendor";
                }
                jSONObject.put("componentName", str);
                jSONObject.put("componentVersion", str2);
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    public static void J(com.oplus.ota.enterprise.download.b bVar, Context context, boolean z10, String str) {
        String strP0;
        String str2;
        String str3;
        String str4;
        String str5;
        String strB0 = n8.g.b0(context);
        String strH0 = n8.g.h0();
        String strD = n8.h.D();
        if (strD == null || strD.length() == 0) {
            strD = "V1.0.0";
        }
        String strReplaceAll = strD.replaceAll("\n", " ");
        String strA = n8.h.a();
        String strK0 = n8.g.k0();
        int iE = ic.f.f9938f.e(-1, "update_state");
        if (z10 && n8.g.A1(context)) {
            strP0 = n8.g.q0(context);
        } else if (z10 && OTAService.M.contains(Integer.valueOf(iE))) {
            ArrayList arrayList = dd.a.f8590a;
            if (n8.g.h1()) {
                strP0 = n8.g.p0(context);
            } else {
                strP0 = ic.f.f9938f.i("new_otaVersion");
            }
        } else {
            strP0 = n8.g.p0(context);
        }
        String strZ = n8.h.z();
        if (TextUtils.equals(str, "auto")) {
            str2 = TextUtils.isEmpty(ic.i.f9941f.i("check_cycle_stregy_version")) ? "client_auto" : "server_auto";
        } else {
            str2 = str;
        }
        String strP = n8.h.p();
        String strY = n8.h.y();
        String strR = n8.h.r();
        String strD2 = n8.h.d();
        String strA2 = n8.h.A();
        String strC = n8.h.c();
        String strH = n8.h.h();
        String strI = n8.h.i();
        String strEncodeToString = Base64.getEncoder().encodeToString(n8.h.o().getBytes(StandardCharsets.UTF_8));
        HashMap map = new HashMap();
        map.put(strP0, n8.g.v0(strP0));
        StringBuilder sb2 = new StringBuilder("build header: {\"language\" : \"");
        sb2.append(strB0);
        dc.a.s(sb2, "\", \"newLanguage\" : \"", strH0, "\", \"romVersion\" : \"", strReplaceAll);
        dc.a.s(sb2, "\", \"androidVersion\" : \"", strA, "\", \"colorOSVersion\" : \"", strK0);
        dc.a.s(sb2, "\", \"infVersion\" : \"1\", \"otaVersion\" : \"", strP0, "\", \"model\" : \"", strZ);
        dc.a.s(sb2, "\", \"mode\" : \"", str2, "\", \"nvCarrier\" : \"", strP);
        dc.a.s(sb2, "\", \"pipelineKey\" : \"", strY, "\", \"operator\" : \"", strR);
        dc.a.s(sb2, "\", \"companyId\" : \"", strD2, "\", \"prjNum\" : \"", strA2);
        String str6 = strC;
        dc.a.s(sb2, "\", \"brand\" : \"", str6, "\", \"brandSota\" : \"", strH);
        dc.a.s(sb2, "\", \"osType\" : \"", strI, "\", \"marketName\" : \"", strEncodeToString);
        sb2.append("\"}");
        l.h("RequestBuilder", sb2.toString(), map);
        StringBuilder sb3 = new StringBuilder("nvCarrierHX=");
        if (!TextUtils.isEmpty(strP)) {
            str3 = strI;
            if (strP.length() == 8) {
                int length = strP.length() - 1;
                int iPow = 0;
                strEncodeToString = strEncodeToString;
                int i9 = 0;
                while (length >= 0) {
                    iPow = (int) ((Math.pow(2.0d, i9) * ((double) Integer.parseInt(strP.charAt(length) + ""))) + ((double) iPow));
                    length += -1;
                    i9++;
                    str6 = str6;
                    strR = strR;
                    strY = strY;
                    str2 = str2;
                    strP = strP;
                    strP0 = strP0;
                    strZ = strZ;
                }
                strP0 = strP0;
                strZ = strZ;
                str2 = str2;
                strP = strP;
                strY = strY;
                strR = strR;
                str4 = str6;
                str5 = "0x" + Integer.toHexString(iPow);
            }
            sb3.append(str5);
            l.c("RequestBuilder", sb3.toString());
            bVar.a("language", strB0);
            bVar.a("newLanguage", strH0);
            bVar.a("romVersion", strReplaceAll);
            bVar.a("androidVersion", strA);
            bVar.a("colorOSVersion", strK0);
            bVar.a("infVersion", "1");
            bVar.a("otaVersion", strP0);
            bVar.a("model", strZ);
            bVar.a("mode", str2);
            bVar.a("nvCarrier", strP);
            bVar.a("pipelineKey", strY);
            bVar.a("operator", strR);
            bVar.a("companyId", strD2);
            bVar.a("prjNum", strA2);
            bVar.a(RequestData.TYPE_BRAND, str4);
            bVar.a("brandSota", strH);
            bVar.a("osType", str3);
            bVar.a("marketName", strEncodeToString);
        }
        str3 = strI;
        str4 = str6;
        str5 = "0x00";
        sb3.append(str5);
        l.c("RequestBuilder", sb3.toString());
        bVar.a("language", strB0);
        bVar.a("newLanguage", strH0);
        bVar.a("romVersion", strReplaceAll);
        bVar.a("androidVersion", strA);
        bVar.a("colorOSVersion", strK0);
        bVar.a("infVersion", "1");
        bVar.a("otaVersion", strP0);
        bVar.a("model", strZ);
        bVar.a("mode", str2);
        bVar.a("nvCarrier", strP);
        bVar.a("pipelineKey", strY);
        bVar.a("operator", strR);
        bVar.a("companyId", strD2);
        bVar.a("prjNum", strA2);
        bVar.a(RequestData.TYPE_BRAND, str4);
        bVar.a("brandSota", strH);
        bVar.a("osType", str3);
        bVar.a("marketName", strEncodeToString);
    }

    public static void a(JSONObject jSONObject, Context context) {
        String strI = ic.f.f9938f.i("realOsVersion");
        String str = (String) ic.f.f9938f.l(n8.g.k0(), "old_colorosVersion");
        Object objI = ic.f.f9938f.i("new_androidVersion");
        try {
            jSONObject.put("base_os_version", str);
            jSONObject.put("target_os_version", strI);
            jSONObject.put("is_android_upgrade_version", String.valueOf(n8.g.Q0(context)));
            jSONObject.put("base_android_version", n8.h.a());
            jSONObject.put("target_android_version", objI);
            jSONObject.put("os_upgrade_version_type", String.valueOf(n8.g.r1(strI, str)));
            l.c("RequestBuilder", "dbNewOS = " + strI + " localOS = " + str);
        } catch (JSONException e3) {
            l.c("RequestBuilder", "addOSAndroidVersionParam" + e3.getMessage());
        }
    }

    public static f0 b(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/checkStatus/v1");
        l.c("RequestBuilder", "RequestBuilderbuildCheckQuestionnaireRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mode", n8.g.D0());
            jSONObject.put("bigVersion", 1);
            jSONObject.put("deviceId", hd.f.a(context));
            jSONObject.put("maskOtaVersion", (String) ic.i.f9941f.l(n8.h.x(), "mask_ota_version"));
            l.h("RequestBuilder", "buildCheckQuestionnaireRq origin json string = " + jSONObject.toString(), null);
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderbuildCheckQuestionnaireRq JSONException.");
        }
        return D(jSONObject, uriW, context, true, "");
    }

    public static f0 c(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.c, "/recruit/extension");
        l.c("RequestBuilder", "RequestBuilderbuildCheckRecruitPromoteRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        Session sessionA = id.a.a();
        f0 f0VarB = null;
        try {
            try {
                jSONObject.put("mode", n8.g.D0());
                jSONObject.put("model", n8.h.z());
                jSONObject.put("language", n8.g.b0(context));
                jSONObject.put("deviceId", dd.a.t(hd.f.a(context), sessionA));
                jSONObject.put("prjNum", n8.h.A());
                jSONObject.put("nvCarrier", n8.h.p());
                jSONObject.put("otaVersion", n8.h.x());
                jSONObject.put("customizeName", n8.h.f());
                jSONObject.put("customizeType", n8.h.g());
                l.h("RequestBuilder", "buildCheckRecruitPromoteRq origin json string = " + jSONObject.toString(), null);
                com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
                i0 i0VarCreate = i0.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString());
                id.a.c(bVar, context, sessionA);
                bVar.j(uriW.toString());
                bVar.e(i0VarCreate);
                f0VarB = bVar.b();
            } catch (Exception unused) {
                l.d("RequestBuilder", "RequestBuilderbuildCheckRecruitPromoteRq JSONException.");
            }
            return f0VarB;
        } finally {
            id.a.i(sessionA);
        }
    }

    public static f0 d(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/sotaDescription/v1");
        l.c("RequestBuilder", "RequestBuilderbuildCheckShelfOtaDescriptionRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sotaProtocolVersion", "2");
            jSONObject.put("sotaVersion", com.oplus.ota.shelf.g.f());
            jSONObject.put("mode", n8.g.D0());
            jSONObject.put("h5LinkVersion", 7);
            l.h("RequestBuilder", "buildCheckShelfOtaRq origin json string = " + jSONObject, null);
            jSONObject.put("deviceId", hd.f.a(context));
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderbuildCheckShelfOtaDescriptionRq JSONException.");
        }
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 e(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/sotaCheckDown/v1");
        l.c("RequestBuilder", "RequestBuilderbuildCheckShelfOtaDownRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap map = new HashMap();
            JSONArray jSONArray = new JSONArray(ic.f.f9938f.i("new_shelf_version_path_array"));
            jSONObject.put("sotaVersionPath", jSONArray);
            map.put(String.valueOf(jSONArray), n8.g.v0(String.valueOf(jSONArray)));
            jSONObject.put("mode", n8.g.D0());
            jSONObject.put("deviceId", hd.f.a(context));
            l.h("RequestBuilder", "buildCheckShelfOtaRq origin json string = " + jSONObject, map);
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderbuildCheckShelfOtaDownRq JSONException.");
        }
        return D(jSONObject, uriW, context, false, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, org.json.JSONObject] */
    public static f0 f(Context context, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, String str) {
        URI uri;
        ?? r1;
        String str2;
        ?? r6;
        JSONObject jSONObject;
        String str3;
        ArrayList arrayList5 = arrayList;
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/sotaUpdate/v1");
        String str4 = "RequestBuilder";
        l.c("RequestBuilder", "RequestBuilderbuildCheckShelfOtaRq uri = " + uriW.toString());
        JSONObject jSONObject2 = new JSONObject();
        try {
            HashMap map = new HashMap();
            if (!n8.g.d1()) {
                jSONObject2.put("sotaProtocolVersion", "2");
                jSONObject2.put("sotaProtocolVersionNew", com.oplus.ota.shelf.g.o(context));
            }
            jSONObject2.put("sotaVersion", com.oplus.ota.shelf.g.f());
            jSONObject2.put("updateViaReboot", 2);
            jSONObject2.put("supportLightH", "1");
            ?? jSONObject3 = new JSONObject();
            if (arrayList5 == null || arrayList.isEmpty()) {
                uri = uriW;
                jSONObject = jSONObject2;
                str3 = "RequestBuilder";
            } else {
                ?? jSONArray = new JSONArray();
                uri = uriW;
                jSONObject = jSONObject2;
                int i9 = 0;
                while (i9 < arrayList.size()) {
                    try {
                        String str5 = ((ShelfInfo) arrayList5.get(i9)).f8131a;
                        int i10 = ((ShelfInfo) arrayList5.get(i9)).f8132b;
                        str3 = str4;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            String strM = com.oplus.ota.shelf.g.m(str5);
                            map.put(strM, n8.g.v0(strM));
                            jSONObject4.put("sotaVersion", strM);
                            jSONObject4.put("moduleName", str5);
                            jSONObject4.put("moduleVersion", i10);
                            JSONObject jSONObject5 = new JSONObject();
                            String strH = com.oplus.ota.shelf.g.h(context, str5);
                            jSONObject5.put("baseApkMd5", TextUtils.isEmpty(strH) ? "" : hd.e.n(new File(strH)));
                            jSONObject5.put("baselineVersion", i10);
                            if (ic.i.f9941f.c("is_support_app_patch", true)) {
                                jSONObject5.put(Message.TYPE, 0);
                            } else {
                                jSONObject5.put(Message.TYPE, 1);
                            }
                            jSONObject4.put("condition", jSONObject5);
                            jSONArray.put(jSONObject4);
                            i9++;
                            arrayList5 = arrayList;
                            str4 = str3;
                        } catch (Exception unused) {
                            r1 = jSONObject;
                            str2 = str3;
                            l.d(str2, "RequestBuilderbuildCheckShelfOtaRq JSONException.");
                            r6 = r1;
                            return D(r6, uri, context, false, str);
                        }
                    } catch (Exception unused2) {
                        str2 = str4;
                        r1 = jSONObject;
                        l.d(str2, "RequestBuilderbuildCheckShelfOtaRq JSONException.");
                        r6 = r1;
                        return D(r6, uri, context, false, str);
                    }
                }
                str3 = str4;
                jSONObject3.put("sau", jSONArray);
            }
            if (!arrayList2.isEmpty()) {
                ?? jSONArray2 = new JSONArray();
                for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                    String str6 = ((ShelfInfo) arrayList2.get(i11)).f8131a;
                    int i12 = ((ShelfInfo) arrayList2.get(i11)).f8132b;
                    JSONObject jSONObject6 = new JSONObject();
                    String strN = com.oplus.ota.shelf.g.n(str6);
                    map.put(strN, n8.g.v0(strN));
                    jSONObject6.put("sotaVersion", strN);
                    jSONObject6.put("moduleName", str6);
                    jSONObject6.put("moduleVersion", i12);
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put(Message.TYPE, 1);
                    jSONObject6.put("condition", jSONObject7);
                    jSONArray2.put(jSONObject6);
                }
                jSONObject3.put("opex", jSONArray2);
            }
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                JSONArray jSONArray3 = new JSONArray();
                for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("sotaVersion", ((ShelfInfo) arrayList3.get(i13)).f8131a);
                    jSONObject8.put("moduleName", ((ShelfInfo) arrayList3.get(i13)).c);
                    jSONObject8.put("moduleVersion", ((ShelfInfo) arrayList3.get(i13)).f8132b);
                    jSONArray3.put(jSONObject8);
                }
                jSONObject3.put("rus", jSONArray3);
            }
            if (arrayList4.isEmpty()) {
                str2 = str3;
            } else {
                try {
                    JSONArray jSONArray4 = new JSONArray();
                    int i14 = 0;
                    while (i14 < arrayList4.size()) {
                        String str7 = ((ShelfInfo) arrayList4.get(i14)).f8131a;
                        int i15 = ((ShelfInfo) arrayList4.get(i14)).f8132b;
                        str2 = str3;
                        try {
                            l.g(str2, "the " + str7 + " versioncode is: " + i15);
                            String strL = com.oplus.ota.shelf.g.l(str7);
                            map.put(strL, n8.g.v0(strL));
                            JSONObject jSONObject9 = new JSONObject();
                            jSONObject9.put("sotaVersion", strL);
                            jSONObject9.put("moduleName", str7);
                            jSONObject9.put("moduleVersion", i15);
                            jSONArray4.put(jSONObject9);
                            i14++;
                            str3 = str2;
                        } catch (Exception unused3) {
                            r1 = jSONObject;
                            l.d(str2, "RequestBuilderbuildCheckShelfOtaRq JSONException.");
                            r6 = r1;
                            return D(r6, uri, context, false, str);
                        }
                    }
                    str2 = str3;
                    jSONObject3.put("apex", jSONArray4);
                } catch (Exception unused4) {
                    str2 = str3;
                }
            }
            r1 = jSONObject;
            try {
                r1.put("moduleMap", jSONObject3);
                r1.put("mode", n8.g.D0());
                r1.put("deviceId", hd.f.a(context));
                r1.put("regId", ic.i.f9941f.i("ota_register_trigger_id"));
                r1.put("h5LinkVersion", 7);
                l.h(str2, "buildCheckShelfOtaRq origin json string = " + r1, map);
                r1.put("otaVersion", n8.h.x());
                r6 = r1;
            } catch (Exception unused5) {
                l.d(str2, "RequestBuilderbuildCheckShelfOtaRq JSONException.");
                r6 = r1;
            }
        } catch (Exception unused6) {
            uri = uriW;
            r1 = jSONObject2;
            str2 = "RequestBuilder";
        }
        return D(r6, uri, context, false, str);
    }

    public static f0 g(Context context, String str, String str2) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/general");
        l.c("RequestBuilder", "RequestBuilderbuildDescriptionErrRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", hd.f.a(context));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("otaAppVersion", 17000003);
            jSONObject.put("devInfo", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("failReasen", str2);
            jSONObject3.put("url", str);
            jSONObject3.put("generalType", "desc_jump");
            jSONObject3.put("time", System.currentTimeMillis());
            jSONObject.put("eventInfo", jSONObject3);
            l.h("RequestBuilder", "buildDescriptionErrRq origin json string = " + jSONObject, null);
        } catch (Exception e3) {
            l.d("RequestBuilder", "RequestBuilderbuildDescriptionErrRq JSONException." + e3);
        }
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 h(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v2");
        l.c("RequestBuilder", "buildEnterpriseUpdateOTACheckResultRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("optCode", "CHECK");
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("deviceId", hd.f.a(context));
            JSONObject jSONObject2 = new JSONObject();
            String strX = n8.h.x();
            jSONObject2.put("oldOtaVersion", strX);
            jSONObject2.put("futureOtaVersion", strX + "+Enterprise");
            jSONObject.put("devInfo", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("orderId", ub.a.b());
            jSONObject3.put("isEnterpriseUpdate", true);
            jSONObject3.put(RequestData.TYPE_BRAND, Build.BRAND);
            jSONObject.put("eventInfo", jSONObject3);
            ic.i.f9941f.u(jSONObject.toString(), "enterprise_update_check_result_feedback");
            HashMap map = new HashMap();
            map.put(strX, n8.g.v0(strX));
            l.h("RequestBuilder", "buildEnterpriseUpdateOTACheckResultRq origin json string = " + jSONObject, map);
        } catch (JSONException unused) {
            l.d("RequestBuilder", "RequestBuilderbuildEnterpriseUpdateOTACheckResultRq JSONException.");
        }
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 i(JSONObject jSONObject, Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildEnterpriseUpdateOTACheckResultRq uri = " + uriW.toString());
        l.c("RequestBuilder", "buildEnterpriseUpdateOTACheckResultRq origin json string = " + jSONObject.toString());
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 j(Context context, String str) {
        f0 f0VarB;
        Session sessionA = id.a.a();
        f0 f0Var = null;
        try {
            try {
                String string = URI.create(hd.b.f9625a + "/oauth/getAccInfo/v2").toString();
                l.c("RequestBuilder", "body: ".concat(str));
                JSONObject jSONObjectS = dd.a.s(new JSONObject(str), sessionA);
                l.c("RequestBuilder", "requestBody: " + jSONObjectS);
                i0 i0VarCreate = i0.create(MediaType.parse("application/json; charset=utf-8"), jSONObjectS.toString());
                com.oplus.ota.enterprise.download.b bVar = new com.oplus.ota.enterprise.download.b();
                bVar.j(string);
                bVar.a("Content-Type", "application/json; charset=utf-8");
                bVar.a("language", n8.g.b0(context));
                bVar.a("androidVersion", n8.h.a());
                bVar.a("colorOSVersion", n8.g.k0());
                bVar.a("otaVersion", n8.g.p0(context));
                bVar.a("model", n8.h.z());
                id.a.b(bVar, context, sessionA);
                bVar.e(i0VarCreate);
                f0VarB = bVar.b();
                try {
                    l.h("RequestBuilder", "build header: {\"language\" : \"" + n8.g.b0(context) + "\", \"androidVersion\" : \"" + n8.h.a() + "\", \"colorOSVersion\" : \"" + n8.g.k0() + "\", \"otaVersion\" : \"" + n8.g.p0(context) + "\", \"model\" : \"" + n8.h.z() + "\", \"x-otci-cipherInfo\" : \"" + id.a.h(sessionA) + "\", \"version\" : \"2\"}", null);
                    id.a.i(sessionA);
                } catch (Exception e3) {
                    e = e3;
                    f0Var = f0VarB;
                    l.c("RequestBuilder", "buildGetAccInfoRequest" + e.getMessage());
                    id.a.i(sessionA);
                    f0VarB = f0Var;
                }
            } catch (Throwable th) {
                id.a.i(sessionA);
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
        }
        return f0VarB;
    }

    public static f0 k(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOTAInstallReadyRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("optCode", "READY");
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("deviceId", hd.f.a(context));
            String strI = ic.f.f9938f.i("old_otaVersion");
            String strI2 = ic.f.f9938f.i("new_otaVersion");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("oldOtaVersion", strI);
            jSONObject2.put("futureOtaVersion", strI2);
            jSONObject.put("devInfo", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("errorKey", "");
            jSONObject3.put("errorType", "");
            jSONObject3.put("isRooted", n8.g.M0() == 101);
            jSONObject3.put("isRecruit", n8.g.y1(context));
            jSONObject3.put("autoDownload", ic.f.f9938f.c("auto_download", false));
            a(jSONObject3, context);
            jSONObject3.put(RequestData.TYPE_BRAND, Build.BRAND);
            if (n8.g.B1()) {
                jSONObject3.put("is_sell_mode", n8.g.B1());
            }
            jSONObject.put("eventInfo", jSONObject3);
            HashMap map = new HashMap();
            map.put(strI, n8.g.v0(strI));
            map.put(strI2, n8.g.v0(strI2));
            l.h("RequestBuilder", "buildOTAInstallReadyRq origin json string = " + jSONObject, map);
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderbuildOTAInstallReadyRq JSONException.");
        }
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 l(Context context, fd.c cVar) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOTAInstallResultRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("optCode", cVar.c ? "SUCC" : "FAIL");
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("deviceId", hd.f.a(context));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("oldOtaVersion", cVar.f8923a);
            jSONObject2.put("futureOtaVersion", cVar.f8924b);
            jSONObject.put("devInfo", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("errorKey", cVar.f8925e);
            jSONObject3.put("errorType", cVar.d);
            jSONObject3.put("isRooted", n8.g.M0() == 101);
            jSONObject3.put("isRecruit", !TextUtils.isEmpty(cVar.f8930j));
            jSONObject3.put("autoDownload", cVar.f8932l);
            jSONObject3.put("base_os_version", cVar.f8927g);
            jSONObject3.put("target_os_version", cVar.f8926f);
            jSONObject3.put("base_android_version", cVar.f8929i);
            jSONObject3.put("is_android_upgrade_version", String.valueOf(cVar.f8933m));
            jSONObject3.put("target_android_version", cVar.f8928h);
            jSONObject3.put("os_upgrade_version_type", String.valueOf(cVar.f8934n));
            jSONObject3.put("isEnterpriseUpdate", cVar.f8936p);
            jSONObject3.put(RequestData.TYPE_BRAND, Build.BRAND);
            jSONObject3.put("upgType", cVar.f8931k);
            jSONObject3.put("otaPackageType", ic.b.f9933g.g());
            jSONObject3.put("isLocked", n8.g.X0());
            jSONObject3.put("trigger_type", cVar.f8935o);
            if (n8.g.B1()) {
                jSONObject3.put("is_sell_mode", n8.g.B1());
            }
            if (cVar.f8936p) {
                jSONObject3.put("orderId", ub.a.b());
                if (cVar.c) {
                    jSONObject3.put("ro.build.custom.version.ota", ub.a.c());
                    jSONObject3.put("ro.custom.define.version", ub.a.a());
                }
            }
            jSONObject.put("eventInfo", jSONObject3);
            ic.i.f9941f.u(jSONObject.toString(), "install_result_feedback");
            HashMap map = new HashMap();
            String str = cVar.f8923a;
            map.put(str, n8.g.v0(str));
            String str2 = cVar.f8924b;
            map.put(str2, n8.g.v0(str2));
            l.h("RequestBuilder", "buildOTAInstallResultRq origin json string = " + jSONObject, map);
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderupgradeResultFeedback JSONException.");
        }
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 m(JSONObject jSONObject, Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOTAInstallResultRq uri = " + uriW.toString());
        l.c("RequestBuilder", "buildOTAInstallResultRq origin json string = " + jSONObject.toString());
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 n(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/opexFeedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOpexCheckResultRq uri = " + uriW.toString());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceId", n8.g.y0(hd.f.a(context)));
            PackageListInfo packageListInfoH = ic.b.f9933g.h();
            if (packageListInfoH == null) {
                l.c("RequestBuilder", "RequestBuilderbuildOpexCheckResultRq info is null");
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (int i9 = 0; i9 < packageListInfoH.f7944b.size(); i9++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Message.TYPE, "QUERY_SUCC");
                jSONObject2.put("time", System.currentTimeMillis());
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("aid", packageListInfoH.f7943a.get(i9));
                jSONObject3.put("oldVersionCode", "");
                jSONObject3.put(Fields.VERSION_CODE, packageListInfoH.f7944b.get(i9));
                jSONObject3.put("otaVersion", n8.h.x());
                jSONObject3.put("model", n8.h.z());
                jSONObject3.put("channel", "OTA");
                jSONObject3.put(RequestData.TYPE_BRAND, Build.BRAND);
                jSONObject2.put("eventInfo", jSONObject3);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("eventList", jSONArray);
            l.h("RequestBuilder", "buildOpexCheckResultRq origin json string = " + jSONObject, null);
            return D(jSONObject, uriW, context, false, "");
        } catch (Exception e3) {
            l.d("RequestBuilder", "RequestBuilderbuildOpexCheckResultRq Exception." + e3);
            return null;
        }
    }

    public static f0 o(int i9, Context context, ArrayList arrayList) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/opexFeedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOpexDownloadResultRq uri = " + uriW.toString());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceId", n8.g.y0(hd.f.a(context)));
            PackageListInfo packageListInfoH = ic.b.f9933g.h();
            if (packageListInfoH == null) {
                l.c("RequestBuilder", "RequestBuilderbuildOpexDownloadResultRq info is null");
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            for (int i10 = 0; i10 < packageListInfoH.f7944b.size(); i10++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Message.TYPE, i9 == 1 ? "DOWNLOAD_SUCC" : "DOWNLOAD_FAIL");
                jSONObject2.put("time", System.currentTimeMillis());
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("aid", packageListInfoH.f7943a.get(i10));
                jSONObject3.put("oldVersionCode", "");
                jSONObject3.put(Fields.VERSION_CODE, packageListInfoH.f7944b.get(i10));
                jSONObject3.put("otaVersion", n8.h.x());
                jSONObject3.put("model", n8.h.z());
                jSONObject3.put("channel", "OTA");
                jSONObject3.put(RequestData.TYPE_BRAND, Build.BRAND);
                jSONObject3.put("failedType", i9);
                jSONObject3.put("failedMsg", "");
                jSONObject3.put("failedComponentInfo", String.valueOf(arrayList));
                jSONObject2.put("eventInfo", jSONObject3);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("eventList", jSONArray);
            ic.i.f9941f.u(jSONObject.toString(), "opex_download_result_feedback");
            l.h("RequestBuilder", "buildOpexDownloadResultRq origin json string = " + jSONObject, null);
            return D(jSONObject, uriW, context, false, "");
        } catch (Exception e3) {
            l.d("RequestBuilder", "RequestBuilderbuildOpexDownloadResultRq Exception." + e3);
            return null;
        }
    }

    public static f0 p(Context context, String str) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/opexFeedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOpexDownloadResultRq uri = " + uriW.toString());
        try {
            JSONObject jSONObject = new JSONObject(str);
            l.h("RequestBuilder", "buildOpexDownloadResultRq origin json string = " + jSONObject, null);
            return D(jSONObject, uriW, context, false, "");
        } catch (Exception e3) {
            l.d("RequestBuilder", "RequestBuilderbuildOpexDownloadResultRq JSONException." + e3);
            return null;
        }
    }

    public static f0 q(ContextWrapper contextWrapper, String str) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/opexFeedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOPEXMountResultRq uri = " + uriW.toString());
        try {
            JSONObject jSONObject = new JSONObject(str);
            l.h("RequestBuilder", "buildOpexMountResultRq origin json string = " + jSONObject.toString(), null);
            return D(jSONObject, uriW, contextWrapper, false, "");
        } catch (JSONException e3) {
            l.d("RequestBuilder", "RequestBuilderbuildOPEXMountResultRq JSONException." + e3);
            return null;
        }
    }

    public static f0 r(ContextWrapper contextWrapper, ArrayList arrayList) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/opexFeedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOPEXMountResultRq uri = " + uriW.toString());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("deviceId", n8.g.y0(hd.f.a(contextWrapper)));
            JSONArray jSONArray = new JSONArray();
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Message.TYPE, ((com.oplus.ota.opex.e) arrayList.get(i9)).c ? "MOUNT_SUCC" : "MOUNT_FAIL");
                jSONObject2.put("time", System.currentTimeMillis());
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("aid", ((com.oplus.ota.opex.e) arrayList.get(i9)).f8054a);
                jSONObject3.put("oldVersionCode", "");
                jSONObject3.put(Fields.VERSION_CODE, ((com.oplus.ota.opex.e) arrayList.get(i9)).f8055b);
                jSONObject3.put("otaVersion", n8.h.x());
                jSONObject3.put("model", n8.h.z());
                jSONObject3.put("channel", "OTA");
                jSONObject3.put(RequestData.TYPE_BRAND, Build.BRAND);
                jSONObject3.put("failedType", ((com.oplus.ota.opex.e) arrayList.get(i9)).d);
                jSONObject3.put("failedMsg", ((com.oplus.ota.opex.e) arrayList.get(i9)).f8056e);
                jSONObject2.put("eventInfo", jSONObject3);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("eventList", jSONArray);
            ic.i.f9941f.u(jSONObject.toString(), "opex_mount_result_feedback");
            l.h("RequestBuilder", "buildOpexMountResultRq origin json string = " + jSONObject.toString(), null);
            return D(jSONObject, uriW, contextWrapper, false, "");
        } catch (JSONException e3) {
            l.d("RequestBuilder", "RequestBuilderbuildOPEXMountResultRq JSONException." + e3);
            return null;
        }
    }

    public static f0 s(Context context, boolean z10, int i9, String str, boolean z11) {
        URI uri;
        String str2;
        String str3;
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOtaDownloadResultRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("optCode", z10 ? "DOWN_SUCC" : "DOWN_FAIL");
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("deviceId", hd.f.a(context));
            JSONObject jSONObject2 = new JSONObject();
            String strI = ic.f.f9938f.i("old_otaVersion");
            String strI2 = ic.f.f9938f.i("new_otaVersion");
            long jG = ic.f.f9938f.g("total_download_time", -1L) / 1000;
            long jM = ic.b.f9933g.m();
            if (z11) {
                strI = n8.h.x();
                strI2 = strI + "+Enterprise";
            }
            String strI3 = ic.f.f9938f.i("downLoadFailureUrl");
            uri = uriW;
            try {
                try {
                    String strI4 = ic.f.f9938f.i("cdn_header_field");
                    if (TextUtils.isEmpty(strI4)) {
                        strI4 = n8.g.P(strI3);
                    }
                    jSONObject2.put("oldOtaVersion", strI);
                    jSONObject2.put("futureOtaVersion", strI2);
                    jSONObject.put("devInfo", jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("errorType", i9);
                    jSONObject3.put("errorKey", "");
                    String str4 = strI2;
                    String str5 = strI;
                    jSONObject3.put("isRooted", n8.g.M0() == 101);
                    jSONObject3.put("components", "");
                    jSONObject3.put("updateComponents", "");
                    jSONObject3.put("isRecruit", n8.g.y1(context));
                    jSONObject3.put("autoDownload", ic.f.f9938f.c("auto_download", false));
                    jSONObject3.put("failedComponentInfo", str);
                    jSONObject3.put("downLoadFailureTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis())));
                    jSONObject3.put("downLoadFailureUrl", strI3);
                    jSONObject3.put(RequestData.TYPE_BRAND, n8.h.c());
                    jSONObject3.put("CDNVendor", strI4);
                    int iB = u4.d.B(context);
                    if (iB == 1) {
                        str3 = "WIFI";
                    } else if (iB != 2) {
                        str3 = iB != 6 ? "OTHER" : "BLUETOOTH";
                    } else {
                        str3 = "MOBILE";
                    }
                    jSONObject3.put("networkType", str3);
                    jSONObject3.put("avgDownloadSpeed", u4.d.q(jG, jM));
                    jSONObject3.put("downloadUrlType", (String) ic.f.f9938f.l("cdn", "download_url_type"));
                    if (!com.oplus.ota.shelf.g.q()) {
                        jSONObject3.put("otaPackageType", String.valueOf(ic.b.f9933g.g()));
                        long jG2 = ic.f.f9938f.g("flow_control_first_check_time", 0L);
                        if (jG2 != 0) {
                            jSONObject3.put("flowControlStartCheckTime", jG2);
                        }
                    }
                    a(jSONObject3, context);
                    jSONObject3.put(RequestData.TYPE_BRAND, Build.BRAND);
                    jSONObject3.put("isEnterpriseUpdate", z11);
                    if (z11) {
                        jSONObject3.put("orderId", ub.a.b());
                    }
                    jSONObject3.put("upgType", n8.g.G0(context));
                    jSONObject3.put("isLocked", n8.g.X0());
                    if (n8.g.B1()) {
                        jSONObject3.put("is_sell_mode", n8.g.B1());
                    }
                    jSONObject3.put("trigger_type", (String) ic.f.f9938f.l("unKnow", "install_entry"));
                    jSONObject.put("eventInfo", jSONObject3);
                    ic.i.f9941f.u(jSONObject.toString(), "download_result_feedback");
                    HashMap map = new HashMap();
                    map.put(str5, n8.g.v0(str5));
                    map.put(str4, n8.g.v0(str4));
                    str2 = "RequestBuilder";
                    try {
                        l.h(str2, "buildOtaDownloadResultRq origin json string = " + jSONObject, map);
                    } catch (Exception e3) {
                        e = e3;
                        l.d(str2, "RequestBuilderupgradeResultFeedback JSONException." + e);
                    }
                } catch (Exception e10) {
                    e = e10;
                    str2 = "RequestBuilder";
                }
            } catch (Exception e11) {
                e = e11;
                str2 = "RequestBuilder";
                l.d(str2, "RequestBuilderupgradeResultFeedback JSONException." + e);
                return D(jSONObject, uri, context, false, "");
            }
        } catch (Exception e12) {
            e = e12;
            uri = uriW;
        }
        return D(jSONObject, uri, context, false, "");
    }

    public static f0 t(JSONObject jSONObject, Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildOtaDownloadResultRq uri = " + uriW.toString());
        l.c("RequestBuilder", "buildOtaDownloadResultRq origin json string = " + jSONObject.toString());
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 u(Context context) {
        URI uri;
        JSONObject jSONObject;
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v3");
        String str = "RequestBuilder";
        l.c("RequestBuilder", "RequestBuilderbuildOtaUserTagDataRq uri = " + uriW.toString());
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("optCode", "OTA_USER_TAG_DATA");
            jSONObject2.put("time", System.currentTimeMillis());
            jSONObject2.put("deviceId", hd.f.a(context));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("otaAppVersion", 17000003);
            jSONObject2.put("devInfo", jSONObject3);
            int i9 = Settings.Global.getInt(context.getContentResolver(), "auto_download_network_type", 1);
            int i10 = Settings.Global.getInt(context.getContentResolver(), "can_update_at_night", 0);
            int iE = ic.i.f9941f.e(0, "manual_check_number");
            int iE2 = ic.i.f9941f.e(0, "taste_check_number");
            int iE3 = ic.i.f9941f.e(0, "manual_download_number");
            int iE4 = ic.i.f9941f.e(0, "manual_install_number");
            int iE5 = ic.i.f9941f.e(0, "enter_recruit_page_number");
            int i11 = Settings.Global.getInt(context.getContentResolver(), "can_notice_recruit", 0);
            long jG = ic.i.f9941f.g("last_recruit_apply_success_time", 0L);
            uri = uriW;
            try {
                long jG2 = ic.i.f9941f.g("last_update_success_time", 0L);
                try {
                    long jG3 = ic.i.f9941f.g("last_taste_update_success_time", 0L);
                    try {
                        int iE6 = ic.i.f9941f.e(0, "last_check_to_upgrade_interval");
                        int iE7 = ic.i.f9941f.e(0, "select_later_button_number");
                        int iE8 = ic.i.f9941f.e(0, "notice_download_dialog_show_number");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("autoDownloadSwitchValue", i9);
                        jSONObject4.put("autoInstallSwitchValue", i10);
                        jSONObject4.put("manualCheckNumber", iE);
                        jSONObject4.put("manualDownloadNumber", iE3);
                        jSONObject4.put("manualInstallNumber", iE4);
                        jSONObject4.put("enterRecruitPageNumber", iE5);
                        jSONObject4.put("tasteCheckNumber", iE2);
                        jSONObject4.put("canNoticeRecruit", i11);
                        jSONObject4.put("lastRecruitApplyTs", jG);
                        jSONObject4.put("lastTasteUpgTs", jG3);
                        jSONObject4.put("lastCheckToUpgInterval", iE6);
                        jSONObject4.put("lastUpgToNowInterval", jG2);
                        jSONObject4.put("selectLaterButtonNumber", iE7);
                        jSONObject4.put("noticeDownloadDialogShowNumber", iE8);
                        jSONObject = jSONObject2;
                        try {
                            jSONObject.put("eventInfo", jSONObject4);
                            str = "RequestBuilder";
                            try {
                                l.h(str, "buildOtaUserTagDataRq origin json string = " + jSONObject, null);
                            } catch (Exception e3) {
                                e = e3;
                                l.d(str, "RequestBuilderbuildOtaUserTagDataRq JSONException." + e);
                            }
                        } catch (Exception e10) {
                            e = e10;
                            str = "RequestBuilder";
                            l.d(str, "RequestBuilderbuildOtaUserTagDataRq JSONException." + e);
                            return D(jSONObject, uri, context, false, "");
                        }
                    } catch (Exception e11) {
                        e = e11;
                        str = "RequestBuilder";
                        jSONObject = jSONObject2;
                    }
                } catch (Exception e12) {
                    e = e12;
                    jSONObject = jSONObject2;
                }
            } catch (Exception e13) {
                e = e13;
                jSONObject = jSONObject2;
                l.d(str, "RequestBuilderbuildOtaUserTagDataRq JSONException." + e);
                return D(jSONObject, uri, context, false, "");
            }
        } catch (Exception e14) {
            e = e14;
            uri = uriW;
        }
        return D(jSONObject, uri, context, false, "");
    }

    public static f0 v(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/feedback/v2");
        l.c("RequestBuilder", "RequestBuilderbuildPushRegisterIdResultRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("optCode", "REGISTER_ID");
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("deviceId", hd.f.a(context));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("otaVersion", n8.h.x());
            jSONObject2.put("registrationId", ic.i.f9941f.i("ota_register_trigger_id"));
            jSONObject.put("devInfo", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("securityPatch", n8.h.n());
            jSONObject3.put("securityPatchVendor", n8.h.F());
            jSONObject3.put("components", I());
            jSONObject.put("eventInfo", jSONObject3);
            l.h("RequestBuilder", "report register: " + jSONObject.toString(), null);
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderbuildPushRegisterIdResultRq JSONException.");
        }
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 w(JSONObject jSONObject, Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/pushFeedback");
        l.c("RequestBuilder", "RequestBuilderbuildPushResultFeedbackRq uri = " + uriW.toString());
        ic.i.f9941f.u(jSONObject.toString(), "push_result_feedback");
        l.h("RequestBuilder", "buildPushResultFeedbackRq origin json string = " + jSONObject.toString(), null);
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 x(Context context) throws Throwable {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/v1/flow/artifactDownloadControl");
        l.c("RequestBuilder", "RequestBuilderflowcontrol buildQueryFlowDownloadControlRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        if (ic.f.f9938f.g("flow_control_first_check_time", 0L) == 0) {
            long jP = com.oplus.ota.downloader.util.b.p(context);
            ic.f.f9938f.s("flow_control_first_check_time", jP);
            l.c("RequestBuilder", "RequestBuilderflowcontrol first obtain serverTimeStamp uri = " + jP);
        }
        try {
            jSONObject.put("startDownloadTime", ic.f.f9938f.g("flow_control_first_check_time", System.currentTimeMillis()));
            jSONObject.put("totalShards", ic.f.f9938f.e(0, "flow_control_shards_count"));
            jSONObject.put("shardsNum", ic.f.f9938f.e(0, "flow_control_shards_number"));
            jSONObject.put("shardSize", ic.f.f9938f.g("flow_control_current_download_shards_size", 0L));
            jSONObject.put("aid", ic.f.f9938f.i("flow_control_aid"));
            jSONObject.put(Fields.VERSION_CODE, ic.f.f9938f.i("flow_control_version_code"));
            jSONObject.put("retryCount", ic.f.f9938f.e(0, "flow_query_refuse_download_count"));
            l.h("RequestBuilder", "flowcontrol buildQueryFlowDownloadControlRq origin json string = " + jSONObject, null);
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderflowcontrol buildQueryFlowDownloadControlRq JSONException.");
        }
        return D(jSONObject, uriW, context, true, "");
    }

    public static f0 y(JSONObject jSONObject, Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/upgradeCheck");
        l.c("RequestBuilder", "RequestBuilderbuildQueryForbidLocalUpdateRq uri = " + uriW.toString());
        l.h("RequestBuilder", "buildQueryForbidLocalUpdateRq origin json string = " + jSONObject.toString(), null);
        return D(jSONObject, uriW, context, false, "");
    }

    public static f0 z(Context context) {
        URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/description/v2");
        l.c("RequestBuilder", "RequestBuilderbuildQueryOTADecriptionRq uri = " + uriW.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mode", n8.g.D0());
            jSONObject.put("bigVersion", ic.i.f9941f.c("is_cross_version_upgrade", false) ? 1 : 0);
            jSONObject.put("deviceId", hd.f.a(context));
            jSONObject.put("maskOtaVersion", (String) ic.i.f9941f.l(n8.h.x(), "mask_ota_version"));
            String string = Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid");
            if (!TextUtils.isEmpty(string)) {
                l.c("RequestBuilder", "add recruitId: " + string);
                jSONObject.put("recruitId", string);
            }
            jSONObject.put("h5LinkVersion", 7);
            l.h("RequestBuilder", "buildQueryOTADecriptionRq origin json string = " + jSONObject, null);
        } catch (Exception unused) {
            l.d("RequestBuilder", "RequestBuilderqueryOTAUpdate JSONException.");
        }
        return D(jSONObject, uriW, context, true, "");
    }
}
