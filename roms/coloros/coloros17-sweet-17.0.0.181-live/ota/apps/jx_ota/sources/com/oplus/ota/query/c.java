package com.oplus.ota.query;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.nearx.tangramconfig.strategy.Fields;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.shelf.s;
import hd.x;
import hd.y;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.j;
import n8.l;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8069a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8070b;
    public Object c;
    public Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8071e;

    public /* synthetic */ c() {
    }

    public static void a(k0 k0Var) {
        if (k0Var == null) {
            l.g("DownloadResultFeedbackRunnable", "ResultFeedbackRunnable HttpResponse responseBody is null");
            return;
        }
        int iB = k0Var.b();
        dc.a.v(iB, "ResultFeedbackRunnable response state is ", "DownloadResultFeedbackRunnable");
        if (iB != 200) {
            l.d("DownloadResultFeedbackRunnable", "ResultFeedbackRunnable response return error.");
        } else {
            l.g("DownloadResultFeedbackRunnable", "upgrade result feedback success!");
            ic.i.f9941f.m("opex_download_result_feedback");
        }
    }

    public void b(int i9) {
        Message message = new Message();
        message.what = i9;
        Bundle bundle = new Bundle();
        bundle.putInt("checkDownType", this.f8070b);
        bundle.putBoolean("is_night_install", ((Boolean) this.f8071e).booleanValue());
        message.setData(bundle);
        ((com.oplus.ota.service.i) this.d).sendMessage(message);
    }

    public void c(int i9) {
        dc.a.m(i9, "setResult ,result = ", "VerifyLocalPackageRunnable");
        com.oplus.ota.service.i iVar = (com.oplus.ota.service.i) this.d;
        Message messageObtainMessage = iVar.obtainMessage();
        messageObtainMessage.what = 11100;
        Bundle bundle = new Bundle();
        bundle.putInt("result", i9);
        messageObtainMessage.setData(bundle);
        iVar.sendMessage(messageObtainMessage);
    }

    public void e(int i9, String str) {
        l.c("VerifyLocalPackageRunnable", "setResult ,result = 2");
        com.oplus.ota.service.i iVar = (com.oplus.ota.service.i) this.d;
        Message messageObtainMessage = iVar.obtainMessage();
        messageObtainMessage.what = 11100;
        Bundle bundle = new Bundle();
        bundle.putInt("result", 2);
        bundle.putString(Constants.MessagerConstants.PATH_KEY, str);
        bundle.putInt("requestSource", i9);
        messageObtainMessage.setData(bundle);
        iVar.sendMessage(messageObtainMessage);
    }

    public int f(String str) {
        File file = new File(str);
        Context context = (Context) this.c;
        ArrayList arrayListV = v6.a.v(context, str);
        int iB = y.b(context, Arrays.asList(new x("local_update", arrayListV)), 20, true);
        if (iB != 0) {
            return iB;
        }
        return v6.a.h0(arrayListV, file.exists() ? file.length() : aa.g.g(context, Uri.parse(str)).k(), this.f8070b, context);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        f0 f0VarD;
        k0 k0Var;
        k0 k0VarF;
        k0 k0Var2;
        k0 k0VarF2;
        int i9 = 0;
        switch (this.f8069a) {
            case 0:
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) ((Context) this.c).getSystemService("power")).newWakeLock(1, "ota:ota_root_feedback");
                wakeLockNewWakeLock.acquire(20000L);
                Context context = (Context) this.c;
                URI uriW = androidx.view.e.w(new StringBuilder(), hd.b.f9625a, "/checkDown/v2");
                l.c("RequestBuilder", "RequestBuilderbuildCheckNewVersionDownRq uri = " + uriW.toString());
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    String strI = ic.f.f9938f.i("new_otaVersion_id");
                    jSONArray.put(strI);
                    HashMap map = new HashMap();
                    map.put(strI, n8.g.v0(strI));
                    jSONObject.put("ids", jSONArray);
                    if (ub.a.f(context)) {
                        jSONObject.put("forbiddenUpdate", "1");
                    }
                    jSONObject.put("mode", n8.g.D0());
                    String string = Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid");
                    if (!TextUtils.isEmpty(string)) {
                        jSONObject.put("recruitId", string);
                    }
                    jSONObject.put("deviceId", hd.f.a(context));
                    JSONArray jSONArray2 = new JSONArray();
                    PackageListInfo packageListInfoH = ic.b.f9933g.h();
                    if (packageListInfoH == null) {
                        l.c("RequestBuilder", " info is null");
                        f0VarD = null;
                    } else {
                        for (int i10 = 0; i10 < packageListInfoH.f7943a.size(); i10++) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("businessCode", packageListInfoH.f7943a.get(i10));
                            jSONObject2.put("imgHash", packageListInfoH.f7945e.get(i10));
                            jSONObject2.put(Fields.VERSION_CODE, packageListInfoH.f7944b.get(i10));
                            jSONObject2.put("versionType", "1");
                            jSONArray2.put(jSONObject2);
                        }
                        jSONObject.put("opexPackage", jSONArray2);
                        l.h("RequestBuilder", "buildCheckNewVersionDownRq origin json string = " + jSONObject.toString(), map);
                        f0VarD = i.D(jSONObject, uriW, context, false, "");
                    }
                } catch (Exception e3) {
                    l.d("RequestBuilder", "RequestBuilderbuildCheckNewVersionDownRq Exception." + e3);
                }
                if (f0VarD == null) {
                    l.d("CheckNewVersionDownRunnable", "CheckNewVersionDownRunnable request is null");
                    if (wakeLockNewWakeLock.isHeld()) {
                        wakeLockNewWakeLock.release();
                        return;
                    }
                    return;
                }
                try {
                    if (Settings.Secure.getInt(((Context) this.c).getContentResolver(), "user_setup_complete", 0) == 1) {
                        OkHttpClient okHttpClientD = OTAApplication.d();
                        synchronized (OTAApplication.f7926e) {
                            k0VarF = ((okhttp3.internal.connection.i) okHttpClientD.newCall(f0VarD)).f();
                            break;
                        }
                        k0Var = k0VarF;
                    } else {
                        k0Var = null;
                    }
                    if (k0Var == null) {
                        l.g("CheckNewVersionDownRunnable", "HttpResponse response is null");
                        b(10005);
                    } else {
                        m0 m0Var = k0Var.f12211g;
                        int iB = k0Var.b();
                        dc.a.v(iB, "QueryOTAHttpTask response state is ", "CheckNewVersionDownRunnable");
                        if (iB != 200) {
                            l.d("CheckNewVersionDownRunnable", "response return error.");
                            b(10005);
                        } else {
                            HashMap map2 = new HashMap();
                            String str = "0";
                            a aVar = new a(map2);
                            if (m0Var == null) {
                                l.d("ResponseParser", "parseCheckNewVersionDownResponse, HttpResponse is null.");
                            } else {
                                try {
                                    JSONObject jSONObject3 = new JSONObject(m0Var.e());
                                    if (jSONObject3.optInt("responseCode") == 200) {
                                        JSONObject jSONObject4 = new JSONObject(v6.a.p(jSONObject3));
                                        l.c("ResponseParser", "checkDown str: " + jSONObject4);
                                        JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject(com.heytap.msp.okipc.Constants.BODY);
                                        if (jSONObjectOptJSONObject != null) {
                                            if (!jSONObjectOptJSONObject.optBoolean("OTA", true)) {
                                                str = "1";
                                            }
                                            aVar.f8065a = str;
                                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("opex");
                                            if (jSONArrayOptJSONArray != null) {
                                                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                                                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                                                    map2.put(jSONObjectOptJSONObject2.optString("businessCode", "") + "_" + jSONObjectOptJSONObject2.optString(Fields.VERSION_CODE, ""), jSONObjectOptJSONObject2.optString(CommandMessage.CODE, ""));
                                                }
                                            }
                                            l.c("ResponseParser", "opexCheckDownResultInfo str: " + map2);
                                            break;
                                        }
                                    }
                                } catch (Exception e10) {
                                    l.c("ResponseParser", "error occur when parsing json" + e10);
                                    e10.printStackTrace();
                                }
                            }
                            l.c("CheckNewVersionDownRunnable", "process call back result: " + aVar);
                            String str2 = aVar.f8065a;
                            if (str2.equals("0")) {
                                ed.a.j((Context) this.c, 1, 0);
                                HashMap map3 = aVar.f8066b;
                                ArrayMap arrayMap = new ArrayMap();
                                ArrayList arrayList = new ArrayList();
                                map3.forEach(new b(arrayList, i9));
                                arrayMap.put("opex_check_down_result_list", arrayList.toString());
                                ed.a.g(arrayMap);
                                dc.a.d(arrayMap, new StringBuilder("report sendOpexCheckDownInfoFeedback: "), "DcsUtil", "2002").onCommon((Context) this.c, "ota_report", "opex_check_down_data", arrayMap);
                                b(10005);
                            } else if (str2.equals("1")) {
                                l.c("CheckNewVersionDownRunnable", "new version has down, clear the data!");
                                String str3 = (String) ic.f.f9938f.l("", "new_otaVersion");
                                if (!TextUtils.isEmpty(str3)) {
                                    OtaAmapiOemClientHooks.onOtaAborted((Context) this.c, str3);
                                }
                                ed.a.j((Context) this.c, 0, 0);
                                n8.g.f(-1, (Context) this.c);
                                n8.g.j((Context) this.c);
                                n8.g.z((Context) this.c, true);
                                n8.g.C((Context) this.c);
                                ic.f.f9938f.p("clearDown_clean_data", true);
                                b(10004);
                            }
                        }
                    }
                    if (k0Var != null) {
                        k0Var.close();
                    }
                    if (wakeLockNewWakeLock.isHeld()) {
                        wakeLockNewWakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    l.d("CheckNewVersionDownRunnable", "" + e11);
                    b(10005);
                    if (wakeLockNewWakeLock.isHeld()) {
                        wakeLockNewWakeLock.release();
                        return;
                    }
                    return;
                }
            case 1:
                String str4 = (String) this.c;
                fa.e eVar = (fa.e) this.f8071e;
                try {
                    s sVar = eVar.f8897b;
                    HashMap map4 = (HashMap) this.d;
                    int i12 = this.f8070b;
                    sVar.getClass();
                    if (!map4.isEmpty()) {
                        s.w(new y.d(sVar, map4, str4, i12));
                        break;
                    }
                } catch (Exception e12) {
                    v8.d.d(5, "DataReconciliationManager", "recordUploadedBatch error: appId=" + str4, e12);
                }
                eVar.r();
                return;
            case 2:
                String str5 = (String) this.f8071e;
                if (str5 == null || str5.isEmpty()) {
                    l.c("VerifyLocalPackageRunnable", "mFilePath is empty or null");
                    c(-8);
                    return;
                }
                l.c("VerifyLocalPackageRunnable", "mFilePath = ".concat(str5));
                boolean zM = ec.g.m();
                int i13 = this.f8070b;
                Context context2 = (Context) this.c;
                if (zM) {
                    String strZ = n8.g.Z(context2, Uri.parse(str5));
                    try {
                        if (strZ.contains("oplus_ota_downgrade.zip") || strZ.contains("oplus_ota_opex_local.zip")) {
                            l.c("VerifyLocalPackageRunnable", "This is vab downgrade package");
                            e(i13, str5);
                        } else {
                            c(f(str5));
                        }
                        return;
                    } catch (Exception e13) {
                        e13.printStackTrace();
                        l.d("VerifyLocalPackageRunnable", "file not found : " + e13.getMessage());
                        c(-7);
                        return;
                    }
                }
                String strZ2 = n8.g.Z(context2, Uri.parse(str5));
                try {
                    if (strZ2.contains("oplus_component_local.zip") || strZ2.contains("oplus_ota_downgrade.zip") || strZ2.contains("oplus_ota_opex_local.zip")) {
                        l.c("VerifyLocalPackageRunnable", "This is none vab downgrade package");
                        e(i13, str5);
                    } else {
                        c(f(str5));
                    }
                    return;
                } catch (Exception e14) {
                    e14.printStackTrace();
                    l.d("VerifyLocalPackageRunnable", "file not found : " + e14.getMessage());
                    c(-7);
                    return;
                }
            default:
                PackageListInfo packageListInfoH2 = ic.b.f9933g.h();
                if (packageListInfoH2 == null || packageListInfoH2.f7943a.size() <= 0) {
                    l.f("DownloadResultFeedbackRunnableno opex update, no need to feedback");
                    return;
                }
                Object systemService = ((Context) this.c).getSystemService("power");
                j.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) systemService).newWakeLock(1, "ota:OpexMountResultFeedbackRunnable");
                wakeLockNewWakeLock2.acquire(20000L);
                try {
                    try {
                        f0 f0VarO = TextUtils.isEmpty((String) this.f8071e) ? i.o(this.f8070b, (Context) this.c, (ArrayList) this.d) : i.p((Context) this.c, (String) this.f8071e);
                        if (f0VarO != null) {
                            ContentResolver contentResolver = ((Context) this.c).getContentResolver();
                            j.f(contentResolver, "getContentResolver(...)");
                            if (Settings.Secure.getInt(contentResolver, "user_setup_complete", 0) == 1) {
                                OkHttpClient okHttpClientD2 = OTAApplication.d();
                                synchronized (OTAApplication.f7926e) {
                                    k0VarF2 = ((okhttp3.internal.connection.i) okHttpClientD2.newCall(f0VarO)).f();
                                }
                                k0Var2 = k0VarF2;
                            } else {
                                k0Var2 = null;
                            }
                            try {
                                a(k0Var2);
                                if (k0Var2 != null) {
                                    k0Var2.close();
                                }
                                if (wakeLockNewWakeLock2.isHeld()) {
                                }
                            } catch (IOException e15) {
                                e = e15;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(e);
                                l.d("DownloadResultFeedbackRunnable", sb2.toString());
                                if (k0Var2 != null) {
                                    k0Var2.close();
                                }
                                if (wakeLockNewWakeLock2.isHeld()) {
                                }
                                return;
                            }
                            return;
                        }
                        l.f("DownloadResultFeedbackRunnableResultFeedbackRunnable request is null");
                        if (!wakeLockNewWakeLock2.isHeld()) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (k0Var2 != null) {
                            k0Var2.close();
                        }
                        if (wakeLockNewWakeLock2.isHeld()) {
                            wakeLockNewWakeLock2.release();
                        }
                        throw th;
                    }
                } catch (IOException e16) {
                    e = e16;
                    k0Var2 = null;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(e);
                    l.d("DownloadResultFeedbackRunnable", sb3.toString());
                    if (k0Var2 != null) {
                        k0Var2.close();
                    }
                    if (wakeLockNewWakeLock2.isHeld()) {
                        wakeLockNewWakeLock2.release();
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    k0Var2 = null;
                    if (k0Var2 != null) {
                        k0Var2.close();
                    }
                    if (wakeLockNewWakeLock2.isHeld()) {
                        wakeLockNewWakeLock2.release();
                    }
                    throw th;
                }
                wakeLockNewWakeLock2.release();
                return;
        }
    }

    public c(ArrayList arrayList, int i9, String str, Context mContext) {
        j.g(mContext, "mContext");
        this.d = arrayList;
        this.f8070b = i9;
        this.f8071e = str;
        this.c = mContext;
    }

    public c(Context context, com.oplus.ota.service.i iVar, int i9, boolean z10) {
        this.c = context;
        this.d = iVar;
        this.f8070b = i9;
        this.f8071e = Boolean.valueOf(z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(int i9, Context mContext, ArrayList arrayList) {
        this(arrayList, i9, "", mContext);
        j.g(mContext, "mContext");
    }

    public c(fa.e eVar, String str, HashMap map, int i9) {
        this.f8071e = eVar;
        this.c = str;
        this.d = map;
        this.f8070b = i9;
    }
}
