package ab;

import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import androidx.appcompat.app.a0;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.mcssdk.mode.CommandMessage;
import com.heytap.msp.okipc.Constants;
import com.oplus.drs.rom.sdk.comm.db.ClientDataEntity;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.drs.statistics.agent.StaticPeriodDataRecord;
import com.oplus.drs.statistics.data.PeriodDataBean;
import com.oplus.drs.statistics.data.SettingKeyDataBean;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.shelf.s;
import com.support.preference.R$dimen;
import ic.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.j;
import n8.l;
import okhttp3.OkHttpClient;
import okhttp3.f0;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f212b;
    public Object c;
    public Object d;

    public /* synthetic */ f(int i9) {
        this.f211a = i9;
    }

    public static void a(k0 k0Var) {
        if (k0Var == null) {
            l.g("OpexMountResultFeedbackRunnable", "ResultFeedbackRunnable HttpResponse responseBody is null");
            return;
        }
        int iB = k0Var.b();
        dc.a.v(iB, "ResultFeedbackRunnable response state is ", "OpexMountResultFeedbackRunnable");
        if (iB != 200) {
            l.d("OpexMountResultFeedbackRunnable", "ResultFeedbackRunnable response return error.");
        } else {
            l.g("OpexMountResultFeedbackRunnable", "upgrade result feedback success!");
            i.f9941f.m("opex_mount_result_feedback");
        }
    }

    public void b(int i9, String str) {
        com.oplus.ota.service.i iVar;
        if (!hg.c.E((Context) this.f212b) || (iVar = (com.oplus.ota.service.i) this.d) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = "[]";
        }
        try {
            jSONObject.put(CommandMessage.CODE, i9);
            jSONObject.put(Constants.BODY, str);
        } catch (JSONException e3) {
            l.c("QueryRecruitInfoRunnable", "updateRecruitInfo JSONException : " + e3.getMessage());
        }
        Message messageObtainMessage = iVar.obtainMessage(13002);
        messageObtainMessage.getData().putString("bodyString", jSONObject.toString());
        iVar.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Code duplicated, block: B:203:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:268:0x0650  */
    /* JADX WARN: Code duplicated, block: B:271:0x0659  */
    /* JADX WARN: Code duplicated, block: B:341:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        k0 k0VarF;
        PowerManager.WakeLock wakeLock;
        String str;
        int i9;
        JSONArray jSONArrayOptJSONArray;
        String strQ;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ArrayList arrayList;
        Context context;
        String str8;
        String str9;
        String str10;
        String strOptString;
        boolean z10;
        String str11;
        String str12;
        String str13;
        String strOptString2;
        Context context2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        k0 k0VarF2;
        f fVar = this;
        switch (fVar.f211a) {
            case 0:
                StaticPeriodDataRecord.updateData((Context) fVar.f212b, ((OplusTrack) fVar.c).f7757a, (PeriodDataBean) fVar.d);
                return;
            case 1:
                StaticPeriodDataRecord.updateSettingKeyList((Context) fVar.f212b, ((OplusTrack) fVar.c).f7757a, (SettingKeyDataBean) fVar.d);
                return;
            case 2:
                com.coui.appcompat.preference.d dVar = (com.coui.appcompat.preference.d) fVar.c;
                if (dVar.s()) {
                    AppBarLayout appBarLayout = (AppBarLayout) fVar.f212b;
                    int dimensionPixelSize = dVar.n().getDimensionPixelSize(R$dimen.support_preference_listview_margin_top) + appBarLayout.getMeasuredHeight();
                    View view = new View(appBarLayout.getContext());
                    view.setVisibility(4);
                    view.setLayoutParams(new AbsListView.LayoutParams(-1, dimensionPixelSize));
                    ((ListView) fVar.d).addHeaderView(view);
                    return;
                }
                return;
            case 3:
                l.c("QueryRecruitInfoRunnable", "QueryRecruitInfoRunnable start");
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) ((Context) fVar.f212b).getSystemService("power")).newWakeLock(1, "ota:QueryRecruitInfoRunnable");
                wakeLockNewWakeLock.acquire(20000L);
                try {
                    f0 f0VarB = com.oplus.ota.query.i.B((Context) fVar.f212b, (String) fVar.c);
                    if (Settings.Secure.getInt(((Context) fVar.f212b).getContentResolver(), "user_setup_complete", 0) == 1) {
                        OkHttpClient okHttpClientD = OTAApplication.d();
                        synchronized (OTAApplication.f7926e) {
                            try {
                                k0VarF = ((okhttp3.internal.connection.i) okHttpClientD.newCall(f0VarB)).f();
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    } else {
                        k0VarF = null;
                    }
                    if (k0VarF != null) {
                        m0 m0Var = k0VarF.f12211g;
                        int iB = k0VarF.b();
                        dc.a.v(iB, "QueryOTAHttpTask response state is ", "QueryRecruitInfoRunnable");
                        if (iB != 200) {
                            l.c("QueryRecruitInfoRunnable", "Httpresponse return error.");
                            fVar.b(iB, "");
                        } else {
                            Context context3 = (Context) fVar.f212b;
                            String str14 = "ResponseParser";
                            l.c("ResponseParser", "parseUpgradeRecruitInfoResponse start");
                            String str15 = "";
                            if (m0Var == null) {
                                l.d("ResponseParser", "parseUpgradeRecruitInfoResponse, HttpResponse is null.");
                                wakeLock = wakeLockNewWakeLock;
                            } else {
                                try {
                                    String strE = m0Var.e();
                                    l.c("ResponseParser", "parseUpgradeRecruitInfoResponse strResult=" + strE);
                                    JSONObject jSONObject = new JSONObject(strE);
                                    int iOptInt = jSONObject.optInt("responseCode");
                                    l.c("ResponseParser", "resultCode = " + iOptInt);
                                    ArrayList arrayList4 = new ArrayList(Arrays.asList("up_outer", "unlimited", "dev_outer", "beta", "taste_fresh"));
                                    wakeLock = wakeLockNewWakeLock;
                                    try {
                                        ArrayList arrayList5 = new ArrayList(Arrays.asList("internal_beta", "inner_log", "inner_no_log", "up_inner", "up_trial"));
                                        ArrayList arrayList6 = new ArrayList(Arrays.asList("toBeAnswered", "reviewing", "waitingSign", "signed", "waitingGoinGroup", "joinedGroup", "pass", "reject"));
                                        String str16 = "alpha_recruit_status";
                                        String str17 = "alpha_recruit_aid";
                                        try {
                                            if (iOptInt != 200) {
                                                if (iOptInt != 1001 && iOptInt != 1007) {
                                                    l.d("ResponseParser", "Other code!" + jSONObject.optInt("resultCode"));
                                                } else if (hg.c.E(context3)) {
                                                    hd.g gVarJ = hd.g.j(context3);
                                                    gVarJ.getClass();
                                                    l.c("NotificationHelper", "cancel the appointment Notification");
                                                    ((NotificationManager) gVarJ.f9669i).cancel(1987923);
                                                    n8.g.G2(context3, "");
                                                    i.f9941f.m("alpha_recruit_aid");
                                                    i.f9941f.m("alpha_recruit_status");
                                                }
                                                k0VarF = k0VarF;
                                                iB = iB;
                                            } else {
                                                if (hg.c.E(context3)) {
                                                    strQ = dd.a.q(jSONObject.optString(Constants.BODY));
                                                    try {
                                                        jSONArrayOptJSONArray = new JSONArray(strQ);
                                                    } catch (Exception unused) {
                                                        str15 = strQ;
                                                        str = "ResponseParser";
                                                        l.d(str, "error occur while parsing recruit response");
                                                        fVar = this;
                                                        i9 = iB;
                                                        fVar.b(i9, str15);
                                                        if (k0VarF != null) {
                                                            k0VarF.close();
                                                        }
                                                        if (wakeLock.isHeld()) {
                                                            wakeLock.release();
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                } else {
                                                    jSONArrayOptJSONArray = jSONObject.optJSONArray(Constants.BODY);
                                                    strQ = "";
                                                }
                                                if (jSONArrayOptJSONArray == null) {
                                                    l.d("ResponseParser", "parseUpgradeRecruitInfoResponse, jsonArray is null.");
                                                    str15 = strQ;
                                                } else {
                                                    String str18 = strQ;
                                                    String str19 = "";
                                                    String strOptString3 = str19;
                                                    String strOptString4 = strOptString3;
                                                    String strOptString5 = strOptString4;
                                                    int i10 = 0;
                                                    while (true) {
                                                        try {
                                                            str2 = str15;
                                                            String str20 = strOptString3;
                                                            str3 = "activitiesInfo";
                                                            k0VarF = k0VarF;
                                                            str4 = "appointment";
                                                            str5 = "recruitType";
                                                            iB = iB;
                                                            str6 = str16;
                                                            str7 = str17;
                                                            if (i10 < jSONArrayOptJSONArray.length()) {
                                                                try {
                                                                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                                                                    str8 = str14;
                                                                    try {
                                                                        String strOptString6 = jSONObjectOptJSONObject.optString("recruitType");
                                                                        context = context3;
                                                                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("appointment");
                                                                        arrayList = arrayList5;
                                                                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("activitiesInfo");
                                                                        if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject3 == null || !arrayList4.contains(strOptString6)) {
                                                                            strOptString3 = str20;
                                                                        } else if (arrayList6.contains(jSONObjectOptJSONObject2.optString(ClientDataEntity.COL_STATUS))) {
                                                                            String strOptString7 = jSONObjectOptJSONObject2.optString(ClientDataEntity.COL_STATUS);
                                                                            strOptString = jSONObjectOptJSONObject3.optString(Constants.ID);
                                                                            String strOptString8 = jSONObjectOptJSONObject3.optString("activityTitle");
                                                                            ed.a.G();
                                                                            str9 = strOptString8;
                                                                            str10 = strOptString7;
                                                                        } else {
                                                                            String strOptString9 = jSONObjectOptJSONObject.optString("updateTime");
                                                                            if (TextUtils.isEmpty(str19) || str19.compareTo(strOptString9) < 0) {
                                                                                strOptString5 = jSONObjectOptJSONObject2.optString(ClientDataEntity.COL_STATUS);
                                                                                strOptString3 = jSONObjectOptJSONObject3.optString(Constants.ID);
                                                                                strOptString4 = jSONObjectOptJSONObject3.optString("activityTitle");
                                                                                str19 = strOptString9;
                                                                            } else {
                                                                                strOptString3 = str20;
                                                                            }
                                                                        }
                                                                        i10++;
                                                                        str15 = str2;
                                                                        k0VarF = k0VarF;
                                                                        iB = iB;
                                                                        str16 = str6;
                                                                        str17 = str7;
                                                                        str14 = str8;
                                                                        context3 = context;
                                                                        arrayList5 = arrayList;
                                                                    } catch (Exception unused2) {
                                                                        str15 = str18;
                                                                        str = str8;
                                                                        l.d(str, "error occur while parsing recruit response");
                                                                    }
                                                                } catch (Exception unused3) {
                                                                    str = str14;
                                                                    str15 = str18;
                                                                    l.d(str, "error occur while parsing recruit response");
                                                                    fVar = this;
                                                                    i9 = iB;
                                                                    fVar.b(i9, str15);
                                                                    if (k0VarF != null) {
                                                                        k0VarF.close();
                                                                    }
                                                                    if (wakeLock.isHeld()) {
                                                                        wakeLock.release();
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                            } else {
                                                                arrayList = arrayList5;
                                                                context = context3;
                                                                str8 = str14;
                                                                str9 = strOptString4;
                                                                str10 = strOptString5;
                                                                strOptString = str20;
                                                            }
                                                        } catch (Exception unused4) {
                                                            k0VarF = k0VarF;
                                                            iB = iB;
                                                        }
                                                    }
                                                    String str21 = str2;
                                                    String strOptString10 = str21;
                                                    String strOptString11 = strOptString10;
                                                    String strOptString12 = strOptString11;
                                                    String str22 = strOptString12;
                                                    int i11 = 0;
                                                    boolean zOptBoolean = false;
                                                    while (true) {
                                                        try {
                                                            if (i11 < jSONArrayOptJSONArray.length()) {
                                                                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i11);
                                                                String str23 = strOptString10;
                                                                String strOptString13 = jSONObjectOptJSONObject4.optString(str5);
                                                                String str24 = str5;
                                                                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject(str4);
                                                                String str25 = str4;
                                                                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject(str3);
                                                                String str26 = str3;
                                                                zOptBoolean = jSONObjectOptJSONObject4.optBoolean("agreementSwitch");
                                                                if (jSONObjectOptJSONObject5 == null || jSONObjectOptJSONObject6 == null) {
                                                                    arrayList2 = arrayList;
                                                                } else {
                                                                    arrayList2 = arrayList;
                                                                    if (arrayList2.contains(strOptString13)) {
                                                                        arrayList3 = arrayList6;
                                                                        if (arrayList6.contains(jSONObjectOptJSONObject5.optString(ClientDataEntity.COL_STATUS))) {
                                                                            strOptString2 = jSONObjectOptJSONObject4.optString("aid");
                                                                            String strOptString14 = jSONObjectOptJSONObject5.optString(ClientDataEntity.COL_STATUS);
                                                                            str13 = !"reject".equals(jSONObjectOptJSONObject5.optString(ClientDataEntity.COL_STATUS)) ? strOptString2 : str2;
                                                                            strOptString10 = jSONObjectOptJSONObject6.optString(Constants.ID);
                                                                            String strOptString15 = jSONObjectOptJSONObject6.optString("activityTitle");
                                                                            ed.a.G();
                                                                            z10 = zOptBoolean;
                                                                            str11 = strOptString15;
                                                                            str12 = strOptString14;
                                                                        } else {
                                                                            String strOptString16 = jSONObjectOptJSONObject4.optString("updateTime");
                                                                            if (TextUtils.isEmpty(str21) || str21.compareTo(strOptString16) < 0) {
                                                                                String strOptString17 = jSONObjectOptJSONObject4.optString("aid");
                                                                                strOptString12 = jSONObjectOptJSONObject5.optString(ClientDataEntity.COL_STATUS);
                                                                                String strOptString18 = jSONObjectOptJSONObject6.optString(Constants.ID);
                                                                                strOptString11 = jSONObjectOptJSONObject6.optString("activityTitle");
                                                                                str22 = strOptString17;
                                                                                str21 = strOptString16;
                                                                                strOptString10 = strOptString18;
                                                                            }
                                                                            i11++;
                                                                            arrayList6 = arrayList3;
                                                                            str5 = str24;
                                                                            str4 = str25;
                                                                            arrayList = arrayList2;
                                                                            str3 = str26;
                                                                        }
                                                                    }
                                                                    strOptString10 = str23;
                                                                    i11++;
                                                                    arrayList6 = arrayList3;
                                                                    str5 = str24;
                                                                    str4 = str25;
                                                                    arrayList = arrayList2;
                                                                    str3 = str26;
                                                                }
                                                                arrayList3 = arrayList6;
                                                                strOptString10 = str23;
                                                                i11++;
                                                                arrayList6 = arrayList3;
                                                                str5 = str24;
                                                                str4 = str25;
                                                                arrayList = arrayList2;
                                                                str3 = str26;
                                                            } else {
                                                                z10 = zOptBoolean;
                                                                str11 = strOptString11;
                                                                str12 = strOptString12;
                                                                str13 = str2;
                                                                strOptString2 = str22;
                                                            }
                                                        } catch (Exception unused5) {
                                                            str = str8;
                                                        }
                                                        break;
                                                    }
                                                    if (hg.c.E(context)) {
                                                        str = str8;
                                                        try {
                                                            l.h(str, "parseUpgradeRecruitInfoResponse decryptParams: " + jSONArrayOptJSONArray, null);
                                                            String string = Settings.Global.getString(context.getContentResolver(), "recordOtaRecruitAid");
                                                            if (string == null) {
                                                                string = str2;
                                                            }
                                                            context2 = context;
                                                            v6.a.e0(context2, str12, string, TextUtils.isEmpty(str13) ? str2 : str13);
                                                            n8.g.G2(context2, str13);
                                                            hd.g.j(context2).u(context2, z10, str12, strOptString2);
                                                            i.f9941f.u(strOptString2, str7);
                                                            i.f9941f.u(str12, str6);
                                                        } catch (Exception unused6) {
                                                            str15 = str18;
                                                            l.d(str, "error occur while parsing recruit response");
                                                        }
                                                    } else {
                                                        context2 = context;
                                                    }
                                                    int iJ0 = n8.g.J0(i.f9941f.i("curVersionTypeId"));
                                                    if (iJ0 == 0) {
                                                        n8.g.J2(context2, strOptString, str9, str10, "publicBeta");
                                                        n8.g.J2(context2, strOptString10, str11, str12, "closedBeta");
                                                    } else if (iJ0 == 2) {
                                                        n8.g.J2(context2, strOptString10, str11, str12, "closedBeta");
                                                    } else if (iJ0 == 3) {
                                                        n8.g.J2(context2, strOptString, str9, str10, "publicBeta");
                                                    }
                                                    str15 = str18;
                                                }
                                            }
                                        } catch (Exception unused7) {
                                        }
                                    } catch (Exception unused8) {
                                        k0VarF = k0VarF;
                                        str = "ResponseParser";
                                        l.d(str, "error occur while parsing recruit response");
                                        fVar = this;
                                        i9 = iB;
                                        fVar.b(i9, str15);
                                        if (k0VarF != null) {
                                            k0VarF.close();
                                        }
                                        if (wakeLock.isHeld()) {
                                            wakeLock.release();
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Exception unused9) {
                                    wakeLock = wakeLockNewWakeLock;
                                }
                                fVar = this;
                                i9 = iB;
                                fVar.b(i9, str15);
                            }
                            i9 = iB;
                            fVar.b(i9, str15);
                        }
                        if (k0VarF != null) {
                            k0VarF.close();
                        }
                        if (wakeLock.isHeld()) {
                            wakeLock.release();
                            return;
                        }
                        return;
                    }
                    l.g("QueryRecruitInfoRunnable", "HttpResponse response is null");
                    wakeLock = wakeLockNewWakeLock;
                    k0VarF = k0VarF;
                    if (k0VarF != null) {
                        k0VarF.close();
                    }
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    l.d("QueryRecruitInfoRunnable", "" + e3);
                    if (wakeLockNewWakeLock.isHeld()) {
                        wakeLockNewWakeLock.release();
                        return;
                    }
                    return;
                }
            case 4:
                ((a0) fVar.c).j((Context) fVar.f212b, (ArrayList) fVar.d, true);
                return;
            case 5:
                String str27 = (String) fVar.f212b;
                fa.e eVar = (fa.e) fVar.c;
                try {
                    s sVar = eVar.f8897b;
                    Map map = (Map) fVar.d;
                    sVar.getClass();
                    if (map != null && !map.isEmpty()) {
                        s.w(new com.oplus.drs.core.db.service.e(sVar, map, str27));
                    }
                    break;
                } catch (Exception e10) {
                    v8.d.d(5, "DataReconciliationManager", "recordCachedBatch error: appId=" + str27, e10);
                }
                eVar.r();
                return;
            case 6:
                String str28 = (String) fVar.f212b;
                ga.g gVar = (ga.g) fVar.d;
                try {
                    try {
                        fa.e.d((fa.e) fVar.c, str28, gVar);
                        break;
                    } catch (Exception e11) {
                        v8.d.d(5, "DataReconciliationManager", "processEvent error: appId=" + str28 + ", " + e11.getMessage(), e11);
                        break;
                    }
                    return;
                } finally {
                    gVar.b();
                }
            case 7:
                synchronized (OTAApplication.f7926e) {
                    try {
                        PowerManager.WakeLock wakeLockNewWakeLock2 = ((PowerManager) ((Context) fVar.f212b).getSystemService("power")).newWakeLock(1, "ota:InstallResultFeedbackRunnable");
                        wakeLockNewWakeLock2.acquire(20000L);
                        k0 k0VarF3 = null;
                        try {
                            f0 f0VarM = !TextUtils.isEmpty((String) fVar.d) ? com.oplus.ota.query.i.m(new JSONObject((String) fVar.d), (Context) fVar.f212b) : com.oplus.ota.query.i.l((Context) fVar.f212b, (fd.c) fVar.c);
                            if (f0VarM == null) {
                                l.g("InstallResultFeedbackRunnable", "InstallResultFeedbackRunnableResultFeedbackRunnable request is null");
                                if (wakeLockNewWakeLock2.isHeld()) {
                                    wakeLockNewWakeLock2.release();
                                }
                                return;
                            }
                            if (Settings.Secure.getInt(((Context) fVar.f212b).getContentResolver(), "user_setup_complete", 0) == 1) {
                                k0VarF3 = ((okhttp3.internal.connection.i) OTAApplication.d().newCall(f0VarM)).f();
                            }
                            if (k0VarF3 != null) {
                                int iB2 = k0VarF3.b();
                                l.g("InstallResultFeedbackRunnable", "ResultFeedbackRunnable response state is " + iB2);
                                if (iB2 == 200) {
                                    try {
                                        l.g("InstallResultFeedbackRunnable", "upgrade result feedback success!");
                                        i.f9941f.m("install_result_feedback");
                                        v6.a.J(k0VarF3.f12211g);
                                    } catch (Exception unused10) {
                                        l.c("InstallResultFeedbackRunnable", "error occur while parsing upgrade result response");
                                    }
                                } else {
                                    l.d("InstallResultFeedbackRunnable", "ResultFeedbackRunnable response return error.");
                                }
                                break;
                            } else {
                                l.g("InstallResultFeedbackRunnable", "ResultFeedbackRunnable HttpResponse responseBody is null");
                            }
                            if (k0VarF3 != null) {
                                k0VarF3.close();
                            }
                            if (wakeLockNewWakeLock2.isHeld()) {
                                wakeLockNewWakeLock2.release();
                            }
                            return;
                        } catch (Exception e12) {
                            l.d("InstallResultFeedbackRunnable", "" + e12);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                break;
            case 8:
                String str29 = (String) fVar.c;
                cb.b bVar = (cb.b) fVar.d;
                Boolean[] boolArr = (Boolean[]) fVar.f212b;
                try {
                    boolArr[0] = bVar.f(str29);
                    if (boolArr[0] == null) {
                        boolArr[0] = bVar.g(str29);
                        return;
                    }
                    return;
                } catch (Throwable unused11) {
                    return;
                }
            case 9:
                if (TextUtils.isEmpty((String) fVar.d) && ((ArrayList) fVar.f212b).isEmpty()) {
                    l.g("OpexMountResultFeedbackRunnable", "no opex mount result to feedback");
                    return;
                }
                Object systemService = ((ContextWrapper) fVar.c).getSystemService("power");
                j.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                PowerManager.WakeLock wakeLockNewWakeLock3 = ((PowerManager) systemService).newWakeLock(1, "ota:OpexMountResultFeedbackRunnable");
                wakeLockNewWakeLock3.acquire(20000L);
                k0 k0Var = null;
                try {
                    try {
                        f0 f0VarR = TextUtils.isEmpty((String) fVar.d) ? com.oplus.ota.query.i.r((ContextWrapper) fVar.c, (ArrayList) fVar.f212b) : com.oplus.ota.query.i.q((ContextWrapper) fVar.c, (String) fVar.d);
                        if (f0VarR == null) {
                            l.f("OpexMountResultFeedbackRunnableResultFeedbackRunnable request is null");
                            if (!wakeLockNewWakeLock3.isHeld()) {
                                return;
                            }
                        } else {
                            ContentResolver contentResolver = ((ContextWrapper) fVar.c).getContentResolver();
                            j.f(contentResolver, "getContentResolver(...)");
                            if (Settings.Secure.getInt(contentResolver, "user_setup_complete", 0) == 1) {
                                OkHttpClient okHttpClientD2 = OTAApplication.d();
                                synchronized (OTAApplication.f7926e) {
                                    k0VarF2 = ((okhttp3.internal.connection.i) okHttpClientD2.newCall(f0VarR)).f();
                                }
                                k0Var = k0VarF2;
                            }
                            a(k0Var);
                            if (k0Var != null) {
                                k0Var.close();
                            }
                            if (!wakeLockNewWakeLock3.isHeld()) {
                                return;
                            }
                        }
                    } catch (IOException e13) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(e13);
                        l.d("OpexMountResultFeedbackRunnable", sb2.toString());
                        if (0 != 0) {
                            k0Var.close();
                        }
                        if (!wakeLockNewWakeLock3.isHeld()) {
                            return;
                        }
                    }
                    wakeLockNewWakeLock3.release();
                    return;
                } catch (Throwable th3) {
                    if (0 != 0) {
                        k0Var.close();
                    }
                    if (wakeLockNewWakeLock3.isHeld()) {
                        wakeLockNewWakeLock3.release();
                    }
                    throw th3;
                }
            default:
                try {
                    objCall = ((y.d) fVar.f212b).call();
                    break;
                } catch (Exception unused12) {
                    objCall = null;
                }
                ((Handler) fVar.c).post(new ta.a((y.e) fVar.d, 3, objCall, false));
                return;
        }
    }

    public /* synthetic */ f(Object obj, int i9, Object obj2, Object obj3) {
        this.f211a = i9;
        this.c = obj;
        this.f212b = obj2;
        this.d = obj3;
    }

    public f(Context context, fd.c cVar) {
        this.f211a = 7;
        this.f212b = context;
        this.c = cVar;
    }

    public f(ArrayList arrayList, String str, ContextWrapper mContext) {
        this.f211a = 9;
        j.g(mContext, "mContext");
        this.f212b = arrayList;
        this.d = str;
        this.c = mContext;
    }

    public f(Context context, String str) {
        this.f211a = 7;
        this.f212b = context;
        this.d = str;
    }

    public f(Context context, com.oplus.ota.service.i iVar) {
        this.f211a = 3;
        this.f212b = context;
        this.d = iVar;
        this.c = "manual";
    }

    public f(Boolean[] boolArr, cb.b bVar, String str) {
        this.f211a = 8;
        this.f212b = boolArr;
        this.d = bVar;
        this.c = str;
    }
}
