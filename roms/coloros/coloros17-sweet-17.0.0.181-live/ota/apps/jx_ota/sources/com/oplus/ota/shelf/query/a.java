package com.oplus.ota.shelf.query;

import android.content.ContentValues;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.heytap.msp.okipc.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.db.PackageListInfo;
import ic.f;
import ic.i;
import java.util.ArrayList;
import n8.l;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f8177b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8181h;

    public a(Context context, Handler handler, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, String str) {
        this.f8176a = context;
        this.f8177b = handler;
        this.c = arrayList;
        this.d = arrayList2;
        this.f8178e = arrayList3;
        this.f8179f = arrayList4;
        this.f8180g = str;
    }

    public final void a(CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult) {
        Message messageObtainMessage;
        new Message();
        if (checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult.ordinal() != 0) {
            l.g("CheckNewShelfOtaUpdateRunnable", "shelf update no update");
            if (this.f8181h) {
                Settings.Global.putInt(this.f8176a.getContentResolver(), "oplus.ota.hasCheckUpdate", 2);
                i.f9941f.m("taste");
                return;
            } else {
                ed.a.k(this.f8176a, 0, 1);
                f.f9938f.m("shelf_main_ui_url");
                f.f9938f.m("shelf_panel_url");
                messageObtainMessage = this.f8177b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP);
            }
        } else {
            l.g("CheckNewShelfOtaUpdateRunnable", "shelf update has new update");
            ed.a.k(this.f8176a, 1, 1);
            messageObtainMessage = this.f8177b.obtainMessage(MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME);
        }
        this.f8177b.sendMessage(messageObtainMessage);
    }

    public final void b(m0 m0Var) {
        PackageListInfo packageListInfoQ;
        this.f8181h = i.f9941f.c("taste", false);
        l.g("CheckNewShelfOtaUpdateRunnable", "mTasteMode = " + this.f8181h);
        if (this.f8181h) {
            packageListInfoQ = null;
            if (m0Var == null) {
                l.d("ResponseParser", "parseTasteSotaResponse, HttpResponse is null.");
            } else {
                PackageListInfo packageListInfo = new PackageListInfo();
                try {
                    String strE = m0Var.e();
                    if (TextUtils.isEmpty(strE)) {
                        l.d("ResponseParser", "parseTasteSotaResponse, entity is null.");
                    } else {
                        l.c("ResponseParser", "parseTasteSotaResponse entity = " + strE);
                        JSONObject jSONObject = new JSONObject(strE);
                        if (jSONObject.optInt("responseCode") != 200) {
                            l.c("ResponseParser", "parseTasteSotaResponse errorStr = " + jSONObject.optString("errMsg"));
                        } else {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(v6.a.p(jSONObject)).optJSONObject("moduleMap");
                            if (jSONObjectOptJSONObject != null) {
                                String[] strArr = {"apk", "opex", "rus", "apex"};
                                boolean z10 = false;
                                for (int i9 = 0; i9 < 4; i9++) {
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(strArr[i9]);
                                    if (jSONArrayOptJSONArray != null) {
                                        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                                            if (jSONObjectOptJSONObject2 != null) {
                                                packageListInfo.f7943a.add(jSONObjectOptJSONObject2.optString("moduleName"));
                                            }
                                        }
                                        z10 = true;
                                    }
                                }
                                if (!z10 || packageListInfo.f7943a.isEmpty()) {
                                    l.c("ResponseParser", "check update error, parseTasteSotaResponse return null");
                                } else {
                                    f.f9938f.u(strE, "taste_sota_version_data");
                                    packageListInfoQ = packageListInfo;
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    l.e("ResponseParser", "parseTasteSotaResponse error occur when parsing json", e3);
                }
            }
        } else {
            packageListInfoQ = v6.a.Q(m0Var, false);
        }
        if (packageListInfoQ == null) {
            a(CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult.NO_UPDATE);
            return;
        }
        if (this.f8181h) {
            Settings.Global.putInt(this.f8176a.getContentResolver(), "oplus.ota.hasCheckUpdate", 1);
            i.f9941f.m("taste");
            return;
        }
        l.g("CheckNewShelfOtaUpdateRunnable", "saveOTAUpdateResponse: " + packageListInfoQ.toString());
        for (int i11 = 0; i11 < packageListInfoQ.f7943a.size(); i11++) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("package_name", (String) packageListInfoQ.f7943a.get(i11));
            contentValues.put("version_name", (String) packageListInfoQ.f7944b.get(i11));
            contentValues.put(com.heytap.mcssdk.mode.Message.TYPE, (Integer) packageListInfoQ.c.get(i11));
            contentValues.put("size", (Long) packageListInfoQ.d.get(i11));
            contentValues.put("md5", (String) packageListInfoQ.f7945e.get(i11));
            contentValues.put("url", (String) packageListInfoQ.f7947g.get(i11));
            contentValues.put("active_url", (String) packageListInfoQ.f7948h.get(i11));
            contentValues.put(Constants.ID, (String) packageListInfoQ.f7952r.get(i11));
            contentValues.put("streaming_property_files", (String) packageListInfoQ.f7953s.get(i11));
            contentValues.put("streaming_extra_params", (String) packageListInfoQ.f7954t.get(i11));
            contentValues.put("streaming_properties", (String) packageListInfoQ.f7955u.get(i11));
            contentValues.put("apk_sota_name", (String) packageListInfoQ.f7957w.get(i11));
            contentValues.put("apk_sota_version", (String) packageListInfoQ.x.get(i11));
            contentValues.put("apk_request_version", (String) packageListInfoQ.f7958y.get(i11));
            contentValues.put("size_all", (Long) packageListInfoQ.f7959z.get(i11));
            contentValues.put("md5_all", (String) packageListInfoQ.A.get(i11));
            contentValues.put("patch_result", (Integer) packageListInfoQ.B.get(i11));
            contentValues.put("patch_fail_reason", (String) packageListInfoQ.C.get(i11));
            contentValues.put("rus_code", (String) packageListInfoQ.D.get(i11));
            contentValues.put("rus_package_names", (String) packageListInfoQ.E.get(i11));
            contentValues.put("rus_is_txt", (Integer) packageListInfoQ.F.get(i11));
            contentValues.put("source_md5", (String) packageListInfoQ.G.get(i11));
            l.c("CheckNewShelfOtaUpdateRunnable", "insert value: " + contentValues.toString());
            ic.b.f9933g.a(contentValues);
        }
        a(CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult.HAS_NEW_UPDATE);
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (OTAApplication.f7926e) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8176a.getSystemService("power")).newWakeLock(1, "ota:CheckNewShelfOtaUpdateRunnable");
            wakeLockNewWakeLock.acquire(20000L);
            try {
                k0 k0VarF = Settings.Secure.getInt(this.f8176a.getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(com.oplus.ota.query.i.f(this.f8176a, this.c, this.d, this.f8178e, this.f8179f, this.f8180g))).f() : null;
                if (k0VarF == null) {
                    l.g("CheckNewShelfOtaUpdateRunnable", "HttpResponse response is null");
                    a(CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult.QUERY_ERROR);
                } else {
                    int iB = k0VarF.b();
                    l.g("CheckNewShelfOtaUpdateRunnable", "QueryOTAHttpTask response state is " + iB);
                    if (iB != 200) {
                        l.c("CheckNewShelfOtaUpdateRunnable", "Http response return error.");
                        a(CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult.QUERY_ERROR);
                    } else {
                        b(k0VarF.f12211g);
                    }
                }
                if (k0VarF != null) {
                    k0VarF.close();
                }
                if (wakeLockNewWakeLock.isHeld()) {
                    wakeLockNewWakeLock.release();
                }
            } catch (Exception e3) {
                l.d("CheckNewShelfOtaUpdateRunnable", "" + e3);
                if (wakeLockNewWakeLock.isHeld()) {
                    wakeLockNewWakeLock.release();
                }
                a(CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult.QUERY_ERROR);
            }
        }
    }
}
