package com.oplus.ota.shelf.query;

import android.content.ContentValues;
import android.content.Context;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.heytap.msp.okipc.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.service.i;
import eg.g;
import ic.f;
import n8.l;
import okhttp3.MediaType;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8183b;
    public final i c;

    public /* synthetic */ b(Context context, i iVar, int i9) {
        this.f8182a = i9;
        this.f8183b = context;
        this.c = iVar;
    }

    public void a(CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult checkShelfDescriptionRunnable$ShelfQueryDescriptionResult) {
        int iOrdinal = checkShelfDescriptionRunnable$ShelfQueryDescriptionResult.ordinal();
        if (iOrdinal == 0) {
            l.g("CheckShelfDescriptionRunnable", "shelf has description info!!");
        } else if (iOrdinal == 1) {
            l.g("CheckShelfDescriptionRunnable", "query shelf description error");
        }
        i iVar = this.c;
        iVar.sendMessage(iVar.obtainMessage(MspSdkCode.EXCEPTION_CODE_2006_NO_EXIST_GUIDE_SDK));
    }

    public void b(TasteSotaUpdateRunnable$ShelfQueryUpdateResult tasteSotaUpdateRunnable$ShelfQueryUpdateResult) {
        Message messageObtainMessage;
        new Message();
        if (tasteSotaUpdateRunnable$ShelfQueryUpdateResult.ordinal() != 0) {
            l.g("TasteSotaUpdateRunnable", "shelf update no update");
            ed.a.k(this.f8183b, 0, 1);
            f.f9938f.m("shelf_main_ui_url");
            f.f9938f.m("shelf_panel_url");
            messageObtainMessage = this.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP);
        } else {
            l.g("TasteSotaUpdateRunnable", "shelf update has new update");
            ed.a.k(this.f8183b, 1, 1);
            messageObtainMessage = this.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME);
        }
        this.c.sendMessage(messageObtainMessage);
    }

    public void c(g gVar) {
        PackageListInfo packageListInfoQ = v6.a.Q(gVar, true);
        if (packageListInfoQ == null) {
            b(TasteSotaUpdateRunnable$ShelfQueryUpdateResult.NO_UPDATE);
            return;
        }
        l.g("TasteSotaUpdateRunnable", "saveOTAUpdateResponse: " + packageListInfoQ.toString());
        for (int i9 = 0; i9 < packageListInfoQ.f7943a.size(); i9++) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("package_name", (String) packageListInfoQ.f7943a.get(i9));
            contentValues.put("version_name", (String) packageListInfoQ.f7944b.get(i9));
            contentValues.put(com.heytap.mcssdk.mode.Message.TYPE, (Integer) packageListInfoQ.c.get(i9));
            contentValues.put("size", (Long) packageListInfoQ.d.get(i9));
            contentValues.put("md5", (String) packageListInfoQ.f7945e.get(i9));
            contentValues.put("url", (String) packageListInfoQ.f7947g.get(i9));
            contentValues.put("active_url", (String) packageListInfoQ.f7948h.get(i9));
            contentValues.put(Constants.ID, (String) packageListInfoQ.f7952r.get(i9));
            contentValues.put("streaming_property_files", (String) packageListInfoQ.f7953s.get(i9));
            contentValues.put("streaming_extra_params", (String) packageListInfoQ.f7954t.get(i9));
            contentValues.put("streaming_properties", (String) packageListInfoQ.f7955u.get(i9));
            contentValues.put("apk_sota_name", (String) packageListInfoQ.f7957w.get(i9));
            contentValues.put("apk_sota_version", (String) packageListInfoQ.x.get(i9));
            contentValues.put("apk_request_version", (String) packageListInfoQ.f7958y.get(i9));
            contentValues.put("size_all", (Long) packageListInfoQ.f7959z.get(i9));
            contentValues.put("md5_all", (String) packageListInfoQ.A.get(i9));
            contentValues.put("patch_result", (Integer) packageListInfoQ.B.get(i9));
            contentValues.put("patch_fail_reason", (String) packageListInfoQ.C.get(i9));
            contentValues.put("rus_code", (String) packageListInfoQ.D.get(i9));
            contentValues.put("rus_package_names", (String) packageListInfoQ.E.get(i9));
            contentValues.put("rus_is_txt", (Integer) packageListInfoQ.F.get(i9));
            contentValues.put("source_md5", (String) packageListInfoQ.G.get(i9));
            l.c("TasteSotaUpdateRunnable", "insert value: " + contentValues.toString());
            ic.b.f9933g.a(contentValues);
        }
        b(TasteSotaUpdateRunnable$ShelfQueryUpdateResult.HAS_NEW_UPDATE);
    }

    public void e(m0 m0Var) {
        if (m0Var == null) {
            l.d("ResponseParser", "parseShelfOtaDescriptionResponse, HttpResponse is null.");
        } else {
            try {
                String strE = m0Var.e();
                if (TextUtils.isEmpty(strE)) {
                    l.d("ResponseParser", "parseShelfOtaDescriptionResponse, entity is null.");
                } else {
                    l.c("ResponseParser", "parseShelfOtaDescriptionResponse entity = " + strE);
                    JSONObject jSONObject = new JSONObject(strE);
                    if (jSONObject.optInt("responseCode") == 200) {
                        JSONObject jSONObject2 = new JSONObject(v6.a.p(jSONObject));
                        String strOptString = jSONObject2.optString("url");
                        String strOptString2 = jSONObject2.optString("panel");
                        String strOptString3 = jSONObject2.optString("versionTypeH5");
                        f.f9938f.u(strOptString, "shelf_main_ui_url");
                        f.f9938f.u(strOptString2, "shelf_panel_url");
                        f.f9938f.u(strOptString3, "new_version_type");
                        a(CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult.HAS_DESCRIPTION);
                        return;
                    }
                    l.c("ResponseParser", "parseShelfOtaDescriptionResponse errorStr = " + jSONObject.optString("errMsg"));
                }
            } catch (Exception e3) {
                l.c("ResponseParser", "parseShelfOtaDescriptionResponse error occur when parsing json");
                e3.printStackTrace();
            }
        }
        a(CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult.QUERY_ERROR);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8182a) {
            case 0:
                synchronized (OTAApplication.f7926e) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8183b.getSystemService("power")).newWakeLock(1, "ota:CheckShelfDescriptionRunnable");
                    wakeLockNewWakeLock.acquire(20000L);
                    try {
                        k0 k0VarF = Settings.Secure.getInt(this.f8183b.getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(com.oplus.ota.query.i.d(this.f8183b))).f() : null;
                        if (k0VarF == null) {
                            l.g("CheckShelfDescriptionRunnable", "HttpResponse response is null");
                            a(CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult.QUERY_ERROR);
                        } else {
                            m0 m0Var = k0VarF.f12211g;
                            int iB = k0VarF.b();
                            l.g("CheckShelfDescriptionRunnable", "QueryOTAHttpTask response state is " + iB);
                            if (iB != 200) {
                                l.c("CheckShelfDescriptionRunnable", "Http response return error.");
                                a(CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult.QUERY_ERROR);
                            } else {
                                e(m0Var);
                            }
                        }
                        if (k0VarF != null) {
                            k0VarF.close();
                        }
                        if (wakeLockNewWakeLock.isHeld()) {
                            wakeLockNewWakeLock.release();
                        }
                    } catch (Exception e3) {
                        l.d("CheckShelfDescriptionRunnable", "" + e3);
                        if (wakeLockNewWakeLock.isHeld()) {
                            wakeLockNewWakeLock.release();
                        }
                        a(CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult.QUERY_ERROR);
                        return;
                    }
                    break;
                }
                return;
            default:
                synchronized (OTAApplication.f7926e) {
                    try {
                        PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) this.f8183b.getSystemService("power")).newWakeLock(1, "ota:TasteSotaUpdateRunnable");
                        wakeLockNewWakeLock2.acquire(20000L);
                        c(m0.c(f.f9938f.i("taste_sota_version_data"), MediaType.get("application/json; charset=utf-8")));
                        if (wakeLockNewWakeLock2.isHeld()) {
                            wakeLockNewWakeLock2.release();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
        }
    }
}
