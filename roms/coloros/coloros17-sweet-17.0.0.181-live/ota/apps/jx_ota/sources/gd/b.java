package gd;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.OplusPackageManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.heytap.mcssdk.mode.Message;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.ota.OTAApplication;
import com.oplus.ota.OplusSystemUpdateInfo;
import com.oplus.ota.R;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.shelf.RUSShelfInfo;
import com.oplus.ota.shelf.k;
import com.oplus.ota.shelf.m;
import com.oplus.ota.shelf.r;
import com.oplus.ota.shelf.s;
import com.oplus.thirdkit.sdk.util.Constants;
import db.d;
import hd.e;
import hd.t;
import hd.u;
import hd.v;
import hg.c;
import ic.f;
import ic.h;
import ic.i;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.stream.Collectors;
import kotlin.jvm.internal.j;
import n8.g;
import n8.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static volatile b c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OTAApplication f9226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OplusSystemUpdateInfo f9227b;

    public final void a(boolean z10) {
        if (!z10) {
            ArrayList arrayList = dd.a.f8590a;
            if (!g.h1()) {
                hd.g.j(this.f9226a).z();
            }
            c(2);
            return;
        }
        String str = (String) f.f9938f.l("unKnow", "install_entry");
        l.c("UpdateResultHelper", "ota installEntry:" + str);
        if (str.equals("at_night_install_entry")) {
            Intent intent = new Intent("oplus.intent.action.DEXOPT_AFTER_OTA");
            intent.setPackage("android");
            this.f9226a.sendBroadcast(intent, "com.oplus.permission.safe.UPDATE");
        }
        g.b2(this.f9226a, 0);
        ArrayList arrayList2 = dd.a.f8590a;
        if (!g.h1()) {
            hd.g.j(this.f9226a).A();
        }
        if (c.B(this.f9226a)) {
            i.f9941f.p("is_cross_version_upgrade", true);
            String strI = f.f9938f.i("new_otaVersion");
            if (!TextUtils.isEmpty(strI)) {
                i.f9941f.u(strI, "mask_ota_version");
            }
        } else {
            i.f9941f.p("is_cross_version_upgrade", false);
            i.f9941f.m("mask_ota_version");
        }
        i.f9941f.p("is_little_os_version_cross_update", g.g1(this.f9226a));
        i.f9941f.u(f.f9938f.i("versionTypeId"), "curVersionTypeId");
        String strI2 = f.f9938f.i("old_otaVersion");
        String strI3 = f.f9938f.i("old_androidVersion");
        Settings.Global.putString(this.f9226a.getContentResolver(), "lastOtaVer", strI2);
        Settings.Global.putString(this.f9226a.getContentResolver(), "lastAndroidVer", strI3);
        c(1);
    }

    public final void b(boolean z10) {
        if (!z10) {
            ArrayList arrayList = dd.a.f8590a;
            if (!g.h1()) {
                hd.g.j(this.f9226a).z();
            }
            c(4);
            return;
        }
        ArrayList arrayList2 = dd.a.f8590a;
        if (!g.h1()) {
            hd.g.j(this.f9226a).A();
        }
        i.f9941f.u(f.f9938f.i("versionTypeId"), "curVersionTypeId");
        c(3);
    }

    public final void c(int i9) {
        boolean z10;
        String str;
        String str2;
        String str3;
        String strI = new h(this.f9226a, 1).i("ota_update_type");
        if ("".equals(strI) || "unknow".equals(strI)) {
            l.c("UpdateResultHelper", "install mode is unknow");
            z10 = true;
        } else {
            z10 = false;
        }
        String strI2 = i.f9941f.i("newTasteOtaVersion");
        String strI3 = f.f9938f.i("versionTypeId");
        String strX = n8.h.x();
        if (i9 == 1) {
            g.o2(this.f9226a);
            g.Q2(this.f9226a);
            if (z10) {
                str = "local";
            } else {
                f.f9938f.r(19, "update_state");
                i.f9941f.s("ota_update_time", System.currentTimeMillis());
                str = "ota";
            }
            g.f(4, this.f9226a);
            g.n2(this.f9226a);
            e(Boolean.TRUE, str);
            g.r();
            Settings.Global.putString(this.f9226a.getContentResolver(), "recordOtaRecruitAid", null);
            i.f9941f.m("alpha_recruit_aid");
            i.f9941f.m("alpha_recruit_status");
            new h(this.f9226a, 0).m("upgrade_testing_notify_flag");
            if (g.p1(this.f9226a)) {
                i.f9941f.r(2, "ota_update_type");
            } else {
                i.f9941f.r(0, "ota_update_type");
            }
            f(strI3, strX, strI2);
        } else if (i9 == 2) {
            if (z10) {
                str2 = "local";
            } else {
                f.f9938f.r(18, "update_state");
                str2 = "ota";
            }
            g.f(-2, this.f9226a);
            e(Boolean.FALSE, str2);
        } else if (i9 == 3) {
            g.o2(this.f9226a);
            g.Q2(this.f9226a);
            if (z10) {
                str3 = "local";
            } else {
                i.f9941f.s("ota_update_time", System.currentTimeMillis());
                str3 = "ota";
            }
            g.n2(this.f9226a);
            g.f(4, this.f9226a);
            e(Boolean.TRUE, str3);
            g.r();
            Settings.Global.putString(this.f9226a.getContentResolver(), "recordOtaRecruitAid", null);
            i.f9941f.m("alpha_recruit_aid");
            i.f9941f.m("alpha_recruit_status");
            new h(this.f9226a, 0).m("upgrade_testing_notify_flag");
            if (g.p1(this.f9226a)) {
                i.f9941f.r(2, "ota_update_type");
            } else {
                i.f9941f.r(0, "ota_update_type");
            }
            f(strI3, strX, strI2);
        } else if (i9 != 4) {
            l.c("UpdateResultHelper", "feedbackUpdateResult default value!");
        } else {
            String str4 = !z10 ? "ota" : "local";
            g.f(-2, this.f9226a);
            e(Boolean.FALSE, str4);
        }
        g.B(this.f9226a);
        OTAApplication oTAApplication = this.f9226a;
        l.g("CommonUtil", "deleteRenamedFileDelay...");
        new Handler().postDelayed(new n8.c(oTAApplication, 1), 30000L);
        dd.a.n0(this.f9226a);
        new Thread(new d(this, 11)).start();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x026c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0287 A[LOOP:4: B:99:0x0264->B:104:0x0287, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:105:0x028c A[EDGE_INSN: B:105:0x028c->B:106:0x0290 BREAK  A[LOOP:4: B:99:0x0264->B:104:0x0287], PHI: r10
      0x028c: PHI (r10v14 java.lang.String) = (r10v13 java.lang.String), (r10v21 java.lang.String) binds: [B:97:0x0261, B:290:0x028c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:108:0x0296  */
    /* JADX WARN: Code duplicated, block: B:112:0x029d  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ca A[Catch: Exception -> 0x02db, TRY_LEAVE, TryCatch #5 {Exception -> 0x02db, blocks: (B:115:0x02a2, B:117:0x02ca), top: B:267:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0321  */
    /* JADX WARN: Code duplicated, block: B:129:0x032e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0360  */
    /* JADX WARN: Code duplicated, block: B:140:0x0388  */
    /* JADX WARN: Code duplicated, block: B:141:0x038a  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:158:0x0412 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x0467  */
    /* JADX WARN: Code duplicated, block: B:167:0x0489  */
    /* JADX WARN: Code duplicated, block: B:170:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:171:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:174:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:178:0x0525  */
    /* JADX WARN: Code duplicated, block: B:180:0x0535  */
    /* JADX WARN: Code duplicated, block: B:184:0x055f A[Catch: RemoteException -> 0x0573, TryCatch #2 {RemoteException -> 0x0573, blocks: (B:182:0x0555, B:184:0x055f, B:187:0x0575), top: B:262:0x0555 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0575 A[Catch: RemoteException -> 0x0573, TRY_LEAVE, TryCatch #2 {RemoteException -> 0x0573, blocks: (B:182:0x0555, B:184:0x055f, B:187:0x0575), top: B:262:0x0555 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0597  */
    /* JADX WARN: Code duplicated, block: B:234:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:236:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:238:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:240:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:241:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:244:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:246:0x0905  */
    /* JADX WARN: Code duplicated, block: B:247:0x090a  */
    /* JADX WARN: Code duplicated, block: B:248:0x090f  */
    /* JADX WARN: Code duplicated, block: B:250:0x091a  */
    /* JADX WARN: Code duplicated, block: B:251:0x091e  */
    /* JADX WARN: Code duplicated, block: B:271:0x0391 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0344 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x028c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0230  */
    /* JADX WARN: Code duplicated, block: B:91:0x0248  */
    /* JADX WARN: Code duplicated, block: B:96:0x0257  */
    /* JADX WARN: Code duplicated, block: B:98:0x0263  */
    /* JADX WARN: Instruction removed from duplicated block: B:184:0x055f, please report this as an issue */
    public final void d() {
        OplusSystemUpdateInfo systemUpdateInfo;
        int iE;
        String strX;
        String strI;
        OTAApplication oTAApplication;
        int i9;
        String str;
        r rVar;
        s sVar;
        boolean z10;
        JSONArray jSONArray;
        ArrayList arrayListC;
        PackageListInfo packageListInfoI;
        JSONArray jSONArray2;
        String str2;
        JSONObject jSONObject;
        String strI2;
        boolean z11;
        JSONArray jSONArray3;
        int i10;
        boolean z12;
        s sVar2;
        String str3;
        String str4;
        boolean z13;
        RUSShelfInfo rUSShelfInfo;
        String str5;
        int i11;
        boolean z14;
        int i12;
        PackageListInfo packageListInfoD;
        JSONArray jSONArray4;
        String strI3;
        JSONArray jSONArray5;
        int i13;
        boolean z15;
        final s sVar3;
        String str6;
        String str7;
        int i14;
        s sVar4;
        boolean z16;
        JSONObject jSONObjectI;
        JSONArray jSONArrayT;
        long jCurrentTimeMillis;
        String strI4;
        String strI5;
        s sVar5;
        String str8;
        List list;
        boolean z17;
        PackageListInfo packageListInfo;
        l.c("UpdateResultHelper", "start deal with update result!");
        if (!hd.b.f9644v) {
            if (!f.f9938f.c("sota_update_reboot", false) && n8.h.H()) {
                n8.h.Q(false);
            }
            g.q2();
        }
        e.e(this.f9226a, ".otaPackage");
        e.e(this.f9226a, ".localUpdatePackage");
        if (OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.deal_update_result")) {
            l.i("UpdateResultHelper", "ota app already deal with update result,do nothing!");
            return;
        }
        OTAApplication oTAApplication2 = this.f9226a;
        if (s.f8188b == null) {
            synchronized (s.class) {
                try {
                    if (s.f8188b == null) {
                        s sVar6 = new s();
                        sVar6.f8189a = oTAApplication2;
                        s.f8188b = sVar6;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        s sVar7 = s.f8188b;
        sVar7.getClass();
        String str9 = "SotaUpdateResultHelper";
        l.c("SotaUpdateResultHelper", "start deal with update result!");
        if (f.f9938f.c("sota_update_reboot", false)) {
            ((PowerManager) ((OTAApplication) sVar7.f8189a).getSystemService("power")).newWakeLock(1, "ota:UpdateResultHelper").acquire(3000L);
            l.c("SotaUpdateResultHelper", "really deal with update result!");
            com.oplus.ota.shelf.g.y("none");
            String str10 = "sota_update_success_list";
            i.f9941f.m("sota_update_success_list");
            r rVarQ = s.q(true);
            PackageListInfo packageListInfoJ = ic.b.f9933g.j();
            String str11 = "moduleName";
            if (packageListInfoJ == null || packageListInfoJ.f7943a.isEmpty()) {
                str = "SotaUpdateResultHelper";
                rVar = rVarQ;
                sVar = sVar7;
                z10 = false;
                jSONArray = null;
            } else {
                jSONArray = new JSONArray();
                ArrayList arrayListI = com.oplus.ota.opex.f.i();
                ArrayList arrayList = new ArrayList();
                String strI6 = i.f9941f.i("sota_update_success_list");
                try {
                    JSONArray jSONArray6 = strI6.isEmpty() ? new JSONArray() : new JSONArray(strI6);
                    int i15 = 0;
                    while (i15 < packageListInfoJ.f7943a.size()) {
                        String str12 = (String) packageListInfoJ.f7943a.get(i15);
                        rVar = rVarQ;
                        try {
                            String str13 = (String) packageListInfoJ.f7944b.get(i15);
                            Iterator it = arrayListI.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    packageListInfo = packageListInfoJ;
                                    sVar5 = sVar7;
                                    str8 = str9;
                                    break;
                                }
                                packageListInfo = packageListInfoJ;
                                com.oplus.ota.opex.e eVar = (com.oplus.ota.opex.e) it.next();
                                sVar5 = sVar7;
                                try {
                                    l.c(str9, eVar.toString());
                                    if (eVar.f8054a.equals(str12) && eVar.f8055b.equals(str13)) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        str8 = str9;
                                        try {
                                            jSONObject2.put("sotaVersion", com.oplus.ota.shelf.g.n(str12));
                                            jSONObject2.put("moduleName", str12);
                                            jSONObject2.put("moduleVersion", str13);
                                            jSONObject2.put("moduleType", "opex");
                                            jSONObject2.put(Message.TYPE, eVar.c);
                                            jSONObject2.put("msg", eVar.f8056e);
                                            jSONArray.put(jSONObject2);
                                            arrayList.add(eVar);
                                            if (!eVar.c) {
                                                break;
                                            }
                                            jSONArray6.put(com.oplus.ota.shelf.g.a(Integer.parseInt(str13), com.oplus.ota.shelf.g.n(str12), str12));
                                            break;
                                        } catch (Exception e3) {
                                            e = e3;
                                            str = str8;
                                            l.e(str, "SotaUpdateResultHelpergetSotaOpexUpdateResult JSONException.", e);
                                            list = (List) arrayList.stream().filter(new com.oplus.account.netrequest.intercepter.g(4)).collect(Collectors.toList());
                                            if (list != null) {
                                                z17 = false;
                                            } else {
                                                z17 = false;
                                            }
                                            z10 = z17;
                                            sVar = sVar5;
                                            arrayListC = m.b((OTAApplication) sVar.f8189a).c();
                                            if (arrayListC.isEmpty()) {
                                                l.g(str, "getSotaRusUpdateResult no rus update");
                                                z11 = z10;
                                                sVar2 = sVar;
                                                str2 = "";
                                                jSONArray = jSONArray;
                                                str4 = "sota_update_success_list";
                                                z13 = false;
                                                jSONArray2 = null;
                                            } else {
                                                packageListInfoI = ic.b.f9933g.i();
                                                jSONArray2 = new JSONArray();
                                                str2 = "";
                                                jSONObject = new JSONObject();
                                                strI2 = i.f9941f.i("sota_update_success_list");
                                                JSONArray jSONArray7 = new JSONArray();
                                                if (strI2.isEmpty()) {
                                                    z11 = z10;
                                                } else {
                                                    z11 = z10;
                                                    try {
                                                        jSONArray3 = new JSONArray(strI2);
                                                        jSONArray = jSONArray;
                                                    } catch (JSONException e10) {
                                                        dc.a.t(e10, new StringBuilder("getSotaRusUpdateResult err = "), str);
                                                        jSONArray3 = jSONArray7;
                                                    }
                                                    i10 = 0;
                                                    z12 = false;
                                                    while (i10 < arrayListC.size()) {
                                                        rUSShelfInfo = (RUSShelfInfo) arrayListC.get(i10);
                                                        sVar2 = sVar;
                                                        ArrayList arrayList2 = arrayListC;
                                                        if (packageListInfoI != null) {
                                                            str3 = str10;
                                                            str5 = str2;
                                                            break;
                                                        }
                                                        i12 = 0;
                                                        while (true) {
                                                            if (i12 < packageListInfoI.f7943a.size()) {
                                                                str3 = str10;
                                                                str5 = str2;
                                                                break;
                                                            }
                                                            str3 = str10;
                                                            if (((String) packageListInfoI.f7943a.get(i12)).equals(rUSShelfInfo.f8118a)) {
                                                                str5 = (String) packageListInfoI.x.get(i10);
                                                                break;
                                                            } else {
                                                                i12++;
                                                                str10 = str3;
                                                            }
                                                        }
                                                        i11 = rUSShelfInfo.f8125j;
                                                        if (i11 != 101) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = true;
                                                        }
                                                        if (z14) {
                                                            z12 = true;
                                                        }
                                                        try {
                                                            jSONObject.put("sotaVersion", str5);
                                                            PackageListInfo packageListInfo2 = packageListInfoI;
                                                            jSONObject.put(str11, rUSShelfInfo.f8118a);
                                                            jSONObject.put("moduleVersion", rUSShelfInfo.f8120e);
                                                            jSONObject.put("moduleType", "rus");
                                                            String str14 = str11;
                                                            jSONObject.put("installType", rUSShelfInfo.f8124i);
                                                            jSONObject.put(Message.TYPE, z14);
                                                            jSONObject.put("msg", i11);
                                                            jSONArray2.put(jSONObject);
                                                            if (z14) {
                                                                jSONArray3.put(com.oplus.ota.shelf.g.a(Integer.parseInt(rUSShelfInfo.f8120e), str5, rUSShelfInfo.f8118a));
                                                            }
                                                            i10++;
                                                            arrayListC = arrayList2;
                                                            sVar = sVar2;
                                                            str10 = str3;
                                                            packageListInfoI = packageListInfo2;
                                                            str11 = str14;
                                                        } catch (Exception e11) {
                                                            dc.a.o(e11, new StringBuilder("getSotaRusUpdateResult JSONException."), str);
                                                        }
                                                    }
                                                    sVar2 = sVar;
                                                    str3 = str10;
                                                    boolean z18 = z12;
                                                    str4 = str3;
                                                    i.f9941f.u(jSONArray3.toString(), str4);
                                                    l.g(str, "getSotaRusUpdateResult rus update result = " + z18);
                                                    z13 = z18;
                                                }
                                                jSONArray3 = jSONArray7;
                                                i10 = 0;
                                                z12 = false;
                                                while (i10 < arrayListC.size()) {
                                                    rUSShelfInfo = (RUSShelfInfo) arrayListC.get(i10);
                                                    sVar2 = sVar;
                                                    ArrayList arrayList3 = arrayListC;
                                                    if (packageListInfoI != null) {
                                                        str3 = str10;
                                                        str5 = str2;
                                                        break;
                                                    }
                                                    i12 = 0;
                                                    while (true) {
                                                        if (i12 < packageListInfoI.f7943a.size()) {
                                                            str3 = str10;
                                                            str5 = str2;
                                                            break;
                                                        }
                                                        str3 = str10;
                                                        if (((String) packageListInfoI.f7943a.get(i12)).equals(rUSShelfInfo.f8118a)) {
                                                            str5 = (String) packageListInfoI.x.get(i10);
                                                            break;
                                                        } else {
                                                            i12++;
                                                            str10 = str3;
                                                        }
                                                    }
                                                    i11 = rUSShelfInfo.f8125j;
                                                    if (i11 != 101) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = true;
                                                    }
                                                    if (z14) {
                                                        z12 = true;
                                                    }
                                                    jSONObject.put("sotaVersion", str5);
                                                    PackageListInfo packageListInfo3 = packageListInfoI;
                                                    jSONObject.put(str11, rUSShelfInfo.f8118a);
                                                    jSONObject.put("moduleVersion", rUSShelfInfo.f8120e);
                                                    jSONObject.put("moduleType", "rus");
                                                    String str15 = str11;
                                                    jSONObject.put("installType", rUSShelfInfo.f8124i);
                                                    jSONObject.put(Message.TYPE, z14);
                                                    jSONObject.put("msg", i11);
                                                    jSONArray2.put(jSONObject);
                                                    if (z14) {
                                                        jSONArray3.put(com.oplus.ota.shelf.g.a(Integer.parseInt(rUSShelfInfo.f8120e), str5, rUSShelfInfo.f8118a));
                                                    }
                                                    i10++;
                                                    arrayListC = arrayList3;
                                                    sVar = sVar2;
                                                    str10 = str3;
                                                    packageListInfoI = packageListInfo3;
                                                    str11 = str15;
                                                }
                                                sVar2 = sVar;
                                                str3 = str10;
                                                boolean z19 = z12;
                                                str4 = str3;
                                                i.f9941f.u(jSONArray3.toString(), str4);
                                                l.g(str, "getSotaRusUpdateResult rus update result = " + z19);
                                                z13 = z19;
                                            }
                                            packageListInfoD = ic.b.f9933g.d();
                                            if (packageListInfoD == null) {
                                                l.g(str, "getSotaApexUpdateResult apexInfo is null return");
                                                sVar3 = sVar2;
                                                jSONArray4 = null;
                                                z15 = false;
                                            } else {
                                                jSONArray4 = new JSONArray();
                                                strI3 = i.f9941f.i(str4);
                                                jSONArray5 = new JSONArray();
                                                if (!strI3.isEmpty()) {
                                                    try {
                                                        jSONArray5 = new JSONArray(strI3);
                                                    } catch (JSONException e12) {
                                                        dc.a.t(e12, new StringBuilder("loadSotaUpdateList err = "), str);
                                                    }
                                                }
                                                i13 = 0;
                                                z15 = false;
                                                while (i13 < packageListInfoD.f7943a.size()) {
                                                    str6 = (String) packageListInfoD.f7943a.get(i13);
                                                    str7 = (String) packageListInfoD.x.get(i13);
                                                    i14 = Integer.parseInt((String) packageListInfoD.f7944b.get(i13));
                                                    sVar4 = sVar2;
                                                    if (com.oplus.ota.shelf.g.g((OTAApplication) sVar4.f8189a, str6) >= i14) {
                                                        z16 = true;
                                                    } else {
                                                        z16 = false;
                                                    }
                                                    try {
                                                        jSONObjectI = s.i(i14, str6, str7, z16);
                                                        if (z16) {
                                                            try {
                                                                jSONArray5.put(com.oplus.ota.shelf.g.a(i14, str7, str6));
                                                            } catch (Exception e13) {
                                                                e = e13;
                                                                dc.a.o(e, new StringBuilder("processApexPackage JSONException."), str);
                                                            }
                                                        }
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        jSONObjectI = null;
                                                    }
                                                    jSONArray4.put(jSONObjectI);
                                                    if (z16) {
                                                        z15 = true;
                                                    }
                                                    i13++;
                                                    sVar2 = sVar4;
                                                }
                                                sVar3 = sVar2;
                                                i.f9941f.u(jSONArray5.toString(), str4);
                                                l.g(str, "the array: " + jSONArray4 + "the sotaUpdateList: " + jSONArray5 + " and isUpdateSuccess: " + z15);
                                            }
                                            jSONArrayT = g.t(g.t(g.t((JSONArray) rVar.f8187b, jSONArray), jSONArray2), jSONArray4);
                                            jCurrentTimeMillis = (System.currentTimeMillis() - f.f9938f.g("reboot_install_start_time", -1L)) / 1000;
                                            if (rVar.f8186a) {
                                                l.c(str, "sota update success");
                                                i.f9941f.p("is_support_app_patch", true);
                                                strI4 = f.f9938f.i("new_shelf_version");
                                                com.oplus.ota.shelf.g.x(strI4);
                                                n8.h.Q(false);
                                                ArrayList arrayList4 = dd.a.f8590a;
                                                if (!g.h1()) {
                                                    final int i16 = 1;
                                                    hd.s.f9693a.execute(new Runnable() { // from class: com.oplus.ota.shelf.q
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i16) {
                                                                case 0:
                                                                    hd.g.j((OTAApplication) sVar3.f8189a).z();
                                                                    break;
                                                                default:
                                                                    hd.g.j((OTAApplication) sVar3.f8189a).A();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                }
                                                strI5 = i.f9941f.i("newTasteSotaVersion");
                                                if (strI4.equalsIgnoreCase(strI5)) {
                                                    Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", strI5);
                                                } else {
                                                    Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", str2);
                                                }
                                                dd.a.e0();
                                                OTAApplication oTAApplication3 = (OTAApplication) sVar3.f8189a;
                                                ArrayMap arrayMap = new ArrayMap();
                                                arrayMap.put("total_time", String.valueOf(jCurrentTimeMillis));
                                                arrayMap.put("upgrade_type", String.valueOf(1));
                                                ed.a.f(arrayMap, "report sota update success: ");
                                                ed.a.c(oTAApplication3, arrayMap);
                                                OplusTrack.getInstance("2002").onCommon(oTAApplication3, "ota_report", "update_success", arrayMap);
                                                sVar3.k(5, jSONArrayT);
                                                g.b2((OTAApplication) sVar3.f8189a, 1);
                                            } else {
                                                l.c(str, "sota update success");
                                                i.f9941f.p("is_support_app_patch", true);
                                                strI4 = f.f9938f.i("new_shelf_version");
                                                com.oplus.ota.shelf.g.x(strI4);
                                                n8.h.Q(false);
                                                ArrayList arrayList5 = dd.a.f8590a;
                                                if (!g.h1()) {
                                                    final int i17 = 1;
                                                    hd.s.f9693a.execute(new Runnable() { // from class: com.oplus.ota.shelf.q
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            switch (i17) {
                                                                case 0:
                                                                    hd.g.j((OTAApplication) sVar3.f8189a).z();
                                                                    break;
                                                                default:
                                                                    hd.g.j((OTAApplication) sVar3.f8189a).A();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                }
                                                strI5 = i.f9941f.i("newTasteSotaVersion");
                                                if (strI4.equalsIgnoreCase(strI5)) {
                                                    Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", strI5);
                                                } else {
                                                    Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", str2);
                                                }
                                                dd.a.e0();
                                                OTAApplication oTAApplication4 = (OTAApplication) sVar3.f8189a;
                                                ArrayMap arrayMap2 = new ArrayMap();
                                                arrayMap2.put("total_time", String.valueOf(jCurrentTimeMillis));
                                                arrayMap2.put("upgrade_type", String.valueOf(1));
                                                ed.a.f(arrayMap2, "report sota update success: ");
                                                ed.a.c(oTAApplication4, arrayMap2);
                                                OplusTrack.getInstance("2002").onCommon(oTAApplication4, "ota_report", "update_success", arrayMap2);
                                                sVar3.k(5, jSONArrayT);
                                                g.b2((OTAApplication) sVar3.f8189a, 1);
                                            }
                                            if (z13) {
                                                k kVar = m.b((OTAApplication) sVar3.f8189a).f8153a;
                                                android.os.Message messageObtainMessage = kVar.obtainMessage();
                                                messageObtainMessage.what = 12022;
                                                kVar.sendMessage(messageObtainMessage);
                                            }
                                            l.c("UpdateResultHelper", "really deal with update result!");
                                            if (c.B(this.f9226a)) {
                                                oTAApplication = this.f9226a;
                                                String str16 = g.f11863a;
                                                i9 = Settings.Global.getInt(oTAApplication.getContentResolver(), "data_type_choose_state_item", -1);
                                                if (i9 != -1) {
                                                    l.c("CommonUtil", "Cross Update Need Reset The DataType SettingProvider");
                                                    Settings.Global.putInt(oTAApplication.getContentResolver(), "auto_download_network_type", i9);
                                                    g.h2(i9, oTAApplication);
                                                    Settings.Global.putInt(oTAApplication.getContentResolver(), "data_type_choose_state_item", -1);
                                                }
                                            }
                                            systemUpdateInfo = OplusPackageManager.getOplusPackageManager(this.f9226a).getSystemUpdateInfo();
                                            if (systemUpdateInfo != null) {
                                                l.c("OsVersionDepDecoupling", "getOplusSystemUpdateInfo toString =" + systemUpdateInfo.toString());
                                            } else {
                                                l.d("OsVersionDepDecoupling", "getOplusSystemUpdateInfo fail");
                                                systemUpdateInfo = null;
                                            }
                                            this.f9227b = systemUpdateInfo;
                                            if (systemUpdateInfo == null) {
                                                l.i("UpdateResultHelper", "mOplusSystemUpdateinfo is null or not updated! ");
                                                iE = f.f9938f.e(-1, "update_state");
                                                if (iE != 17) {
                                                    strX = n8.h.x();
                                                    if (f.f9938f.c("is_local_update", false)) {
                                                        strI = f.f9938f.i("new_otaVersion");
                                                    } else {
                                                        strI = f.f9938f.i("realOtaVersion");
                                                    }
                                                    if (strX.equals(strI)) {
                                                        l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                                                        if (ec.g.m()) {
                                                            a(true);
                                                        } else {
                                                            b(true);
                                                        }
                                                    } else {
                                                        l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                                                        if (ec.g.m()) {
                                                            c(2);
                                                        } else {
                                                            c(4);
                                                        }
                                                    }
                                                } else {
                                                    strX = n8.h.x();
                                                    if (f.f9938f.c("is_local_update", false)) {
                                                        strI = f.f9938f.i("new_otaVersion");
                                                    } else {
                                                        strI = f.f9938f.i("realOtaVersion");
                                                    }
                                                    if (strX.equals(strI)) {
                                                        l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                                                        if (ec.g.m()) {
                                                            a(true);
                                                        } else {
                                                            b(true);
                                                        }
                                                    } else {
                                                        l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                                                        if (ec.g.m()) {
                                                            c(2);
                                                        } else {
                                                            c(4);
                                                        }
                                                    }
                                                }
                                            } else {
                                                l.i("UpdateResultHelper", "mOplusSystemUpdateinfo is null or not updated! ");
                                                iE = f.f9938f.e(-1, "update_state");
                                                if (iE != 17) {
                                                    strX = n8.h.x();
                                                    if (f.f9938f.c("is_local_update", false)) {
                                                        strI = f.f9938f.i("new_otaVersion");
                                                    } else {
                                                        strI = f.f9938f.i("realOtaVersion");
                                                    }
                                                    if (strX.equals(strI)) {
                                                        l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                                                        if (ec.g.m()) {
                                                            a(true);
                                                        } else {
                                                            b(true);
                                                        }
                                                    } else {
                                                        l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                                                        if (ec.g.m()) {
                                                            c(2);
                                                        } else {
                                                            c(4);
                                                        }
                                                    }
                                                } else {
                                                    strX = n8.h.x();
                                                    if (f.f9938f.c("is_local_update", false)) {
                                                        strI = f.f9938f.i("new_otaVersion");
                                                    } else {
                                                        strI = f.f9938f.i("realOtaVersion");
                                                    }
                                                    if (strX.equals(strI)) {
                                                        l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                                                        if (ec.g.m()) {
                                                            a(true);
                                                        } else {
                                                            b(true);
                                                        }
                                                    } else {
                                                        l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                                                        if (ec.g.m()) {
                                                            c(2);
                                                        } else {
                                                            c(4);
                                                        }
                                                    }
                                                }
                                            }
                                            l.c("UpdateResultHelper", "enableFeature FEATURE_OTA_UPDATE_RESULT result = " + OplusFeatureConfigManager.getInstance().enableFeature("oplus.software.deal_update_result"));
                                        }
                                    }
                                    sVar7 = sVar5;
                                    packageListInfoJ = packageListInfo;
                                    str9 = str9;
                                } catch (Exception e15) {
                                    e = e15;
                                    str8 = str9;
                                    str = str8;
                                    l.e(str, "SotaUpdateResultHelpergetSotaOpexUpdateResult JSONException.", e);
                                    list = (List) arrayList.stream().filter(new com.oplus.account.netrequest.intercepter.g(4)).collect(Collectors.toList());
                                    if (list != null) {
                                        z17 = false;
                                    } else {
                                        z17 = false;
                                    }
                                    z10 = z17;
                                    sVar = sVar5;
                                    arrayListC = m.b((OTAApplication) sVar.f8189a).c();
                                    if (arrayListC.isEmpty()) {
                                        l.g(str, "getSotaRusUpdateResult no rus update");
                                        z11 = z10;
                                        sVar2 = sVar;
                                        str2 = "";
                                        jSONArray = jSONArray;
                                        str4 = "sota_update_success_list";
                                        z13 = false;
                                        jSONArray2 = null;
                                    } else {
                                        packageListInfoI = ic.b.f9933g.i();
                                        jSONArray2 = new JSONArray();
                                        str2 = "";
                                        jSONObject = new JSONObject();
                                        strI2 = i.f9941f.i("sota_update_success_list");
                                        JSONArray jSONArray8 = new JSONArray();
                                        if (strI2.isEmpty()) {
                                            z11 = z10;
                                            jSONArray3 = new JSONArray(strI2);
                                            jSONArray = jSONArray;
                                            i10 = 0;
                                            z12 = false;
                                            while (i10 < arrayListC.size()) {
                                                rUSShelfInfo = (RUSShelfInfo) arrayListC.get(i10);
                                                sVar2 = sVar;
                                                ArrayList arrayList6 = arrayListC;
                                                if (packageListInfoI != null) {
                                                    str3 = str10;
                                                    str5 = str2;
                                                    break;
                                                }
                                                i12 = 0;
                                                while (true) {
                                                    if (i12 < packageListInfoI.f7943a.size()) {
                                                        str3 = str10;
                                                        str5 = str2;
                                                        break;
                                                    }
                                                    str3 = str10;
                                                    if (((String) packageListInfoI.f7943a.get(i12)).equals(rUSShelfInfo.f8118a)) {
                                                        str5 = (String) packageListInfoI.x.get(i10);
                                                        break;
                                                    } else {
                                                        i12++;
                                                        str10 = str3;
                                                    }
                                                }
                                                i11 = rUSShelfInfo.f8125j;
                                                if (i11 != 101) {
                                                    z14 = true;
                                                } else {
                                                    z14 = true;
                                                }
                                                if (z14) {
                                                    z12 = true;
                                                }
                                                jSONObject.put("sotaVersion", str5);
                                                PackageListInfo packageListInfo4 = packageListInfoI;
                                                jSONObject.put(str11, rUSShelfInfo.f8118a);
                                                jSONObject.put("moduleVersion", rUSShelfInfo.f8120e);
                                                jSONObject.put("moduleType", "rus");
                                                String str17 = str11;
                                                jSONObject.put("installType", rUSShelfInfo.f8124i);
                                                jSONObject.put(Message.TYPE, z14);
                                                jSONObject.put("msg", i11);
                                                jSONArray2.put(jSONObject);
                                                if (z14) {
                                                    jSONArray3.put(com.oplus.ota.shelf.g.a(Integer.parseInt(rUSShelfInfo.f8120e), str5, rUSShelfInfo.f8118a));
                                                }
                                                i10++;
                                                arrayListC = arrayList6;
                                                sVar = sVar2;
                                                str10 = str3;
                                                packageListInfoI = packageListInfo4;
                                                str11 = str17;
                                            }
                                            sVar2 = sVar;
                                            str3 = str10;
                                            boolean z110 = z12;
                                            str4 = str3;
                                            i.f9941f.u(jSONArray3.toString(), str4);
                                            l.g(str, "getSotaRusUpdateResult rus update result = " + z110);
                                            z13 = z110;
                                        } else {
                                            z11 = z10;
                                        }
                                        jSONArray3 = jSONArray8;
                                        i10 = 0;
                                        z12 = false;
                                        while (i10 < arrayListC.size()) {
                                            rUSShelfInfo = (RUSShelfInfo) arrayListC.get(i10);
                                            sVar2 = sVar;
                                            ArrayList arrayList7 = arrayListC;
                                            if (packageListInfoI != null) {
                                                str3 = str10;
                                                str5 = str2;
                                                break;
                                            }
                                            i12 = 0;
                                            while (true) {
                                                if (i12 < packageListInfoI.f7943a.size()) {
                                                    str3 = str10;
                                                    str5 = str2;
                                                    break;
                                                }
                                                str3 = str10;
                                                if (((String) packageListInfoI.f7943a.get(i12)).equals(rUSShelfInfo.f8118a)) {
                                                    str5 = (String) packageListInfoI.x.get(i10);
                                                    break;
                                                } else {
                                                    i12++;
                                                    str10 = str3;
                                                }
                                            }
                                            i11 = rUSShelfInfo.f8125j;
                                            if (i11 != 101) {
                                                z14 = true;
                                            } else {
                                                z14 = true;
                                            }
                                            if (z14) {
                                                z12 = true;
                                            }
                                            jSONObject.put("sotaVersion", str5);
                                            PackageListInfo packageListInfo5 = packageListInfoI;
                                            jSONObject.put(str11, rUSShelfInfo.f8118a);
                                            jSONObject.put("moduleVersion", rUSShelfInfo.f8120e);
                                            jSONObject.put("moduleType", "rus");
                                            String str18 = str11;
                                            jSONObject.put("installType", rUSShelfInfo.f8124i);
                                            jSONObject.put(Message.TYPE, z14);
                                            jSONObject.put("msg", i11);
                                            jSONArray2.put(jSONObject);
                                            if (z14) {
                                                jSONArray3.put(com.oplus.ota.shelf.g.a(Integer.parseInt(rUSShelfInfo.f8120e), str5, rUSShelfInfo.f8118a));
                                            }
                                            i10++;
                                            arrayListC = arrayList7;
                                            sVar = sVar2;
                                            str10 = str3;
                                            packageListInfoI = packageListInfo5;
                                            str11 = str18;
                                        }
                                        sVar2 = sVar;
                                        str3 = str10;
                                        boolean z111 = z12;
                                        str4 = str3;
                                        i.f9941f.u(jSONArray3.toString(), str4);
                                        l.g(str, "getSotaRusUpdateResult rus update result = " + z111);
                                        z13 = z111;
                                    }
                                    packageListInfoD = ic.b.f9933g.d();
                                    if (packageListInfoD == null) {
                                        l.g(str, "getSotaApexUpdateResult apexInfo is null return");
                                        sVar3 = sVar2;
                                        jSONArray4 = null;
                                        z15 = false;
                                    } else {
                                        jSONArray4 = new JSONArray();
                                        strI3 = i.f9941f.i(str4);
                                        jSONArray5 = new JSONArray();
                                        if (!strI3.isEmpty()) {
                                            jSONArray5 = new JSONArray(strI3);
                                        }
                                        i13 = 0;
                                        z15 = false;
                                        while (i13 < packageListInfoD.f7943a.size()) {
                                            str6 = (String) packageListInfoD.f7943a.get(i13);
                                            str7 = (String) packageListInfoD.x.get(i13);
                                            i14 = Integer.parseInt((String) packageListInfoD.f7944b.get(i13));
                                            sVar4 = sVar2;
                                            if (com.oplus.ota.shelf.g.g((OTAApplication) sVar4.f8189a, str6) >= i14) {
                                                z16 = true;
                                            } else {
                                                z16 = false;
                                            }
                                            jSONObjectI = s.i(i14, str6, str7, z16);
                                            if (z16) {
                                                jSONArray5.put(com.oplus.ota.shelf.g.a(i14, str7, str6));
                                            }
                                            jSONArray4.put(jSONObjectI);
                                            if (z16) {
                                                z15 = true;
                                            }
                                            i13++;
                                            sVar2 = sVar4;
                                        }
                                        sVar3 = sVar2;
                                        i.f9941f.u(jSONArray5.toString(), str4);
                                        l.g(str, "the array: " + jSONArray4 + "the sotaUpdateList: " + jSONArray5 + " and isUpdateSuccess: " + z15);
                                    }
                                    jSONArrayT = g.t(g.t(g.t((JSONArray) rVar.f8187b, jSONArray), jSONArray2), jSONArray4);
                                    jCurrentTimeMillis = (System.currentTimeMillis() - f.f9938f.g("reboot_install_start_time", -1L)) / 1000;
                                    if (rVar.f8186a) {
                                        l.c(str, "sota update success");
                                        i.f9941f.p("is_support_app_patch", true);
                                        strI4 = f.f9938f.i("new_shelf_version");
                                        com.oplus.ota.shelf.g.x(strI4);
                                        n8.h.Q(false);
                                        ArrayList arrayList8 = dd.a.f8590a;
                                        if (!g.h1()) {
                                            final int i18 = 1;
                                            hd.s.f9693a.execute(new Runnable() { // from class: com.oplus.ota.shelf.q
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i18) {
                                                        case 0:
                                                            hd.g.j((OTAApplication) sVar3.f8189a).z();
                                                            break;
                                                        default:
                                                            hd.g.j((OTAApplication) sVar3.f8189a).A();
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        strI5 = i.f9941f.i("newTasteSotaVersion");
                                        if (strI4.equalsIgnoreCase(strI5)) {
                                            Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", strI5);
                                        } else {
                                            Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", str2);
                                        }
                                        dd.a.e0();
                                        OTAApplication oTAApplication5 = (OTAApplication) sVar3.f8189a;
                                        ArrayMap arrayMap3 = new ArrayMap();
                                        arrayMap3.put("total_time", String.valueOf(jCurrentTimeMillis));
                                        arrayMap3.put("upgrade_type", String.valueOf(1));
                                        ed.a.f(arrayMap3, "report sota update success: ");
                                        ed.a.c(oTAApplication5, arrayMap3);
                                        OplusTrack.getInstance("2002").onCommon(oTAApplication5, "ota_report", "update_success", arrayMap3);
                                        sVar3.k(5, jSONArrayT);
                                        g.b2((OTAApplication) sVar3.f8189a, 1);
                                    } else {
                                        l.c(str, "sota update success");
                                        i.f9941f.p("is_support_app_patch", true);
                                        strI4 = f.f9938f.i("new_shelf_version");
                                        com.oplus.ota.shelf.g.x(strI4);
                                        n8.h.Q(false);
                                        ArrayList arrayList9 = dd.a.f8590a;
                                        if (!g.h1()) {
                                            final int i19 = 1;
                                            hd.s.f9693a.execute(new Runnable() { // from class: com.oplus.ota.shelf.q
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    switch (i19) {
                                                        case 0:
                                                            hd.g.j((OTAApplication) sVar3.f8189a).z();
                                                            break;
                                                        default:
                                                            hd.g.j((OTAApplication) sVar3.f8189a).A();
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                        strI5 = i.f9941f.i("newTasteSotaVersion");
                                        if (strI4.equalsIgnoreCase(strI5)) {
                                            Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", strI5);
                                        } else {
                                            Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", str2);
                                        }
                                        dd.a.e0();
                                        OTAApplication oTAApplication6 = (OTAApplication) sVar3.f8189a;
                                        ArrayMap arrayMap4 = new ArrayMap();
                                        arrayMap4.put("total_time", String.valueOf(jCurrentTimeMillis));
                                        arrayMap4.put("upgrade_type", String.valueOf(1));
                                        ed.a.f(arrayMap4, "report sota update success: ");
                                        ed.a.c(oTAApplication6, arrayMap4);
                                        OplusTrack.getInstance("2002").onCommon(oTAApplication6, "ota_report", "update_success", arrayMap4);
                                        sVar3.k(5, jSONArrayT);
                                        g.b2((OTAApplication) sVar3.f8189a, 1);
                                    }
                                    if (z13) {
                                        k kVar2 = m.b((OTAApplication) sVar3.f8189a).f8153a;
                                        android.os.Message messageObtainMessage2 = kVar2.obtainMessage();
                                        messageObtainMessage2.what = 12022;
                                        kVar2.sendMessage(messageObtainMessage2);
                                    }
                                    l.c("UpdateResultHelper", "really deal with update result!");
                                    if (c.B(this.f9226a)) {
                                        oTAApplication = this.f9226a;
                                        String str19 = g.f11863a;
                                        i9 = Settings.Global.getInt(oTAApplication.getContentResolver(), "data_type_choose_state_item", -1);
                                        if (i9 != -1) {
                                            l.c("CommonUtil", "Cross Update Need Reset The DataType SettingProvider");
                                            Settings.Global.putInt(oTAApplication.getContentResolver(), "auto_download_network_type", i9);
                                            g.h2(i9, oTAApplication);
                                            Settings.Global.putInt(oTAApplication.getContentResolver(), "data_type_choose_state_item", -1);
                                        }
                                    }
                                    systemUpdateInfo = OplusPackageManager.getOplusPackageManager(this.f9226a).getSystemUpdateInfo();
                                    if (systemUpdateInfo != null) {
                                        l.c("OsVersionDepDecoupling", "getOplusSystemUpdateInfo toString =" + systemUpdateInfo.toString());
                                    } else {
                                        l.d("OsVersionDepDecoupling", "getOplusSystemUpdateInfo fail");
                                        systemUpdateInfo = null;
                                    }
                                    this.f9227b = systemUpdateInfo;
                                    if (systemUpdateInfo == null) {
                                        l.i("UpdateResultHelper", "mOplusSystemUpdateinfo is null or not updated! ");
                                        iE = f.f9938f.e(-1, "update_state");
                                        if (iE != 17) {
                                            strX = n8.h.x();
                                            if (f.f9938f.c("is_local_update", false)) {
                                                strI = f.f9938f.i("new_otaVersion");
                                            } else {
                                                strI = f.f9938f.i("realOtaVersion");
                                            }
                                            if (strX.equals(strI)) {
                                                l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                                                if (ec.g.m()) {
                                                    a(true);
                                                } else {
                                                    b(true);
                                                }
                                            } else {
                                                l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                                                if (ec.g.m()) {
                                                    c(2);
                                                } else {
                                                    c(4);
                                                }
                                            }
                                        } else {
                                            strX = n8.h.x();
                                            if (f.f9938f.c("is_local_update", false)) {
                                                strI = f.f9938f.i("new_otaVersion");
                                            } else {
                                                strI = f.f9938f.i("realOtaVersion");
                                            }
                                            if (strX.equals(strI)) {
                                                l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                                                if (ec.g.m()) {
                                                    a(true);
                                                } else {
                                                    b(true);
                                                }
                                            } else {
                                                l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                                                if (ec.g.m()) {
                                                    c(2);
                                                } else {
                                                    c(4);
                                                }
                                            }
                                        }
                                    } else {
                                        l.i("UpdateResultHelper", "mOplusSystemUpdateinfo is null or not updated! ");
                                        iE = f.f9938f.e(-1, "update_state");
                                        if (iE != 17) {
                                            strX = n8.h.x();
                                            if (f.f9938f.c("is_local_update", false)) {
                                                strI = f.f9938f.i("new_otaVersion");
                                            } else {
                                                strI = f.f9938f.i("realOtaVersion");
                                            }
                                            if (strX.equals(strI)) {
                                                l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                                                if (ec.g.m()) {
                                                    a(true);
                                                } else {
                                                    b(true);
                                                }
                                            } else {
                                                l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                                                if (ec.g.m()) {
                                                    c(2);
                                                } else {
                                                    c(4);
                                                }
                                            }
                                        } else {
                                            strX = n8.h.x();
                                            if (f.f9938f.c("is_local_update", false)) {
                                                strI = f.f9938f.i("new_otaVersion");
                                            } else {
                                                strI = f.f9938f.i("realOtaVersion");
                                            }
                                            if (strX.equals(strI)) {
                                                l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                                                if (ec.g.m()) {
                                                    a(true);
                                                } else {
                                                    b(true);
                                                }
                                            } else {
                                                l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                                                if (ec.g.m()) {
                                                    c(2);
                                                } else {
                                                    c(4);
                                                }
                                            }
                                        }
                                    }
                                    l.c("UpdateResultHelper", "enableFeature FEATURE_OTA_UPDATE_RESULT result = " + OplusFeatureConfigManager.getInstance().enableFeature("oplus.software.deal_update_result"));
                                }
                            }
                            i15++;
                            rVarQ = rVar;
                            sVar7 = sVar5;
                            packageListInfoJ = packageListInfo;
                            str9 = str8;
                        } catch (Exception e16) {
                            e = e16;
                            sVar5 = sVar7;
                        }
                    }
                    sVar5 = sVar7;
                    str8 = str9;
                    rVar = rVarQ;
                    i.f9941f.u(jSONArray6.toString(), "sota_update_success_list");
                    str = str8;
                } catch (Exception e17) {
                    e = e17;
                    sVar5 = sVar7;
                    str8 = str9;
                    rVar = rVarQ;
                }
                list = (List) arrayList.stream().filter(new com.oplus.account.netrequest.intercepter.g(4)).collect(Collectors.toList());
                if (list != null || list.isEmpty()) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                z10 = z17;
                sVar = sVar5;
            }
            arrayListC = m.b((OTAApplication) sVar.f8189a).c();
            if (arrayListC.isEmpty()) {
                l.g(str, "getSotaRusUpdateResult no rus update");
                z11 = z10;
                sVar2 = sVar;
                str2 = "";
                jSONArray = jSONArray;
                str4 = "sota_update_success_list";
                z13 = false;
                jSONArray2 = null;
            } else {
                packageListInfoI = ic.b.f9933g.i();
                jSONArray2 = new JSONArray();
                str2 = "";
                jSONObject = new JSONObject();
                strI2 = i.f9941f.i("sota_update_success_list");
                JSONArray jSONArray9 = new JSONArray();
                if (strI2.isEmpty()) {
                    z11 = z10;
                    jSONArray3 = new JSONArray(strI2);
                    jSONArray = jSONArray;
                    i10 = 0;
                    z12 = false;
                    while (i10 < arrayListC.size()) {
                        rUSShelfInfo = (RUSShelfInfo) arrayListC.get(i10);
                        sVar2 = sVar;
                        ArrayList arrayList10 = arrayListC;
                        if (packageListInfoI != null) {
                            str3 = str10;
                            str5 = str2;
                            break;
                        }
                        i12 = 0;
                        while (true) {
                            if (i12 < packageListInfoI.f7943a.size()) {
                                str3 = str10;
                                str5 = str2;
                                break;
                            }
                            str3 = str10;
                            if (((String) packageListInfoI.f7943a.get(i12)).equals(rUSShelfInfo.f8118a)) {
                                str5 = (String) packageListInfoI.x.get(i10);
                                break;
                            } else {
                                i12++;
                                str10 = str3;
                            }
                        }
                        i11 = rUSShelfInfo.f8125j;
                        if (i11 != 101 || i11 == 102) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            z12 = true;
                        }
                        jSONObject.put("sotaVersion", str5);
                        PackageListInfo packageListInfo6 = packageListInfoI;
                        jSONObject.put(str11, rUSShelfInfo.f8118a);
                        jSONObject.put("moduleVersion", rUSShelfInfo.f8120e);
                        jSONObject.put("moduleType", "rus");
                        String str110 = str11;
                        jSONObject.put("installType", rUSShelfInfo.f8124i);
                        jSONObject.put(Message.TYPE, z14);
                        jSONObject.put("msg", i11);
                        jSONArray2.put(jSONObject);
                        if (z14) {
                            jSONArray3.put(com.oplus.ota.shelf.g.a(Integer.parseInt(rUSShelfInfo.f8120e), str5, rUSShelfInfo.f8118a));
                        }
                        i10++;
                        arrayListC = arrayList10;
                        sVar = sVar2;
                        str10 = str3;
                        packageListInfoI = packageListInfo6;
                        str11 = str110;
                    }
                    sVar2 = sVar;
                    str3 = str10;
                    boolean z112 = z12;
                    str4 = str3;
                    i.f9941f.u(jSONArray3.toString(), str4);
                    l.g(str, "getSotaRusUpdateResult rus update result = " + z112);
                    z13 = z112;
                } else {
                    z11 = z10;
                }
                jSONArray3 = jSONArray9;
                i10 = 0;
                z12 = false;
                while (i10 < arrayListC.size()) {
                    rUSShelfInfo = (RUSShelfInfo) arrayListC.get(i10);
                    sVar2 = sVar;
                    ArrayList arrayList11 = arrayListC;
                    if (packageListInfoI != null) {
                        str3 = str10;
                        str5 = str2;
                        break;
                    }
                    i12 = 0;
                    while (true) {
                        if (i12 < packageListInfoI.f7943a.size()) {
                            str3 = str10;
                            str5 = str2;
                            break;
                        }
                        str3 = str10;
                        if (((String) packageListInfoI.f7943a.get(i12)).equals(rUSShelfInfo.f8118a)) {
                            str5 = (String) packageListInfoI.x.get(i10);
                            break;
                        } else {
                            i12++;
                            str10 = str3;
                        }
                    }
                    i11 = rUSShelfInfo.f8125j;
                    if (i11 != 101) {
                        z14 = true;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        z12 = true;
                    }
                    jSONObject.put("sotaVersion", str5);
                    PackageListInfo packageListInfo7 = packageListInfoI;
                    jSONObject.put(str11, rUSShelfInfo.f8118a);
                    jSONObject.put("moduleVersion", rUSShelfInfo.f8120e);
                    jSONObject.put("moduleType", "rus");
                    String str111 = str11;
                    jSONObject.put("installType", rUSShelfInfo.f8124i);
                    jSONObject.put(Message.TYPE, z14);
                    jSONObject.put("msg", i11);
                    jSONArray2.put(jSONObject);
                    if (z14) {
                        jSONArray3.put(com.oplus.ota.shelf.g.a(Integer.parseInt(rUSShelfInfo.f8120e), str5, rUSShelfInfo.f8118a));
                    }
                    i10++;
                    arrayListC = arrayList11;
                    sVar = sVar2;
                    str10 = str3;
                    packageListInfoI = packageListInfo7;
                    str11 = str111;
                }
                sVar2 = sVar;
                str3 = str10;
                boolean z113 = z12;
                str4 = str3;
                i.f9941f.u(jSONArray3.toString(), str4);
                l.g(str, "getSotaRusUpdateResult rus update result = " + z113);
                z13 = z113;
            }
            packageListInfoD = ic.b.f9933g.d();
            if (packageListInfoD == null) {
                l.g(str, "getSotaApexUpdateResult apexInfo is null return");
                sVar3 = sVar2;
                jSONArray4 = null;
                z15 = false;
            } else {
                jSONArray4 = new JSONArray();
                strI3 = i.f9941f.i(str4);
                jSONArray5 = new JSONArray();
                if (!strI3.isEmpty()) {
                    jSONArray5 = new JSONArray(strI3);
                }
                i13 = 0;
                z15 = false;
                while (i13 < packageListInfoD.f7943a.size()) {
                    str6 = (String) packageListInfoD.f7943a.get(i13);
                    str7 = (String) packageListInfoD.x.get(i13);
                    i14 = Integer.parseInt((String) packageListInfoD.f7944b.get(i13));
                    sVar4 = sVar2;
                    if (com.oplus.ota.shelf.g.g((OTAApplication) sVar4.f8189a, str6) >= i14) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    jSONObjectI = s.i(i14, str6, str7, z16);
                    if (z16) {
                        jSONArray5.put(com.oplus.ota.shelf.g.a(i14, str7, str6));
                    }
                    jSONArray4.put(jSONObjectI);
                    if (z16) {
                        z15 = true;
                    }
                    i13++;
                    sVar2 = sVar4;
                }
                sVar3 = sVar2;
                i.f9941f.u(jSONArray5.toString(), str4);
                l.g(str, "the array: " + jSONArray4 + "the sotaUpdateList: " + jSONArray5 + " and isUpdateSuccess: " + z15);
            }
            jSONArrayT = g.t(g.t(g.t((JSONArray) rVar.f8187b, jSONArray), jSONArray2), jSONArray4);
            jCurrentTimeMillis = (System.currentTimeMillis() - f.f9938f.g("reboot_install_start_time", -1L)) / 1000;
            if (rVar.f8186a || z11 || z13 || z15) {
                l.c(str, "sota update success");
                i.f9941f.p("is_support_app_patch", true);
                strI4 = f.f9938f.i("new_shelf_version");
                com.oplus.ota.shelf.g.x(strI4);
                n8.h.Q(false);
                ArrayList arrayList12 = dd.a.f8590a;
                if (!g.h1()) {
                    final int i110 = 1;
                    hd.s.f9693a.execute(new Runnable() { // from class: com.oplus.ota.shelf.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i110) {
                                case 0:
                                    hd.g.j((OTAApplication) sVar3.f8189a).z();
                                    break;
                                default:
                                    hd.g.j((OTAApplication) sVar3.f8189a).A();
                                    break;
                            }
                        }
                    });
                }
                strI5 = i.f9941f.i("newTasteSotaVersion");
                if (strI4.equalsIgnoreCase(strI5)) {
                    Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", strI5);
                } else {
                    Settings.Global.putString(((OTAApplication) sVar3.f8189a).getContentResolver(), "tasteVersionName", str2);
                }
                dd.a.e0();
                OTAApplication oTAApplication7 = (OTAApplication) sVar3.f8189a;
                ArrayMap arrayMap5 = new ArrayMap();
                arrayMap5.put("total_time", String.valueOf(jCurrentTimeMillis));
                arrayMap5.put("upgrade_type", String.valueOf(1));
                ed.a.f(arrayMap5, "report sota update success: ");
                ed.a.c(oTAApplication7, arrayMap5);
                OplusTrack.getInstance("2002").onCommon(oTAApplication7, "ota_report", "update_success", arrayMap5);
                sVar3.k(5, jSONArrayT);
                g.b2((OTAApplication) sVar3.f8189a, 1);
            } else {
                l.d(str, "sota update failed!!!");
                final int i20 = 0;
                i.f9941f.p("is_support_app_patch", false);
                n8.h.Q(false);
                ArrayList arrayList13 = dd.a.f8590a;
                if (!g.h1()) {
                    hd.s.f9693a.execute(new Runnable() { // from class: com.oplus.ota.shelf.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i20) {
                                case 0:
                                    hd.g.j((OTAApplication) sVar3.f8189a).z();
                                    break;
                                default:
                                    hd.g.j((OTAApplication) sVar3.f8189a).A();
                                    break;
                            }
                        }
                    });
                }
                OTAApplication oTAApplication8 = (OTAApplication) sVar3.f8189a;
                ArrayMap arrayMap6 = new ArrayMap();
                arrayMap6.put("total_time", String.valueOf(jCurrentTimeMillis));
                arrayMap6.put("upgrade_type", String.valueOf(1));
                ed.a.f(arrayMap6, "report sota update failed: ");
                ed.a.c(oTAApplication8, arrayMap6);
                OplusTrack.getInstance("2002").onCommon(oTAApplication8, "ota_report", "update_failed", arrayMap6);
                sVar3.k(6, jSONArrayT);
            }
            if (z13) {
                k kVar3 = m.b((OTAApplication) sVar3.f8189a).f8153a;
                android.os.Message messageObtainMessage3 = kVar3.obtainMessage();
                messageObtainMessage3.what = 12022;
                kVar3.sendMessage(messageObtainMessage3);
            }
        } else {
            l.c("SotaUpdateResultHelper", "not sota update!!");
        }
        l.c("UpdateResultHelper", "really deal with update result!");
        if (c.B(this.f9226a)) {
            oTAApplication = this.f9226a;
            String str112 = g.f11863a;
            i9 = Settings.Global.getInt(oTAApplication.getContentResolver(), "data_type_choose_state_item", -1);
            if (i9 != -1) {
                l.c("CommonUtil", "Cross Update Need Reset The DataType SettingProvider");
                Settings.Global.putInt(oTAApplication.getContentResolver(), "auto_download_network_type", i9);
                g.h2(i9, oTAApplication);
                Settings.Global.putInt(oTAApplication.getContentResolver(), "data_type_choose_state_item", -1);
            }
        }
        try {
            systemUpdateInfo = OplusPackageManager.getOplusPackageManager(this.f9226a).getSystemUpdateInfo();
            if (systemUpdateInfo != null) {
                l.c("OsVersionDepDecoupling", "getOplusSystemUpdateInfo toString =" + systemUpdateInfo.toString());
            } else {
                l.d("OsVersionDepDecoupling", "getOplusSystemUpdateInfo fail");
                systemUpdateInfo = null;
            }
        } catch (RemoteException e18) {
            l.d("OsVersionDepDecoupling", "getOplusSystemUpdateInfo error =" + e18.getMessage());
        }
        this.f9227b = systemUpdateInfo;
        if (systemUpdateInfo == null && systemUpdateInfo.isUpdated()) {
            ((PowerManager) this.f9226a.getSystemService("power")).newWakeLock(1, "ota:UpdateResultHelper").acquire(3000L);
            int updateType = this.f9227b.getUpdateType();
            if (updateType != 1) {
                if (updateType != 2) {
                    if (updateType != 3) {
                        l.d("UpdateResultHelper", "Unexpected value: " + this.f9227b.getUpdateType());
                    } else {
                        b(this.f9227b.isUpdateSucc());
                    }
                } else if (this.f9227b.isUpdateSucc() && g.n()) {
                    l.c("UpdateResultHelper", "User update the system by sau, so clear the ota update data!");
                    g.f(4, this.f9226a);
                    g.D(this.f9226a);
                    g.g2(Boolean.FALSE, this.f9226a);
                    g.z(this.f9226a, false);
                    g.r();
                    Settings.Global.putString(this.f9226a.getContentResolver(), "recordOtaRecruitAid", null);
                    i.f9941f.m("alpha_recruit_aid");
                    i.f9941f.m("alpha_recruit_status");
                    i.f9941f.p("last_install_failed", false);
                    new h(this.f9226a, 0).m("upgrade_testing_notify_flag");
                    i.f9941f.m("curTasteOtaVersion");
                    Settings.Secure.putString(this.f9226a.getContentResolver(), "newVersionTaste", "");
                    Settings.Secure.putString(this.f9226a.getContentResolver(), "closedBeta", "");
                    Settings.Secure.putString(this.f9226a.getContentResolver(), "publicBeta", "");
                    Settings.Global.putString(this.f9226a.getContentResolver(), "tasteVersionName", "");
                }
            } else if (f.f9938f.c("is_enterprise_update", false)) {
                ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
                f.f9938f.p("is_enterprise_update", false);
                Intent intent = new Intent("oplus.intent.ota.enterprise.REPORT_INSTALL_RESULT");
                intent.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.enterprise.EnterpriseOTAService"));
                if (this.f9227b.isUpdateSucc()) {
                    new f(this.f9226a).u(Constants.REPAIR_RESULT_SUCCESS, "installResult");
                    intent.putExtra("RESULT", true);
                    this.f9226a.startService(intent);
                    OTAApplication oTAApplication9 = this.f9226a;
                    ArrayMap arrayMap7 = new ArrayMap();
                    a.a.d(false, arrayMap7);
                    arrayMap7.put("ro.build.custom.version.ota", ub.a.c());
                    arrayMap7.put("ro.custom.define.version", ub.a.a());
                    dc.a.d(arrayMap7, new StringBuilder("report enterprise ota status install success: "), "EnterpriseOplusUpdateUtil", "2002").onCommon(oTAApplication9, "ota_enterprise_report", "ota_status_install_success", arrayMap7);
                    String strX2 = n8.h.x();
                    String strL = androidx.view.e.l(n8.h.x(), "+Enterprise");
                    fd.c cVar = new fd.c();
                    cVar.f8923a = strX2;
                    cVar.f8924b = strL;
                    cVar.c = true;
                    cVar.d = 0;
                    cVar.f8925e = "";
                    cVar.f8936p = true;
                    executorServiceNewCachedThreadPool.execute(new ab.f(oTAApplication9, new fd.c(cVar)));
                    sc.b bVarE = sc.b.e(this.f9226a);
                    Context context = (Context) bVarE.f13062a;
                    if (t.a(context).b()) {
                        l.c("EnterpriseNotificationHelper", "we in the work profile, don`t notify!");
                    } else {
                        l.c("EnterpriseNotificationHelper", "NotificationHelper notifyInstallSuccess");
                        Intent intentK = g.K(context, new Intent("com.oplus.otaui.action.enterprise.download"));
                        if (intentK == null) {
                            l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
                        } else {
                            Intent intent2 = new Intent(intentK);
                            intent2.setPackage("com.oplus.ota");
                            intent2.setFlags(805306368);
                            Notification.Builder builderD = bVarE.d(context);
                            builderD.setContentTitle(context.getString(R.string.notify_success_congrate)).setContentText(context.getString(R.string.notify_success_pre) + oc.a.d(context)).setPriority(1).setContentIntent(PendingIntent.getActivity(context, 0, intent2, 335544320));
                            Notification notificationBuild = builderD.build();
                            notificationBuild.flags = notificationBuild.flags | 16;
                            ((NotificationManager) bVarE.f13063b).notify(56214, notificationBuild);
                        }
                    }
                    if (new f(this.f9226a).c("already_occupy_screen", false) && hd.b.f9632j) {
                        new f(this.f9226a).p("already_occupy_screen", false);
                    }
                } else {
                    new f(this.f9226a).u("FAIL", "installResult");
                    intent.putExtra("RESULT", false);
                    this.f9226a.startService(intent);
                    OTAApplication oTAApplication10 = this.f9226a;
                    a.a.K(1015, oTAApplication10);
                    String strX3 = n8.h.x();
                    String strL2 = androidx.view.e.l(n8.h.x(), "+Enterprise");
                    fd.c cVar2 = new fd.c();
                    cVar2.f8923a = strX3;
                    cVar2.f8924b = strL2;
                    cVar2.c = false;
                    cVar2.d = 1015;
                    cVar2.f8925e = "reason_install_fail_recovery";
                    cVar2.f8936p = true;
                    executorServiceNewCachedThreadPool.execute(new ab.f(oTAApplication10, new fd.c(cVar2)));
                    sc.b bVarE2 = sc.b.e(this.f9226a);
                    bVarE2.getClass();
                    Intent intent3 = new Intent("com.oplus.otaui.action.enterprise.download");
                    Context context2 = (Context) bVarE2.f13062a;
                    Intent intentK2 = g.K(context2, intent3);
                    if (intentK2 == null) {
                        l.c("EnterpriseNotificationHelper", "entry ui is not exist!!");
                    } else {
                        Intent intent4 = new Intent(intentK2);
                        intent4.setPackage("com.oplus.ota");
                        String string = context2.getString(R.string.update_package);
                        Notification.Builder builderD2 = bVarE2.d(context2);
                        builderD2.setContentIntent(PendingIntent.getActivity(context2, 0, intent4, 335544320)).setContentTitle(string).setContentText(context2.getString(R.string.update_failed)).setAutoCancel(true);
                        ((NotificationManager) bVarE2.f13063b).notify(56214, builderD2.build());
                    }
                }
                sc.a.b(this.f9226a);
                oc.a.a(this.f9226a);
            } else {
                a(this.f9227b.isUpdateSucc());
            }
            if (this.f9227b.isUpdateSucc() && this.f9226a.getPackageManager().checkSignatures("com.color.otaassistant", "android") != 0) {
                e.c(new File("/data/ota_package/otaAssistant"));
            }
            l.c("CotaPackageHelper", "remove cota persistent data.");
            i.f9941f.m("cota_failed_times");
            i.f9941f.m("cota_per_md5");
        } else {
            l.i("UpdateResultHelper", "mOplusSystemUpdateinfo is null or not updated! ");
            iE = f.f9938f.e(-1, "update_state");
            if (iE != 17 || iE == 13) {
                strX = n8.h.x();
                if (f.f9938f.c("is_local_update", false)) {
                    strI = f.f9938f.i("new_otaVersion");
                } else {
                    strI = f.f9938f.i("realOtaVersion");
                }
                if (strX.equals(strI)) {
                    l.c("UpdateResultHelper", "ota app restarted, the system is upgraded,delete the upgrade infomation!");
                    if (ec.g.m()) {
                        a(true);
                    } else {
                        b(true);
                    }
                } else {
                    l.c("UpdateResultHelper", "ota app restarted, the system is not upgraded,delete the upgrade infomation!");
                    if (ec.g.m()) {
                        c(2);
                    } else {
                        c(4);
                    }
                }
            }
        }
        try {
            l.c("UpdateResultHelper", "enableFeature FEATURE_OTA_UPDATE_RESULT result = " + OplusFeatureConfigManager.getInstance().enableFeature("oplus.software.deal_update_result"));
        } catch (RemoteException e19) {
            l.c("UpdateResultHelper", "enableOTAUpdateResultFeature error = " + e19);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0243  */
    /* JADX WARN: Code duplicated, block: B:53:0x0247  */
    /* JADX WARN: Code duplicated, block: B:54:0x0272  */
    /* JADX WARN: Code duplicated, block: B:57:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x02af  */
    /* JADX WARN: Code duplicated, block: B:60:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:64:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0300  */
    /* JADX WARN: Code duplicated, block: B:67:0x0306  */
    /* JADX WARN: Code duplicated, block: B:69:0x0310  */
    /* JADX WARN: Code duplicated, block: B:70:0x0316  */
    /* JADX WARN: Code duplicated, block: B:73:0x0324  */
    /* JADX WARN: Code duplicated, block: B:79:0x0361  */
    /* JADX WARN: Code duplicated, block: B:83:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0324, please report this as an issue */
    public final void e(Boolean bool, String str) {
        String str2;
        int i9;
        String string;
        String[] strArrSplit;
        String str3;
        int i10;
        String str4;
        String str5;
        ExecutorService executorService;
        b bVar;
        OTAApplication context;
        ArrayList arrayList;
        HashSet hashSetJ;
        int i11;
        String str6;
        String str7 = g.f11863a;
        if (bool.booleanValue() && g.g1(this.f9226a)) {
            i.f9941f.p("need_send_upgrade_card", true);
            dd.a.k0(this.f9226a, System.currentTimeMillis());
            g.w2(this.f9226a, 1, "FZTJ0005", 15);
        }
        if (bool.booleanValue()) {
            g.D2(this.f9226a, n8.h.x());
            OTAApplication oTAApplication = this.f9226a;
            l.c("CommonUtil", "setSwitchSettings for daily ota version");
            if (g.V0()) {
                g.v2(oTAApplication);
            }
            String strReplace = f.f9938f.i("realOsVersion").replace(" ", "");
            String strReplace2 = ((String) f.f9938f.l(g.k0(), "old_colorosVersion")).replace(" ", "");
            l.c("CommonUtil", "isWholeOSUpdateChange dbNewOS = " + strReplace + " localOS = " + strReplace2);
            new Thread(new n8.e(this.f9226a, 0, (TextUtils.isEmpty(strReplace) || TextUtils.isEmpty(strReplace2)) ? false : !strReplace.equalsIgnoreCase(strReplace2))).start();
            dd.a.e0();
        }
        int failedType = this.f9227b.getFailedType();
        String failedMsg = this.f9227b.getFailedMsg();
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        String string2 = Settings.Global.getString(this.f9226a.getContentResolver(), "recordOtaRecruitAid");
        String strG0 = g.G0(this.f9226a);
        OTAApplication oTAApplication2 = this.f9226a;
        boolean zBooleanValue = bool.booleanValue();
        ArrayList arrayList2 = dd.a.f8590a;
        dc.a.q("feedbackInstallResultToDCS: ", "OTAStrategy", zBooleanValue);
        long jCurrentTimeMillis = (System.currentTimeMillis() - f.f9938f.g("reboot_install_start_time", -1L)) / 1000;
        int i12 = v.c;
        float fB = u.f9696a.b();
        int iG = ic.b.f9933g.g();
        String strI = f.f9938f.i("update_record_key");
        String str8 = (String) f.f9938f.l("unKnowPkgName", "old_otaVersion");
        String str9 = (String) f.f9938f.l(n8.h.x(), "new_otaVersion");
        if (!"ota".equals(str)) {
            String[] strArrSplit2 = str8.split("_");
            if (strArrSplit2 != null) {
                i9 = failedType;
                str2 = ",1,";
                if (strArrSplit2.length >= 2) {
                    StringBuilder sb2 = new StringBuilder();
                    oTAApplication2 = oTAApplication2;
                    sb2.append(strArrSplit2[0]);
                    sb2.append("_");
                    sb2.append(strArrSplit2[1]);
                    string = sb2.toString();
                }
                strArrSplit = str9.split("_");
                if (strArrSplit != null || strArrSplit.length < 2) {
                    str3 = "";
                } else {
                    str3 = strArrSplit[0] + "_" + strArrSplit[1];
                }
                if (zBooleanValue) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(strI);
                    sb3.append("#");
                    sb3.append(string);
                    sb3.append(",");
                    sb3.append(iG);
                    f.f9938f.u(androidx.view.e.p(sb3, ",0,", str3), "update_record_key");
                    ed.a.A(oTAApplication2, jCurrentTimeMillis, fB);
                    str = str;
                    i10 = i9;
                    str4 = failedMsg;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(strI);
                    sb4.append("#");
                    sb4.append(string);
                    sb4.append(",");
                    sb4.append(iG);
                    f.f9938f.u(androidx.view.e.p(sb4, str2, str3), "update_record_key");
                    i10 = i9;
                    str4 = failedMsg;
                    ed.a.z(oTAApplication2, i10, str4);
                }
                if ("ota".equals(str)) {
                    str5 = "_";
                    bVar = this;
                    if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(bVar.f9226a)) {
                        executorService = executorServiceNewCachedThreadPool;
                        executorService.execute(new a(bool, bVar.f9226a.getApplicationContext(), str4, i10));
                    } else {
                        executorService = executorServiceNewCachedThreadPool;
                    }
                } else {
                    str5 = "_";
                    executorService = executorServiceNewCachedThreadPool;
                    bVar = this;
                }
                dd.a.w(bVar.f9226a, executorService, string2, bool.booleanValue(), i10, str4, strG0);
                if (com.oplus.ota.opex.f.l()) {
                    context = bVar.f9226a;
                    j.g(context, "context");
                    arrayList = new ArrayList();
                    if (new File("/data/oplus/os/opex/OpexResult").exists()) {
                        hashSetJ = com.oplus.ota.opex.f.j();
                        if (hashSetJ.isEmpty()) {
                            l.i("OpexPackageHelper", "ota opex mount record is empty.");
                        } else {
                            for (com.oplus.ota.opex.e eVar : com.oplus.ota.opex.f.i()) {
                                if (hashSetJ.contains(eVar.f8054a + str5 + eVar.f8055b)) {
                                    arrayList.add(eVar);
                                }
                            }
                            l.c("OpexPackageHelper", "ota opex mount result list: " + arrayList);
                        }
                    } else {
                        l.i("OpexPackageHelper", "opex result file is not exists.");
                    }
                    if (arrayList.size() > 0) {
                        ArrayMap arrayMap = new ArrayMap();
                        arrayMap.put("opex_mount_result_list", arrayList.toString());
                        ed.a.g(arrayMap);
                        dc.a.d(arrayMap, new StringBuilder("report sendOpexMountResultInfoFeedback: "), "DcsUtil", "2002").onCommon(context, "ota_report", "opex_mount_data", arrayMap);
                        executorService.execute(new ab.f(arrayList, "", context));
                    }
                    f.f9938f.m("opexOtaMountRecord");
                    l.c("OpexPackageHelper", "clear ota opex mount record set");
                }
            }
            str2 = ",1,";
            i9 = failedType;
            string = "";
            strArrSplit = str9.split("_");
            if (strArrSplit != null) {
                str3 = "";
            } else {
                str3 = "";
            }
            if (zBooleanValue) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(strI);
                sb5.append("#");
                sb5.append(string);
                sb5.append(",");
                sb5.append(iG);
                f.f9938f.u(androidx.view.e.p(sb5, ",0,", str3), "update_record_key");
                ed.a.A(oTAApplication2, jCurrentTimeMillis, fB);
                str = str;
                i10 = i9;
                str4 = failedMsg;
            } else {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strI);
                sb6.append("#");
                sb6.append(string);
                sb6.append(",");
                sb6.append(iG);
                f.f9938f.u(androidx.view.e.p(sb6, str2, str3), "update_record_key");
                i10 = i9;
                str4 = failedMsg;
                ed.a.z(oTAApplication2, i10, str4);
            }
            if ("ota".equals(str)) {
                str5 = "_";
                bVar = this;
                if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(bVar.f9226a)) {
                    executorService = executorServiceNewCachedThreadPool;
                    executorService.execute(new a(bool, bVar.f9226a.getApplicationContext(), str4, i10));
                } else {
                    executorService = executorServiceNewCachedThreadPool;
                }
            } else {
                str5 = "_";
                executorService = executorServiceNewCachedThreadPool;
                bVar = this;
            }
            dd.a.w(bVar.f9226a, executorService, string2, bool.booleanValue(), i10, str4, strG0);
            if (com.oplus.ota.opex.f.l()) {
                context = bVar.f9226a;
                j.g(context, "context");
                arrayList = new ArrayList();
                if (new File("/data/oplus/os/opex/OpexResult").exists()) {
                    l.i("OpexPackageHelper", "opex result file is not exists.");
                } else {
                    hashSetJ = com.oplus.ota.opex.f.j();
                    if (hashSetJ.isEmpty()) {
                        l.i("OpexPackageHelper", "ota opex mount record is empty.");
                    } else {
                        while (r6.hasNext()) {
                            if (hashSetJ.contains(eVar.f8054a + str5 + eVar.f8055b)) {
                                arrayList.add(eVar);
                            }
                        }
                        l.c("OpexPackageHelper", "ota opex mount result list: " + arrayList);
                    }
                }
                if (arrayList.size() > 0) {
                    ArrayMap arrayMap2 = new ArrayMap();
                    arrayMap2.put("opex_mount_result_list", arrayList.toString());
                    ed.a.g(arrayMap2);
                    dc.a.d(arrayMap2, new StringBuilder("report sendOpexMountResultInfoFeedback: "), "DcsUtil", "2002").onCommon(context, "ota_report", "opex_mount_data", arrayMap2);
                    executorService.execute(new ab.f(arrayList, "", context));
                }
                f.f9938f.m("opexOtaMountRecord");
                l.c("OpexPackageHelper", "clear ota opex mount record set");
            }
        }
        String[] strArrSplit3 = str8.split("_");
        String str10 = (strArrSplit3 == null || strArrSplit3.length < 2) ? "" : strArrSplit3[0] + "_" + strArrSplit3[1];
        String[] strArrSplit4 = str9.split("_");
        String str11 = (strArrSplit4 == null || strArrSplit4.length < 2) ? "" : strArrSplit4[0] + "_" + strArrSplit4[1];
        if (zBooleanValue) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(strI);
            sb7.append("#");
            sb7.append(str10);
            sb7.append(",");
            sb7.append(iG);
            f.f9938f.u(androidx.view.e.p(sb7, ",0,", str11), "update_record_key");
            ed.a.A(oTAApplication2, jCurrentTimeMillis, fB);
            i11 = failedType;
            str6 = failedMsg;
        } else {
            StringBuilder sb8 = new StringBuilder();
            sb8.append(strI);
            sb8.append("#");
            sb8.append(str10);
            sb8.append(",");
            sb8.append(iG);
            f.f9938f.u(androidx.view.e.p(sb8, ",1,", str11), "update_record_key");
            i11 = failedType;
            str6 = failedMsg;
            ed.a.z(oTAApplication2, i11, str6);
        }
        str4 = str6;
        i10 = i11;
        if ("ota".equals(str)) {
            str5 = "_";
            bVar = this;
            if (OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(bVar.f9226a)) {
                executorService = executorServiceNewCachedThreadPool;
                executorService.execute(new a(bool, bVar.f9226a.getApplicationContext(), str4, i10));
            } else {
                executorService = executorServiceNewCachedThreadPool;
            }
        } else {
            str5 = "_";
            executorService = executorServiceNewCachedThreadPool;
            bVar = this;
        }
        dd.a.w(bVar.f9226a, executorService, string2, bool.booleanValue(), i10, str4, strG0);
        if (com.oplus.ota.opex.f.l()) {
            context = bVar.f9226a;
            j.g(context, "context");
            arrayList = new ArrayList();
            if (new File("/data/oplus/os/opex/OpexResult").exists()) {
                l.i("OpexPackageHelper", "opex result file is not exists.");
            } else {
                hashSetJ = com.oplus.ota.opex.f.j();
                if (hashSetJ.isEmpty()) {
                    l.i("OpexPackageHelper", "ota opex mount record is empty.");
                } else {
                    while (r6.hasNext()) {
                        if (hashSetJ.contains(eVar.f8054a + str5 + eVar.f8055b)) {
                            arrayList.add(eVar);
                        }
                    }
                    l.c("OpexPackageHelper", "ota opex mount result list: " + arrayList);
                }
            }
            if (arrayList.size() > 0) {
                ArrayMap arrayMap3 = new ArrayMap();
                arrayMap3.put("opex_mount_result_list", arrayList.toString());
                ed.a.g(arrayMap3);
                dc.a.d(arrayMap3, new StringBuilder("report sendOpexMountResultInfoFeedback: "), "DcsUtil", "2002").onCommon(context, "ota_report", "opex_mount_data", arrayMap3);
                executorService.execute(new ab.f(arrayList, "", context));
            }
            f.f9938f.m("opexOtaMountRecord");
            l.c("OpexPackageHelper", "clear ota opex mount record set");
        }
    }

    public final void f(String str, String str2, String str3) {
        int iJ0 = g.J0(str);
        if (iJ0 == 2) {
            String string = g.H2(Settings.Secure.getString(this.f9226a.getContentResolver(), "publicBeta")).toString();
            Settings.Secure.putString(this.f9226a.getContentResolver(), "closedBeta", "");
            Settings.Secure.putString(this.f9226a.getContentResolver(), "publicBeta", string);
        } else if (iJ0 != 3) {
            Settings.Secure.putString(this.f9226a.getContentResolver(), "closedBeta", "");
            Settings.Secure.putString(this.f9226a.getContentResolver(), "publicBeta", "");
        } else {
            String string2 = g.H2(Settings.Secure.getString(this.f9226a.getContentResolver(), "closedBeta")).toString();
            Settings.Secure.putString(this.f9226a.getContentResolver(), "publicBeta", "");
            Settings.Secure.putString(this.f9226a.getContentResolver(), "closedBeta", string2);
        }
        if (str2.equalsIgnoreCase(str3)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            l.c("UpdateResultHelper", "taste update success, and the currentTime is: " + jCurrentTimeMillis);
            i.f9941f.s("last_taste_update_success_time", jCurrentTimeMillis);
            i.f9941f.u(str3, "curTasteOtaVersion");
            ContentResolver contentResolver = this.f9226a.getContentResolver();
            String strE = n8.h.E();
            String strGroup = null;
            if (strE != null && !strE.isEmpty()) {
                Matcher matcher = g.f11865e.matcher(strE);
                if (matcher.find()) {
                    strGroup = matcher.group();
                }
            }
            Settings.Global.putString(contentResolver, "tasteVersionName", strGroup);
        } else {
            i.f9941f.m("curTasteOtaVersion");
            Settings.Global.putString(this.f9226a.getContentResolver(), "tasteVersionName", "");
        }
        i.f9941f.m("newTasteOtaVersion");
        g.K2(this.f9226a);
    }
}
