package ad;

import android.content.ContentResolver;
import android.content.Context;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.heytap.msp.okipc.Constants;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.query.i;
import ic.h;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.j;
import n8.g;
import n8.l;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f236b;

    public /* synthetic */ c(Context context, int i9) {
        this.f235a = i9;
        this.f236b = context;
    }

    public static void a(k0 k0Var) {
        if (k0Var == null) {
            l.g("OpexCheckResultFeedbackRunnable", "ResultFeedbackRunnable HttpResponse responseBody is null");
            return;
        }
        int iB = k0Var.b();
        dc.a.v(iB, "ResultFeedbackRunnable response state is ", "OpexCheckResultFeedbackRunnable");
        if (iB == 200) {
            l.g("OpexCheckResultFeedbackRunnable", "check result feedback success!");
        } else {
            l.d("OpexCheckResultFeedbackRunnable", "ResultFeedbackRunnable response return error.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:98:0x0206  */
    @Override // java.lang.Runnable
    public final void run() {
        CountDownLatch countDownLatch;
        int i9;
        k0 k0VarF;
        k0 k0VarF2 = null;
        switch (this.f235a) {
            case 0:
                synchronized (OTAApplication.f7926e) {
                    l.c("PushRegisterIdFeedbackRunnable", "start to report registerID");
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f236b.getSystemService("power")).newWakeLock(1, "ota:PushRegisterIdFeedbackRunnable");
                    wakeLockNewWakeLock.acquire(20000L);
                    try {
                        f0 f0VarV = i.v(this.f236b);
                        if (f0VarV == null) {
                            l.g("PushRegisterIdFeedbackRunnable", "PushRegisterIdFeedbackRunnablebuildPushResultFeedbackRq request is null");
                            if (wakeLockNewWakeLock.isHeld()) {
                                wakeLockNewWakeLock.release();
                            }
                            return;
                        }
                        int i10 = Settings.Secure.getInt(this.f236b.getContentResolver(), "user_setup_complete", 0);
                        if (i10 == 1) {
                            k0VarF2 = ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarV)).f();
                        } else {
                            l.c("PushRegisterIdFeedbackRunnable", "user not setup:" + i10);
                        }
                        if (k0VarF2 == null) {
                            l.d("PushRegisterIdFeedbackRunnable", "PushRegisterId HttpResponse responseBody is null");
                        } else {
                            int iB = k0VarF2.b();
                            if (iB == 200) {
                                l.c("PushRegisterIdFeedbackRunnable", "PushRegisterId success, code:" + iB);
                            } else {
                                l.d("PushRegisterIdFeedbackRunnable", "PushRegisterId response return error, code:" + iB);
                            }
                        }
                        if (k0VarF2 != null) {
                            k0VarF2.close();
                        }
                        if (wakeLockNewWakeLock.isHeld()) {
                            wakeLockNewWakeLock.release();
                        }
                        return;
                    } catch (Exception e3) {
                        l.d("PushRegisterIdFeedbackRunnable", "" + e3);
                    }
                }
                break;
            case 1:
                try {
                    com.oplus.drs.rom.sdk.comm.util.c.j(this.f236b);
                    if (countDownLatch != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    countDownLatch = com.oplus.drs.rom.sdk.comm.util.c.f7734i;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            case 2:
                PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) this.f236b.getSystemService("power")).newWakeLock(1, "ota:CheckRecruitPromoteRunnable");
                wakeLockNewWakeLock2.acquire(20000L);
                try {
                    f0 f0VarC = i.c(this.f236b);
                    if (Settings.Secure.getInt(this.f236b.getContentResolver(), "user_setup_complete", 0) == 1) {
                        OkHttpClient okHttpClientD = OTAApplication.d();
                        synchronized (OTAApplication.f7926e) {
                            k0VarF2 = ((okhttp3.internal.connection.i) okHttpClientD.newCall(f0VarC)).f();
                            break;
                        }
                    }
                    if (k0VarF2 == null) {
                        l.g("CheckRecruitPromoteRunnable", "HttpResponse response is null");
                    } else {
                        m0 m0Var = k0VarF2.f12211g;
                        int iB2 = k0VarF2.b();
                        dc.a.v(iB2, "QueryOTAHttpTask response state is ", "CheckRecruitPromoteRunnable");
                        if (iB2 != 200) {
                            l.c("CheckRecruitPromoteRunnable", "Httpresponse return error.");
                        } else {
                            if (m0Var == null) {
                                l.d("ResponseParser", "parseRecruitPromoteResponse, HttpResponse is null.");
                            } else {
                                try {
                                    String strE = m0Var.e();
                                    if (TextUtils.isEmpty(strE)) {
                                        l.d("ResponseParser", "parseRecruitPromoteResponse, body is null.");
                                    } else {
                                        l.c("ResponseParser", "parseRecruitPromoteResponse entity = " + strE);
                                        JSONObject jSONObject = new JSONObject(strE);
                                        if (jSONObject.optInt("responseCode") == 200) {
                                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Constants.BODY);
                                            if (jSONObjectOptJSONObject != null) {
                                                String strOptString = jSONObjectOptJSONObject.optString("recruitAid");
                                                String str = g.f11863a;
                                                if (strOptString.equalsIgnoreCase((String) ic.g.f9939f.l("", "recruit_promote_recruitaid_last_show"))) {
                                                    l.c("ResponseParser", "is same recruit promote , return");
                                                } else {
                                                    String strOptString2 = jSONObjectOptJSONObject.optString("noticeTitle");
                                                    String strOptString3 = jSONObjectOptJSONObject.optString("noticeContent");
                                                    long jOptLong = jSONObjectOptJSONObject.optLong("recruitEndTime");
                                                    ic.g.f9939f.u(strOptString, "recruit_promote_recruitaid");
                                                    ic.g.f9939f.u(strOptString2, "recruit_promote_noticetitle");
                                                    ic.g.f9939f.u(strOptString3, "recruit_promote_noticecontent");
                                                    ic.g.f9939f.s("recruit_promote_recruitendtime", jOptLong);
                                                    i9 = 1;
                                                }
                                                dc.a.m(i9, "processCheckRecruitPromoteResponseCallbackData result: ", "CheckRecruitPromoteRunnable");
                                                if (i9 != 0) {
                                                    l.c("CheckRecruitPromoteRunnable", "Recruit promote no update");
                                                } else if (i9 == 1) {
                                                    l.c("CheckRecruitPromoteRunnable", "Recruit promote has update");
                                                    if (hd.b.f9630h && g.x1()) {
                                                        new h(this.f236b, 0).p("upgrade_testing_notify_flag", true);
                                                        g.r2(1, this.f236b);
                                                    }
                                                }
                                            }
                                        } else {
                                            l.c("ResponseParser", "parseRecruitPromoteResponse errorStr = " + jSONObject.getString("errMsg"));
                                        }
                                    }
                                } catch (Exception e10) {
                                    l.c("ResponseParser", "parseRecruitPromoteResponse error occur when parsing json");
                                    e10.printStackTrace();
                                }
                            }
                            i9 = 0;
                            dc.a.m(i9, "processCheckRecruitPromoteResponseCallbackData result: ", "CheckRecruitPromoteRunnable");
                            if (i9 != 0) {
                                l.c("CheckRecruitPromoteRunnable", "Recruit promote no update");
                            } else if (i9 == 1) {
                                l.c("CheckRecruitPromoteRunnable", "Recruit promote has update");
                                if (hd.b.f9630h) {
                                    new h(this.f236b, 0).p("upgrade_testing_notify_flag", true);
                                    g.r2(1, this.f236b);
                                }
                            }
                        }
                    }
                    if (k0VarF2 != null) {
                        k0VarF2.close();
                    }
                    if (wakeLockNewWakeLock2.isHeld()) {
                        wakeLockNewWakeLock2.release();
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    l.d("CheckRecruitPromoteRunnable", "" + e11);
                    if (wakeLockNewWakeLock2.isHeld()) {
                        wakeLockNewWakeLock2.release();
                        return;
                    }
                    return;
                }
            default:
                PackageListInfo packageListInfoH = ic.b.f9933g.h();
                if (packageListInfoH == null || packageListInfoH.f7943a.size() <= 0) {
                    l.f("OpexCheckResultFeedbackRunnableno opex update, no need to feedback");
                    return;
                }
                Object systemService = this.f236b.getSystemService("power");
                j.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                PowerManager.WakeLock wakeLockNewWakeLock3 = ((PowerManager) systemService).newWakeLock(1, "ota:OpexCheckResultFeedbackRunnable");
                wakeLockNewWakeLock3.acquire(20000L);
                try {
                    try {
                        f0 f0VarN = i.n(this.f236b);
                        if (f0VarN == null) {
                            l.f("OpexCheckResultFeedbackRunnableResultFeedbackRunnable request is null");
                            if (!wakeLockNewWakeLock3.isHeld()) {
                                return;
                            }
                        } else {
                            ContentResolver contentResolver = this.f236b.getContentResolver();
                            j.f(contentResolver, "getContentResolver(...)");
                            if (Settings.Secure.getInt(contentResolver, "user_setup_complete", 0) == 1) {
                                OkHttpClient okHttpClientD2 = OTAApplication.d();
                                synchronized (OTAApplication.f7926e) {
                                    k0VarF = ((okhttp3.internal.connection.i) okHttpClientD2.newCall(f0VarN)).f();
                                }
                                k0VarF2 = k0VarF;
                            }
                            a(k0VarF2);
                            if (k0VarF2 != null) {
                                k0VarF2.close();
                            }
                            if (!wakeLockNewWakeLock3.isHeld()) {
                                return;
                            }
                        }
                    } catch (IOException e12) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(e12);
                        l.d("OpexCheckResultFeedbackRunnable", sb2.toString());
                        if (0 != 0) {
                            k0VarF2.close();
                        }
                        if (!wakeLockNewWakeLock3.isHeld()) {
                            return;
                        }
                    }
                    wakeLockNewWakeLock3.release();
                    return;
                } catch (Throwable th) {
                    if (0 != 0) {
                        k0VarF2.close();
                    }
                    if (wakeLockNewWakeLock3.isHeld()) {
                        wakeLockNewWakeLock3.release();
                    }
                    throw th;
                }
        }
    }

    public c(Context mContext) {
        this.f235a = 3;
        j.g(mContext, "mContext");
        this.f236b = mContext;
    }
}
