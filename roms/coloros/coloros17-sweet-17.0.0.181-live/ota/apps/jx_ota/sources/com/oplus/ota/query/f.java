package com.oplus.ota.query;

import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.msp.okipc.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.db.PackageListInfo;
import n8.l;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8084b;
    public final com.oplus.ota.service.i c;

    public /* synthetic */ f(Context context, com.oplus.ota.service.i iVar, int i9) {
        this.f8083a = i9;
        this.f8084b = context;
        this.c = iVar;
    }

    public void a(QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult queryFlowControlDownloadRunnable$QueryFlowControlDownloadResult) {
        Message messageObtainMessage;
        if (queryFlowControlDownloadRunnable$QueryFlowControlDownloadResult.ordinal() != 0) {
            int iE = ic.f.f9938f.e(0, "flow_query_retry_count");
            l.g("QueryFlowControlDownloadRunnable", "query flow control failed, current retryCount is " + iE + " need to +1");
            ic.f.f9938f.r(iE + 1, "flow_query_retry_count");
            messageObtainMessage = this.c.obtainMessage(13007);
        } else {
            l.g("QueryFlowControlDownloadRunnable", "query flow control success");
            messageObtainMessage = this.c.obtainMessage(13006);
        }
        messageObtainMessage.setData(new Bundle());
        this.c.sendMessage(messageObtainMessage);
    }

    public void b(m0 m0Var) {
        if (m0Var == null) {
            l.d("ResponseParser", "flowcontrol parseFlowControlDownloadResponse, HttpResponse is null.");
        } else {
            try {
                String strE = m0Var.e();
                if (TextUtils.isEmpty(strE)) {
                    l.d("ResponseParser", "flowcontrol parseFlowControlDownloadResponse, entity is null.");
                } else {
                    l.c("ResponseParser", "flowcontrol parseFlowControlDownloadResponse entity = " + strE);
                    JSONObject jSONObject = new JSONObject(strE);
                    if (jSONObject.optInt(CommandMessage.CODE) == 200) {
                        jSONObject.optString("traceId");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ClientDataEntity.COL_DATA);
                        if (jSONObjectOptJSONObject != null) {
                            boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("isPassed");
                            ic.f.f9938f.p("flow_control_is_passed", zOptBoolean);
                            if (zOptBoolean) {
                                ic.f.f9938f.r(0, "flow_query_retry_count");
                                ic.f.f9938f.s("flow_control_interval", 0L);
                            } else {
                                long jOptLong = jSONObjectOptJSONObject.optLong("interval");
                                if (jOptLong <= 0 || jOptLong > 86400000) {
                                    ic.f.f9938f.r(0, "flow_control_interval");
                                    l.c("ResponseParser", "flowcontrol the interval is less than 0 or more than 24 hours, so consider query fail");
                                } else {
                                    int iE = ic.f.f9938f.e(0, "flow_query_refuse_download_count");
                                    int iE2 = ic.f.f9938f.e(0, "flow_query_refuse_download_total_count");
                                    l.c("ResponseParser", "flowcontrol current flow control is reject by server and now is: " + iE + "and current total reject time is: " + iE2 + " so need to +1");
                                    ic.f.f9938f.r(iE + 1, "flow_query_refuse_download_count");
                                    ic.f.f9938f.r(iE2 + 1, "flow_query_refuse_download_total_count");
                                    ic.f.f9938f.s("flow_control_interval", jOptLong);
                                    ic.f.f9938f.r(0, "flow_query_retry_count");
                                }
                            }
                            a(QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult.QUERY_SUCCESS);
                            return;
                        }
                        l.c("ResponseParser", "flowcontrol data is null");
                    } else {
                        l.c("ResponseParser", "flowcontrol parseFlowControlDownloadResponse errorStr = " + jSONObject.optString(com.heytap.mcssdk.mode.Message.MESSAGE));
                    }
                }
            } catch (Exception e3) {
                l.c("ResponseParser", "flowcontrol parseFlowControlDownloadResponse error occur when parsing json " + e3.getMessage());
            }
        }
        a(QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult.QUERY_ERROR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        k0 k0VarF;
        Object[] objArr;
        switch (this.f8083a) {
            case 0:
                synchronized (OTAApplication.f7926e) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8084b.getSystemService("power")).newWakeLock(1, "ota:QueryFlowControlDownloadRunnable");
                    wakeLockNewWakeLock.acquire(20000L);
                    try {
                        k0 k0VarF2 = Settings.Secure.getInt(this.f8084b.getContentResolver(), "user_setup_complete", 0) == 1 ? ((okhttp3.internal.connection.i) OTAApplication.d().newCall(i.x(this.f8084b))).f() : null;
                        if (k0VarF2 == null) {
                            l.g("QueryFlowControlDownloadRunnable", "HttpResponse response is null");
                            a(QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult.QUERY_ERROR);
                        } else {
                            m0 m0Var = k0VarF2.f12211g;
                            int iB = k0VarF2.b();
                            l.g("QueryFlowControlDownloadRunnable", "QueryFlowControlDownloadRunnable response state is " + iB);
                            if (iB != 200) {
                                l.c("QueryFlowControlDownloadRunnable", "Http response return error.");
                                a(QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult.QUERY_ERROR);
                            } else {
                                b(m0Var);
                            }
                        }
                        if (k0VarF2 != null) {
                            k0VarF2.close();
                        }
                        if (wakeLockNewWakeLock.isHeld()) {
                            wakeLockNewWakeLock.release();
                        }
                    } catch (Exception e3) {
                        l.d("QueryFlowControlDownloadRunnable", "" + e3);
                        if (wakeLockNewWakeLock.isHeld()) {
                            wakeLockNewWakeLock.release();
                        }
                        a(QueryFlowControlDownloadRunnable$QueryFlowControlDownloadResult.QUERY_ERROR);
                        return;
                    }
                    break;
                }
                return;
            case 1:
                PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) this.f8084b.getSystemService("power")).newWakeLock(1, "ota:ota_root_feedback");
                wakeLockNewWakeLock2.acquire(20000L);
                try {
                    f0 f0VarB = i.b(this.f8084b);
                    if (Settings.Secure.getInt(this.f8084b.getContentResolver(), "user_setup_complete", 0) == 1) {
                        OkHttpClient okHttpClientD = OTAApplication.d();
                        synchronized (OTAApplication.f7926e) {
                            k0VarF = ((okhttp3.internal.connection.i) okHttpClientD.newCall(f0VarB)).f();
                            break;
                        }
                    } else {
                        k0VarF = null;
                    }
                    if (k0VarF != null) {
                        m0 m0Var2 = k0VarF.f12211g;
                        int iB2 = k0VarF.b();
                        dc.a.v(iB2, "QueryOTAHttpTask response state is ", "CheckQuestionnaireRunnable");
                        if (iB2 == 200) {
                            h hVar = new h();
                            hVar.f8088a = -1;
                            hVar.f8089b = 7;
                            if (m0Var2 == null) {
                                l.d("ResponseParser", "parseQuestionnaireResponse, HttpResponse is null.");
                            } else {
                                try {
                                    String strE = m0Var2.e();
                                    if (TextUtils.isEmpty(strE)) {
                                        l.d("ResponseParser", "parseQuestionnaireResponse, body is null.");
                                    } else {
                                        l.c("ResponseParser", "parseQuestionnaireResponse entity = " + strE);
                                        JSONObject jSONObject = new JSONObject(v6.a.p(new JSONObject(strE)));
                                        boolean zOptBoolean = jSONObject.optBoolean("questionnaireEnable", false);
                                        hVar.f8088a = zOptBoolean ? 1 : 0;
                                        if (zOptBoolean) {
                                            hVar.f8089b = v6.a.O(jSONObject);
                                        }
                                    }
                                } catch (Exception e10) {
                                    l.c("ResponseParser", "parseQuestionnaireResponse error occur when parsing json");
                                    e10.printStackTrace();
                                }
                            }
                            StringBuilder sb2 = new StringBuilder("processCheckQuestionnaireCallbackData result: ");
                            sb2.append(hVar.f8088a);
                            sb2.append(", delayDays: ");
                            dc.a.r(sb2, hVar.f8089b, "CheckQuestionnaireRunnable");
                            int i9 = hVar.f8088a;
                            if (i9 == 0) {
                                l.c("CheckQuestionnaireRunnable", "questionnaireEnable is off , clear questionnaire alarm!");
                                Message message = new Message();
                                message.what = 10010;
                                message.obj = hVar;
                                this.c.sendMessage(message);
                            } else if (i9 == 1) {
                                l.c("CheckQuestionnaireRunnable", "questionnaireEnable is on , add questionnaire alarm!");
                                Message message2 = new Message();
                                message2.what = 10009;
                                message2.obj = hVar;
                                this.c.sendMessage(message2);
                            }
                        } else if (iB2 == 204 || iB2 == 304 || iB2 == 403 || iB2 == 404) {
                            l.d("CheckQuestionnaireRunnable", "response no content.");
                        } else {
                            switch (iB2) {
                                case Constants.STATUS_INTER_ERROR /* 500 */:
                                case 501:
                                case Constants.STATUS_ERROR_ROUTE /* 502 */:
                                case Constants.STATUS_ERROR_KIT_UNCAUGHT /* 503 */:
                                case Constants.STATUS_ERROR_TIMEOUT /* 504 */:
                                    l.d("CheckQuestionnaireRunnable", "response return error.");
                            }
                        }
                        break;
                    } else {
                        l.g("CheckQuestionnaireRunnable", "HttpResponse response is null");
                    }
                    if (k0VarF != null) {
                        k0VarF.close();
                    }
                    if (wakeLockNewWakeLock2.isHeld()) {
                        wakeLockNewWakeLock2.release();
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    l.d("CheckQuestionnaireRunnable", "" + e11);
                    if (wakeLockNewWakeLock2.isHeld()) {
                        wakeLockNewWakeLock2.release();
                        return;
                    }
                    return;
                }
            default:
                PowerManager.WakeLock wakeLockNewWakeLock3 = ((PowerManager) this.f8084b.getSystemService("power")).newWakeLock(1, "ota:ota_query_zip");
                wakeLockNewWakeLock3.acquire(20000L);
                PackageListInfo packageListInfoM = v6.a.M(m0.c(ic.f.f9938f.i("taste_version_data"), MediaType.get("application/json; charset=utf-8")), this.f8084b, true, "taste");
                char c = 0;
                if (packageListInfoM != null) {
                    l.g("TasteOTAUpdateRunnable", "saveOTAUpdateResponse: " + packageListInfoM.toString());
                    for (int i10 = 0; i10 < packageListInfoM.f7943a.size(); i10++) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("package_name", (String) packageListInfoM.f7943a.get(i10));
                        contentValues.put("version_name", (String) packageListInfoM.f7944b.get(i10));
                        contentValues.put(com.heytap.mcssdk.mode.Message.TYPE, (Integer) packageListInfoM.c.get(i10));
                        contentValues.put("size", (Long) packageListInfoM.d.get(i10));
                        contentValues.put("md5", (String) packageListInfoM.f7945e.get(i10));
                        contentValues.put("url", (String) packageListInfoM.f7947g.get(i10));
                        contentValues.put("active_url", (String) packageListInfoM.f7948h.get(i10));
                        contentValues.put(Constants.ID, (String) packageListInfoM.f7952r.get(i10));
                        contentValues.put("streaming_property_files", (String) packageListInfoM.f7953s.get(i10));
                        contentValues.put("streaming_extra_params", (String) packageListInfoM.f7954t.get(i10));
                        contentValues.put("streaming_properties", (String) packageListInfoM.f7955u.get(i10));
                        l.c("TasteOTAUpdateRunnable", "insert value: " + contentValues.toString());
                        ic.b.f9933g.a(contentValues);
                    }
                    objArr = 1;
                } else {
                    l.d("TasteOTAUpdateRunnable", "updateResInfo is null");
                    objArr = -1;
                }
                if (objArr == -1) {
                    ed.a.k(this.f8084b, 0, 0);
                    c = 5;
                } else if (objArr == 1) {
                    n8.g.K2(this.f8084b);
                    ed.a.k(this.f8084b, 1, 0);
                    c = 2;
                }
                l.g("TasteOTAUpdateRunnable", "ota has update info!!");
                if (c == 2) {
                    l.g("TasteOTAUpdateRunnable", "ota has update info!!");
                    this.c.sendMessage(this.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2003_MISS_SDK_KIT_NAME));
                } else if (c != 5) {
                    l.g("TasteOTAUpdateRunnable", "default no update");
                    this.c.sendMessage(this.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP));
                } else {
                    l.g("TasteOTAUpdateRunnable", "ota don`t have update info!!");
                    this.c.sendMessage(this.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP));
                }
                try {
                    Thread.sleep(200L);
                    break;
                } catch (InterruptedException e12) {
                    e12.printStackTrace();
                }
                if (wakeLockNewWakeLock3.isHeld()) {
                    wakeLockNewWakeLock3.release();
                    return;
                }
                return;
        }
    }
}
