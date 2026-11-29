package com.oplus.ota.service;

import android.app.OplusWhiteListManager;
import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.google.android.managementapi.oemsystemupdate.model.Instruction;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import com.heytap.backup.sdk.common.utils.Constants;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.oplus.app.job.OplusJobInfo;
import com.oplus.drs.statistics.DataTypeConstants;
import com.oplus.os.OplusBuild;
import com.oplus.ota.amapi.OtaAmapiOemClientHooks;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.download.AutoDownloadJobService;
import com.oplus.ota.shelf.RUSShelfInfo;
import com.oplus.ota.shelf.ShelfInfo;
import com.oplus.ota.shelf.k;
import com.oplus.ota.shelf.m;
import com.oplus.ota.shelf.n;
import com.oplus.ota.shelf.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n8.l;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OTAService extends Service {
    public static final ArrayList M;
    public static final ArrayList N;
    public hc.b A;
    public p C;
    public m D;
    public HashMap F;
    public i c;
    public j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public jc.d f8092e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PowerManager f8095h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f8096i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ExecutorService f8097j;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public dd.c f8102u;
    public ec.f x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public OplusWhiteListManager f8105y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f8090a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f8091b = new HandlerThread("OTAService", 10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8093f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8094g = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public IStatusObserver f8098p = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public IRecruitObserver f8099r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8100s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8101t = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f8103v = System.currentTimeMillis();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f8104w = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f8106z = 0;
    public boolean B = false;
    public int E = 0;
    public boolean G = false;
    public boolean H = false;
    public final e I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.oplus.ota.service.e
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            OTAService oTAService = this.f8112a;
            ArrayList arrayList = OTAService.M;
            oTAService.getClass();
            if (TextUtils.isEmpty(str) || !str.equals("update_state")) {
                return;
            }
            l.g("OTAService", "otaState Changed");
            int iN0 = n8.g.n0();
            if (iN0 == ic.g.f9939f.e(-1, "last_otacard_states") || iN0 <= 0 || iN0 >= 4) {
                return;
            }
            n8.g.f(iN0, oTAService.f8096i);
        }
    };
    public final f J = new f(this);
    public final g K = new g(this);
    public final h L = new h(this);

    static {
        ArrayList arrayList = new ArrayList();
        M = arrayList;
        arrayList.add(2);
        arrayList.add(8);
        arrayList.add(9);
        arrayList.add(34);
        arrayList.add(11);
        arrayList.add(7);
        ArrayList arrayList2 = new ArrayList();
        N = arrayList2;
        arrayList2.add(14);
        arrayList2.add(15);
        arrayList2.add(16);
        arrayList2.add(31);
        arrayList2.add(32);
        arrayList2.add(33);
        arrayList2.add(35);
    }

    public static void A(OTAService oTAService, Context context) {
        oTAService.getClass();
        n8.g.p2(context, false);
        dd.a.o();
        n8.g.g2(Boolean.TRUE, context);
        if (!n8.g.h1()) {
            if (dd.a.e(context)) {
                ic.f.f9938f.u("at_night_install_entry", "install_entry");
                dd.a.l0(context, "at_night_install_entry");
            }
            if (com.oplus.ota.shelf.g.q()) {
                hd.g.j(oTAService.f8096i).b();
                oTAService.I();
                return;
            } else if (ec.g.r()) {
                oTAService.D();
                return;
            } else {
                n8.g.M1(context);
                return;
            }
        }
        n8.g.D(oTAService.f8096i);
        if (dd.a.T(context).booleanValue() && (!dd.a.T(context).booleanValue() || !dd.a.c0())) {
            l.c("OTAService", "silence update ,can not update under pinLock!");
            return;
        }
        if (!dd.a.Y(context)) {
            l.c("OTAService", "silence update, set alarm");
            dd.a.l0(context, "silence_update");
            return;
        }
        l.c("OTAService", "silence update, we install now");
        ic.f.f9938f.u("silence_update", "install_entry");
        Intent intent = new Intent("oplus.intent.action.OTA_DELAY_AUTO_INSTALL");
        intent.setPackage("com.oplus.ota");
        oTAService.startService(intent);
    }

    public static boolean B(OTAService oTAService, Message message) {
        oTAService.getClass();
        dc.a.r(new StringBuilder("check ruslist and apklits filter is complete, type"), message.arg2, "OTAService");
        if (oTAService.F == null) {
            oTAService.F = new HashMap();
        }
        new ArrayList();
        Bundle bundle = (Bundle) message.obj;
        int i9 = message.arg2;
        if (i9 == 201) {
            oTAService.E--;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("appList");
            if (message.arg1 == 100) {
                oTAService.F.put("appList", parcelableArrayList);
            }
        } else if (i9 == 202) {
            oTAService.E--;
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("rusList");
            if (message.arg1 == 101) {
                oTAService.F.put("rusList", parcelableArrayList2);
            }
        }
        if (oTAService.E <= 0) {
            return true;
        }
        l.g("OTAService", "check sota wait filter result..., current count = " + oTAService.E);
        return false;
    }

    public static boolean E(Context context) {
        if (ic.i.f9941f.c("push_clear_data", false)) {
            l.g("OtaPushHelper", "push clear data, stop now!");
            n8.g.z(context, true);
            l.c("OTAService", "push clear happen!");
            return true;
        }
        if (!ic.f.f9938f.c("clearDown_clean_data", false)) {
            return false;
        }
        l.g("OTAService", "check down clear data, stop now!");
        n8.g.z(context, true);
        l.c("OTAService", "may be user clear the data or new version check down!");
        return true;
    }

    public static void P(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str)) {
            l.d("OTAService", "sendTasteRecordFeedback skip: invalid args");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) OTAService.class);
        intent.setAction("oplus.intent.action.OTA_TASTE_RECORD_FEEDBACK");
        intent.putExtra("taste_record_event_id", str);
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("taste_record_recruit_id", str2);
        }
        intent.setPackage("com.oplus.ota");
        intent.setComponent(new ComponentName("com.oplus.ota", "com.oplus.ota.service.OTAService"));
        context.startService(intent);
    }

    public static void Q(PackageListInfo packageListInfo, int i9) {
        String str = (String) packageListInfo.f7948h.get(i9);
        String str2 = (String) packageListInfo.f7947g.get(i9);
        if (TextUtils.isEmpty(str)) {
            str = str2;
        } else if (TextUtils.isEmpty(str2)) {
            str2 = str;
        }
        if (ic.f.f9938f.c("auto_download", false)) {
            ic.f.f9938f.u(str2, "downLoadFailureUrl");
        } else {
            ic.f.f9938f.u(str, "downLoadFailureUrl");
        }
    }

    public static void t(OTAService oTAService, boolean z10) {
        oTAService.getClass();
        l.c("OTAService", "handleMsgOtaInstallRUSAndApex");
        PackageListInfo packageListInfoI = ic.b.f9933g.i();
        boolean z11 = (packageListInfoI == null || packageListInfoI.f7943a.isEmpty()) ? false : true;
        boolean zP = com.oplus.ota.shelf.g.p();
        if (!z11 && !zP) {
            l.c("OTAService", "handleMsgOtaInstallRUSAndApex start MSG_OTA_INSTALL_SOTA");
            oTAService.O(6004, z10);
            return;
        }
        if (z11) {
            l.c("OTAService", "handleMsgOtaInstallRUSAndApex hasRusUpdate");
            m mVar = oTAService.D;
            g gVar = oTAService.K;
            mVar.f8155e = z10;
            if (mVar.c == null) {
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) mVar.f8154b.getSystemService("power")).newWakeLock(1, "ota:SotaRusUpdateManager");
                mVar.c = wakeLockNewWakeLock;
                wakeLockNewWakeLock.acquire(3600000L);
            }
            mVar.d("sotaRusInstall", gVar);
            k kVar = mVar.f8153a;
            Message messageObtainMessage = kVar.obtainMessage();
            messageObtainMessage.what = 12019;
            kVar.sendMessage(messageObtainMessage);
        }
        if (zP) {
            l.c("OTAService", "handleMsgOtaInstallRUSAndApex hasApexUpdate");
            p pVar = oTAService.C;
            h hVar = oTAService.L;
            pVar.getClass();
            l.c("SotaUpdateManager", "startApexInstall");
            ic.f.f9938f.p("is_night_install", z10);
            pVar.f("installStageApexList", hVar);
            Message messageObtainMessage2 = pVar.f8165e.obtainMessage();
            messageObtainMessage2.what = 12028;
            pVar.f8165e.sendMessage(messageObtainMessage2);
        }
    }

    public static void u(OTAService oTAService, boolean z10) {
        PackageListInfo packageListInfoJ;
        boolean z11;
        boolean z12;
        oTAService.getClass();
        l.c("OTAService", "handleMsgOtaInstallSota");
        ic.f.f9938f.p("is_night_install", z10);
        Context context = oTAService.f8096i;
        ArrayList<com.oplus.ota.shelf.c> arrayListA = com.oplus.ota.shelf.d.a();
        ArrayList<com.oplus.ota.shelf.c> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (arrayListA != null && !arrayListA.isEmpty()) {
            for (com.oplus.ota.shelf.c cVar : arrayListA) {
                String str = cVar.f8140a;
                if (cVar.d != 0) {
                    arrayList.add(cVar);
                } else {
                    if (str.contains(":")) {
                        String[] strArrSplit = str.split(":");
                        ArrayList arrayList3 = new ArrayList();
                        for (String str2 : strArrSplit) {
                            int iU = com.oplus.ota.shelf.g.u(context, cVar.d, str2);
                            arrayList3.add(Integer.valueOf(iU));
                            if (iU != cVar.d && iU != -1013) {
                                cVar.d = iU;
                                for (String str3 : strArrSplit) {
                                    arrayList2.add(str3);
                                }
                                break;
                            }
                        }
                        if (cVar.d == 0) {
                            boolean zAllMatch = arrayList3.stream().allMatch(new com.oplus.account.netrequest.intercepter.g(3));
                            dc.a.q("isAllLowVersion = ", "ShelfOtaUtils", zAllMatch);
                            if (zAllMatch) {
                                cVar.d = -1013;
                                for (String str4 : strArrSplit) {
                                    arrayList2.add(str4);
                                }
                            }
                        }
                    } else {
                        int iU2 = com.oplus.ota.shelf.g.u(context, cVar.d, str);
                        if (iU2 != cVar.d) {
                            cVar.d = iU2;
                            if ("session".equals(cVar.f8141b)) {
                                arrayList2.add(str);
                            }
                        }
                    }
                    arrayList.add(cVar);
                }
            }
            com.oplus.ota.shelf.d.b(arrayList);
            for (com.oplus.ota.shelf.c cVar2 : arrayList) {
                StringBuilder sb2 = new StringBuilder("packagename = ");
                sb2.append(cVar2.f8140a);
                sb2.append(",result = ");
                dc.a.r(sb2, cVar2.d, "ShelfOtaUtils");
            }
        }
        if (com.oplus.ota.shelf.g.s().booleanValue() && ((packageListInfoJ = ic.b.f9933g.j()) == null || packageListInfoJ.f7943a.isEmpty())) {
            ArrayList arrayListC = oTAService.D.c();
            int i9 = 0;
            while (true) {
                z11 = true;
                if (i9 >= arrayListC.size()) {
                    z12 = true;
                    break;
                }
                int i10 = ((RUSShelfInfo) arrayListC.get(i9)).f8125j;
                if (i10 == 101 || i10 == 102) {
                    z12 = false;
                    break;
                }
                i9++;
            }
            l.g("SotaRusUpdateManager", "isSotaRusUpdateAllFailed = " + z12);
            if (z12) {
                oTAService.C.getClass();
                if (com.oplus.ota.shelf.g.p()) {
                    ArrayList arrayListT = com.oplus.ota.shelf.g.t();
                    if (arrayListT == null) {
                        l.g("SotaUpdateManager", "isSotaApexInstallAllFailed apexList is null, it may no apex update or have apex but sau timeout, so do not regard it as install fail, allFailed is false");
                    } else {
                        for (int i11 = 0; i11 < arrayListT.size(); i11++) {
                            if (((ShelfInfo) arrayListT.get(i11)).f8135g != 0) {
                            }
                        }
                        l.g("SotaUpdateManager", "isSotaApexInstallAllFailed = " + z11);
                    }
                    z11 = false;
                    l.g("SotaUpdateManager", "isSotaApexInstallAllFailed = " + z11);
                } else {
                    l.g("SotaUpdateManager", "isSotaApexInstallAllFailed current no apex data, regard it as apex all failed");
                }
                if (z11) {
                    l.d("OTAService", "All app is uninstall or disabled, abandon this install!!");
                    oTAService.H = false;
                    oTAService.G = false;
                    oTAService.c.sendEmptyMessage(12017);
                    return;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            l.c("OTAService", "abandonAppList isEmpty,no need call abandon!");
            oTAService.c.sendEmptyMessage(12014);
        } else {
            oTAService.f8105y.addStageProtectInfo(oTAService.f8096i.getPackageName(), 7200000L);
            oTAService.C.d(arrayList2, -3001, oTAService.L);
            oTAService.c.sendEmptyMessageDelayed(12014, ((long) arrayList2.size()) * 1000);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009b A[LOOP:0: B:19:0x009b->B:24:0x00f9, LOOP_START, PHI: r7
      0x009b: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:18:0x0099, B:24:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x011e A[Catch: RemoteException -> 0x0124, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x0124, blocks: (B:27:0x0119, B:29:0x011e), top: B:34:0x0119 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void v(OTAService oTAService, Message message) {
        boolean z10;
        PackageListInfo packageListInfoO;
        JSONArray jSONArray;
        IStatusObserver iStatusObserver;
        oTAService.getClass();
        l.c("OTAService", "handleMsgSotaPatchResult");
        Bundle data = message.getData();
        boolean z11 = data.getBoolean("isSuccess");
        int i9 = data.getInt("failedReason");
        String strI = ic.f.f9938f.i("shelf_download_entry");
        ArrayList<String> arrayList = new ArrayList<>();
        if (z11) {
            ic.f.f9938f.r(7, "update_state");
            ArrayList arrayList2 = dd.a.f8590a;
            ic.f.f9938f.r(0, "ab_update_retry_times");
            oTAService.C(new bd.a(oTAService.f8096i, strI, "", "DOWN_SUCC", null));
        } else {
            ic.f.f9938f.r(3, "update_state");
            boolean zC = ic.f.f9938f.c("have_manually_download", false);
            ArrayList arrayList3 = dd.a.f8590a;
            if (n8.g.h1() || !zC) {
                hd.g.j(oTAService.f8096i).b();
            } else {
                if (-2007 == i9) {
                    if (hd.b.f9635m) {
                        hd.g.j(oTAService.f8096i).x();
                    }
                    z10 = true;
                } else {
                    hd.g.j(oTAService.f8096i).x();
                }
                packageListInfoO = ic.b.f9933g.o();
                jSONArray = new JSONArray();
                if (packageListInfoO != null) {
                    for (int i10 = 0; i10 < packageListInfoO.f7943a.size(); i10++) {
                        try {
                            String str = (String) packageListInfoO.f7943a.get(i10);
                            int i11 = Integer.parseInt((String) packageListInfoO.f7944b.get(i10));
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("sotaVersion", packageListInfoO.x.get(i10));
                            jSONObject.put("moduleName", str);
                            jSONObject.put("moduleVersion", i11);
                            jSONObject.put("moduleType", "apk");
                            jSONObject.put(com.heytap.mcssdk.mode.Message.TYPE, packageListInfoO.B.get(i10));
                            jSONObject.put("msg", packageListInfoO.C.get(i10));
                            jSONArray.put(jSONObject);
                        } catch (Exception unused) {
                            l.d("OTAService", "OTAServicestartFeedbackInfoToServer JSONException.");
                        }
                    }
                }
                arrayList.add(n8.g.x0(jSONArray).toString());
                oTAService.C(new bd.a(oTAService.f8096i, strI, "", "DOWN_FAIL", jSONArray));
                iStatusObserver = oTAService.f8098p;
                if (iStatusObserver != null) {
                    try {
                        iStatusObserver.downloadFailed();
                        if (z10) {
                            oTAService.f8098p.showDownloadLowMemory();
                        }
                    } catch (RemoteException unused2) {
                        l.d("OTAService", "download finish error!");
                    }
                }
            }
            z10 = false;
            packageListInfoO = ic.b.f9933g.o();
            jSONArray = new JSONArray();
            if (packageListInfoO != null) {
                while (i10 < packageListInfoO.f7943a.size()) {
                    String str2 = (String) packageListInfoO.f7943a.get(i10);
                    int i12 = Integer.parseInt((String) packageListInfoO.f7944b.get(i10));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("sotaVersion", packageListInfoO.x.get(i10));
                    jSONObject2.put("moduleName", str2);
                    jSONObject2.put("moduleVersion", i12);
                    jSONObject2.put("moduleType", "apk");
                    jSONObject2.put(com.heytap.mcssdk.mode.Message.TYPE, packageListInfoO.B.get(i10));
                    jSONObject2.put("msg", packageListInfoO.C.get(i10));
                    jSONArray.put(jSONObject2);
                }
            }
            arrayList.add(n8.g.x0(jSONArray).toString());
            oTAService.C(new bd.a(oTAService.f8096i, strI, "", "DOWN_FAIL", jSONArray));
            iStatusObserver = oTAService.f8098p;
            if (iStatusObserver != null) {
                iStatusObserver.downloadFailed();
                if (z10) {
                    oTAService.f8098p.showDownloadLowMemory();
                }
            }
        }
        Message messageObtainMessage = oTAService.c.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
        Bundle bundle = new Bundle();
        bundle.putBoolean("result", z11);
        bundle.putInt("failedReason", i9);
        bundle.putStringArrayList("failedComponentInfo", arrayList);
        messageObtainMessage.setData(bundle);
        oTAService.c.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x017e A[LOOP:2: B:57:0x0178->B:59:0x017e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cb A[Catch: JSONException -> 0x0220, TryCatch #4 {JSONException -> 0x0220, blocks: (B:63:0x01b9, B:66:0x01c5, B:68:0x01cb, B:71:0x01d2, B:74:0x0217, B:77:0x0222), top: B:100:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d2 A[Catch: JSONException -> 0x0220, TryCatch #4 {JSONException -> 0x0220, blocks: (B:63:0x01b9, B:66:0x01c5, B:68:0x01cb, B:71:0x01d2, B:74:0x0217, B:77:0x0222), top: B:100:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x0222 A[Catch: JSONException -> 0x0220, TRY_LEAVE, TryCatch #4 {JSONException -> 0x0220, blocks: (B:63:0x01b9, B:66:0x01c5, B:68:0x01cb, B:71:0x01d2, B:74:0x0217, B:77:0x0222), top: B:100:0x01b9 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x023f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0245  */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x01d2, please report this as an issue */
    public static void w(OTAService oTAService) {
        String str;
        ArrayList arrayList;
        String str2;
        JSONArray jSONArray;
        ArrayList arrayList2;
        int i9;
        int i10;
        int i11;
        Context context;
        ArrayList arrayList3;
        String str3;
        JSONArray jSONArray2;
        int i12;
        JSONObject jSONObjectOptJSONObject;
        int i13;
        int iG;
        oTAService.getClass();
        String str4 = "OTAService";
        l.c("OTAService", "start check sota ota version!");
        String str5 = (String) ic.f.f9938f.l("manual", "shelf_query_mode");
        ArrayList arrayList4 = (ArrayList) oTAService.F.get("appList");
        ArrayList arrayList5 = (ArrayList) oTAService.F.get("rusList");
        l.c("ShelfOtaUtils", "getModuleOpexList");
        ArrayList<ShelfInfo> arrayList6 = new ArrayList();
        String str6 = (String) ic.f.f9938f.l("", "new_shelf_opex_list_array");
        if (TextUtils.isEmpty(str6)) {
            str = "OTAService";
            arrayList = arrayList5;
            str2 = str5;
        } else {
            ArrayList arrayListI = com.oplus.ota.opex.f.i();
            try {
                JSONArray jSONArray3 = new JSONArray(str6);
                if (jSONArray3.length() != 0) {
                    String strI = ic.f.f9938f.i("sota_no_update_list");
                    JSONArray jSONArray4 = strI.isEmpty() ? new JSONArray() : new JSONArray(strI);
                    str2 = str5;
                    int i14 = 0;
                    while (i14 < jSONArray3.length()) {
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONArray3.optJSONObject(i14);
                            if (jSONObjectOptJSONObject2 == null) {
                                str = str4;
                                arrayList2 = arrayListI;
                                arrayList = arrayList5;
                                jSONArray = jSONArray3;
                            } else {
                                jSONArray = jSONArray3;
                                ShelfInfo shelfInfo = new ShelfInfo();
                                str = str4;
                                try {
                                    String strOptString = jSONObjectOptJSONObject2.optString("moduleName");
                                    Iterator it = arrayListI.iterator();
                                    while (true) {
                                        arrayList2 = arrayListI;
                                        if (it.hasNext()) {
                                            com.oplus.ota.opex.e eVar = (com.oplus.ota.opex.e) it.next();
                                            arrayList = arrayList5;
                                            l.c("ShelfOtaUtils", eVar.toString());
                                            if (!eVar.f8054a.equals(strOptString)) {
                                                arrayList5 = arrayList;
                                                arrayListI = arrayList2;
                                            } else if (!eVar.c) {
                                                i10 = Integer.parseInt(eVar.f8055b);
                                                i9 = -1;
                                                i11 = -1;
                                                break;
                                            } else {
                                                i9 = Integer.parseInt(eVar.f8055b);
                                                if (i9 >= jSONObjectOptJSONObject2.optInt("moduleVersion")) {
                                                    jSONArray4.put(com.oplus.ota.shelf.g.a(jSONObjectOptJSONObject2.optInt("moduleVersion"), jSONObjectOptJSONObject2.optString("sotaVersion"), strOptString));
                                                }
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i9 = -1;
                                        }
                                        i11 = -1;
                                        i10 = -1;
                                        break;
                                    }
                                    if (i9 == i11) {
                                        i9 = i10;
                                    }
                                    if (i9 == i11) {
                                        l.d("ShelfOtaUtils", strOptString + " Not installed");
                                    } else {
                                        shelfInfo.f8131a = strOptString;
                                        shelfInfo.f8132b = i9;
                                        arrayList6.add(shelfInfo);
                                    }
                                } catch (JSONException e3) {
                                    e = e3;
                                    arrayList = arrayList5;
                                    l.c("ShelfOtaUtils", "opexArray parser error" + e.toString());
                                    for (ShelfInfo shelfInfo2 : arrayList6) {
                                        StringBuilder sb2 = new StringBuilder("opexList: ");
                                        sb2.append(shelfInfo2.f8131a);
                                        sb2.append(",");
                                        dc.a.r(sb2, shelfInfo2.f8132b, "ShelfOtaUtils");
                                    }
                                    context = oTAService.f8096i;
                                    l.c("ShelfOtaUtils", "getAvailableUpdateApexList");
                                    arrayList3 = new ArrayList();
                                    str3 = (String) ic.f.f9938f.l("", "new_shelf_apex_list_array");
                                    if (!TextUtils.isEmpty(str3)) {
                                        try {
                                            jSONArray2 = new JSONArray(str3);
                                            if (jSONArray2.length() != 0) {
                                                for (i12 = 0; i12 < jSONArray2.length(); i12++) {
                                                    jSONObjectOptJSONObject = jSONArray2.optJSONObject(i12);
                                                    if (jSONObjectOptJSONObject != null) {
                                                        ShelfInfo shelfInfo3 = new ShelfInfo();
                                                        String strOptString2 = jSONObjectOptJSONObject.optString("moduleName");
                                                        i13 = Integer.parseInt(jSONObjectOptJSONObject.optString("moduleVersion"));
                                                        iG = com.oplus.ota.shelf.g.g(context, strOptString2);
                                                        shelfInfo3.f8131a = strOptString2;
                                                        shelfInfo3.f8132b = iG;
                                                        l.c("ShelfOtaUtils", "getAvailableUpdateApexList packageName: " + shelfInfo3.f8131a + "localVersionCode: " + shelfInfo3.f8132b + "serverVersionCode: " + i13);
                                                        if (i13 > iG) {
                                                            l.c("ShelfOtaUtils", "server versioncode equal or smaller than local versioncode, do not add list");
                                                        } else {
                                                            l.c("ShelfOtaUtils", "server versioncode equal or smaller than local versioncode, do not add list");
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (JSONException e10) {
                                            l.c("ShelfOtaUtils", "opexArray parser error" + e10.toString());
                                        }
                                    }
                                    if (arrayList4 != null) {
                                        l.c(str, "appList & opexList & rusList & apexList both empty, so return");
                                        oTAService.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP).sendToTarget();
                                    } else {
                                        l.c(str, "appList & opexList & rusList & apexList both empty, so return");
                                        oTAService.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP).sendToTarget();
                                    }
                                    oTAService.F.clear();
                                    oTAService.C(new com.oplus.ota.shelf.query.a(oTAService.f8096i, oTAService.c, arrayList4, arrayList6, arrayList, arrayList3, str2));
                                }
                            }
                            try {
                                i14++;
                                jSONArray3 = jSONArray;
                                str4 = str;
                                arrayList5 = arrayList;
                                arrayListI = arrayList2;
                            } catch (JSONException e11) {
                                e = e11;
                                l.c("ShelfOtaUtils", "opexArray parser error" + e.toString());
                                while (r0.hasNext()) {
                                    StringBuilder sb3 = new StringBuilder("opexList: ");
                                    sb3.append(shelfInfo2.f8131a);
                                    sb3.append(",");
                                    dc.a.r(sb3, shelfInfo2.f8132b, "ShelfOtaUtils");
                                }
                                context = oTAService.f8096i;
                                l.c("ShelfOtaUtils", "getAvailableUpdateApexList");
                                arrayList3 = new ArrayList();
                                str3 = (String) ic.f.f9938f.l("", "new_shelf_apex_list_array");
                                if (!TextUtils.isEmpty(str3)) {
                                    jSONArray2 = new JSONArray(str3);
                                    if (jSONArray2.length() != 0) {
                                        while (i12 < jSONArray2.length()) {
                                            jSONObjectOptJSONObject = jSONArray2.optJSONObject(i12);
                                            if (jSONObjectOptJSONObject != null) {
                                                ShelfInfo shelfInfo4 = new ShelfInfo();
                                                String strOptString3 = jSONObjectOptJSONObject.optString("moduleName");
                                                i13 = Integer.parseInt(jSONObjectOptJSONObject.optString("moduleVersion"));
                                                iG = com.oplus.ota.shelf.g.g(context, strOptString3);
                                                shelfInfo4.f8131a = strOptString3;
                                                shelfInfo4.f8132b = iG;
                                                l.c("ShelfOtaUtils", "getAvailableUpdateApexList packageName: " + shelfInfo4.f8131a + "localVersionCode: " + shelfInfo4.f8132b + "serverVersionCode: " + i13);
                                                if (i13 > iG) {
                                                    l.c("ShelfOtaUtils", "server versioncode equal or smaller than local versioncode, do not add list");
                                                } else {
                                                    l.c("ShelfOtaUtils", "server versioncode equal or smaller than local versioncode, do not add list");
                                                }
                                            }
                                        }
                                    }
                                }
                                if (arrayList4 != null) {
                                    l.c(str, "appList & opexList & rusList & apexList both empty, so return");
                                    oTAService.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP).sendToTarget();
                                } else {
                                    l.c(str, "appList & opexList & rusList & apexList both empty, so return");
                                    oTAService.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP).sendToTarget();
                                }
                                oTAService.F.clear();
                                oTAService.C(new com.oplus.ota.shelf.query.a(oTAService.f8096i, oTAService.c, arrayList4, arrayList6, arrayList, arrayList3, str2));
                            }
                        } catch (JSONException e12) {
                            e = e12;
                            str = str4;
                        }
                    }
                    str = str4;
                    arrayList = arrayList5;
                    ic.f.f9938f.u(jSONArray4.toString(), "sota_no_update_list");
                } else {
                    str = "OTAService";
                    arrayList = arrayList5;
                    str2 = str5;
                }
            } catch (JSONException e13) {
                e = e13;
                str = "OTAService";
                arrayList = arrayList5;
                str2 = str5;
            }
            while (r0.hasNext()) {
                StringBuilder sb4 = new StringBuilder("opexList: ");
                sb4.append(shelfInfo2.f8131a);
                sb4.append(",");
                dc.a.r(sb4, shelfInfo2.f8132b, "ShelfOtaUtils");
            }
        }
        context = oTAService.f8096i;
        l.c("ShelfOtaUtils", "getAvailableUpdateApexList");
        arrayList3 = new ArrayList();
        str3 = (String) ic.f.f9938f.l("", "new_shelf_apex_list_array");
        if (!TextUtils.isEmpty(str3)) {
            jSONArray2 = new JSONArray(str3);
            if (jSONArray2.length() != 0) {
                while (i12 < jSONArray2.length()) {
                    jSONObjectOptJSONObject = jSONArray2.optJSONObject(i12);
                    if (jSONObjectOptJSONObject != null) {
                        ShelfInfo shelfInfo5 = new ShelfInfo();
                        String strOptString4 = jSONObjectOptJSONObject.optString("moduleName");
                        i13 = Integer.parseInt(jSONObjectOptJSONObject.optString("moduleVersion"));
                        iG = com.oplus.ota.shelf.g.g(context, strOptString4);
                        shelfInfo5.f8131a = strOptString4;
                        shelfInfo5.f8132b = iG;
                        l.c("ShelfOtaUtils", "getAvailableUpdateApexList packageName: " + shelfInfo5.f8131a + "localVersionCode: " + shelfInfo5.f8132b + "serverVersionCode: " + i13);
                        if (i13 > iG || iG <= 0) {
                            l.c("ShelfOtaUtils", "server versioncode equal or smaller than local versioncode, do not add list");
                        } else {
                            l.c("ShelfOtaUtils", "server versioncode larger than local versioncode, add to list");
                            arrayList3.add(shelfInfo5);
                        }
                    }
                }
            }
        }
        if ((arrayList4 != null || arrayList4.isEmpty()) && arrayList6.isEmpty() && ((arrayList == null || arrayList.isEmpty()) && arrayList3.isEmpty())) {
            l.c(str, "appList & opexList & rusList & apexList both empty, so return");
            oTAService.c.obtainMessage(MspSdkCode.EXCEPTION_CODE_2001_DOWN_APP).sendToTarget();
        } else {
            oTAService.F.clear();
            oTAService.C(new com.oplus.ota.shelf.query.a(oTAService.f8096i, oTAService.c, arrayList4, arrayList6, arrayList, arrayList3, str2));
        }
    }

    public static void x(OTAService oTAService, boolean z10, boolean z11) {
        oTAService.getClass();
        if (!ec.g.q()) {
            l.d("OTAService", "device not support AB update");
            ic.f.f9938f.r(10, "update_state");
            dd.a.m0();
            IStatusObserver iStatusObserver = oTAService.f8098p;
            if (iStatusObserver != null) {
                try {
                    iStatusObserver.abUpdateError(-1003);
                } catch (RemoteException unused) {
                    l.d("OTAService", "RemoteException error");
                }
            }
            n8.g.p2(oTAService.f8096i, false);
            hd.g.j(oTAService.f8096i).n();
            return;
        }
        ic.f.f9938f.r(8, "update_state");
        PackageListInfo packageListInfoO = ic.b.f9933g.o();
        if (packageListInfoO == null || packageListInfoO.f7943a.size() == 0) {
            l.d("OTAService", "prepareABUpdate installInfo is null");
            ic.f.f9938f.r(10, "update_state");
            dd.a.m0();
            IStatusObserver iStatusObserver2 = oTAService.f8098p;
            if (iStatusObserver2 != null) {
                try {
                    iStatusObserver2.abUpdateError(-1001);
                } catch (RemoteException unused2) {
                    l.d("OTAService", "RemoteException error");
                }
            }
            n8.g.p2(oTAService.f8096i, false);
            hd.g.j(oTAService.f8096i).n();
            return;
        }
        String str = (String) packageListInfoO.f7951p.get(0);
        l.d("OTAService", "prepareABUpdate file = " + str);
        ArrayList arrayList = dd.a.f8590a;
        int i9 = n8.g.h1() ? 60 : 140;
        int i10 = ec.g.i(i9, oTAService.f8096i);
        if (i10 == -1) {
            l.d("OTAService", "prepareABUpdate interruptUpdateEngineUserState = " + i10);
            if (z10) {
                ic.f.f9938f.r(ic.f.f9938f.e(-1, "ab_update_retry_times") - 1, "ab_update_retry_times");
                return;
            }
            return;
        }
        ec.g.z(i9, oTAService.f8096i);
        ic.f.f9938f.n("ab_update_progress_float", 0.0f);
        if (ic.f.f9938f.c("have_manually_download", false) && !n8.g.h1()) {
            hd.g.j(oTAService.f8096i).p();
        }
        IStatusObserver iStatusObserver3 = oTAService.f8098p;
        if (iStatusObserver3 != null) {
            try {
                iStatusObserver3.updateLoading();
            } catch (RemoteException unused3) {
                l.d("OTAService", "RemoteException error");
            }
        }
        if (z11) {
            oTAService.x.h();
        }
        oTAService.f8105y.addStageProtectInfo(oTAService.f8096i.getPackageName(), 7200000L);
        new Thread(new a5.e(12, oTAService, str)).start();
    }

    public static void y(OTAService oTAService, int i9) {
        int i10 = ec.g.i(160, oTAService.f8096i);
        if (i10 == -1) {
            l.d("OTAService", "shouldn't happen!!! prepareABUpdate interruptUpdateEngineUserState = " + i10);
            return;
        }
        ec.g.z(160, oTAService.f8096i);
        ic.f.f9938f.r(8, "update_state");
        String strI = ic.f.f9938f.i("local_pkg_path");
        l.d("OTAService", "prepareLocalABUpdate file = " + strI);
        oTAService.f8105y.addStageProtectInfo(oTAService.f8096i.getPackageName(), 7200000L);
        ic.f.f9938f.n("ab_update_progress_float", 0.0f);
        new Thread(new androidx.view.f(oTAService, i9, strI, 4)).start();
    }

    public static void z(OTAService oTAService) {
        oTAService.getClass();
        ic.f.f9938f.r(8, "update_state");
        PackageListInfo packageListInfoO = ic.b.f9933g.o();
        if (packageListInfoO == null || packageListInfoO.f7943a.isEmpty()) {
            l.d("OTAService", "prepareSotaUpdate installInfo is null");
            ic.f.f9938f.r(10, "update_state");
            dd.a.m0();
            IStatusObserver iStatusObserver = oTAService.f8098p;
            if (iStatusObserver != null) {
                try {
                    iStatusObserver.abUpdateError(-1001);
                } catch (RemoteException unused) {
                    l.d("OTAService", "prepareSotaUpdate RemoteException error");
                }
            }
            n8.g.p2(oTAService.f8096i, false);
            hd.g.j(oTAService.f8096i).n();
            return;
        }
        String strI = ic.f.f9938f.i("shelf_multi_install_list");
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        long j2 = 0;
        for (int i9 = 0; i9 < packageListInfoO.f7943a.size(); i9++) {
            String str = (String) packageListInfoO.f7943a.get(i9);
            int iIntValue = ((Integer) packageListInfoO.B.get(i9)).intValue();
            long jLongValue = ((Long) packageListInfoO.f7959z.get(i9)).longValue();
            int iIntValue2 = ((Integer) packageListInfoO.c.get(i9)).intValue();
            if (TextUtils.isEmpty(str)) {
                l.c("OTAService", "packageName not valid!");
            } else if (30 != iIntValue2 && 31 != iIntValue2) {
                l.c("OTAService", "not app type!");
            } else if (iIntValue == 0 || -1 == iIntValue) {
                if (TextUtils.isEmpty(strI) || !strI.contains(str)) {
                    String strH = com.oplus.ota.shelf.g.h(oTAService.f8096i, str);
                    if (TextUtils.isEmpty(strH)) {
                        l.c("OTAService", str + " is null");
                    } else if (!strH.startsWith("/data")) {
                        l.c("OTAService", str + " is system app,need submit session pre-install");
                        ShelfInfo shelfInfo = new ShelfInfo();
                        shelfInfo.f8131a = str;
                        shelfInfo.f8132b = Integer.parseInt((String) packageListInfoO.f7944b.get(i9));
                        arrayList.add(shelfInfo);
                    }
                } else {
                    l.c("OTAService", str + " is multiInstall app,need submit session pre-install");
                    ShelfInfo shelfInfo2 = new ShelfInfo();
                    shelfInfo2.f8131a = str;
                    shelfInfo2.f8132b = Integer.parseInt((String) packageListInfoO.f7944b.get(i9));
                    arrayList.add(shelfInfo2);
                }
                j2 += jLongValue;
            } else {
                l.c("OTAService", str + " patch Result fail!");
            }
        }
        if (!dd.a.L(oTAService.f8096i, j2)) {
            l.c("OTAService", "sota download space not enough!");
            oTAService.f8105y.removeStageProtectInfo(oTAService.f8096i.getPackageName());
            long jF = hd.e.f(hd.e.j());
            StringBuilder sbK = dc.a.k("sotaLowMemory ,needSpace = ", j2, ", availableSpace = ");
            sbK.append(jF);
            l.c("OTAService", sbK.toString());
            ic.f.f9938f.r(30, "update_state");
            ic.f.f9938f.s("sota_update_free_memory_size", j2);
            hd.g.j(oTAService.f8096i).o();
            IStatusObserver iStatusObserver2 = oTAService.f8098p;
            if (iStatusObserver2 != null) {
                try {
                    iStatusObserver2.abUpdateLowMemory();
                } catch (RemoteException unused2) {
                    l.d("OTAService", "sotaLowMemory RemoteException error");
                }
            }
            double d = j2 * 1.2d;
            ed.a.F(oTAService.f8096i, d >= 5.24288E8d ? (long) d : 524288000L);
            return;
        }
        oTAService.f8105y.addStageProtectInfo(oTAService.f8096i.getPackageName(), 7200000L);
        ic.f.f9938f.n("ab_update_progress_float", 0.0f);
        if (ic.f.f9938f.c("have_manually_download", false)) {
            hd.g.j(oTAService.f8096i).p();
        }
        IStatusObserver iStatusObserver3 = oTAService.f8098p;
        if (iStatusObserver3 != null) {
            try {
                iStatusObserver3.updateLoading();
            } catch (RemoteException unused3) {
                l.d("OTAService", "prepareSotaUpdate RemoteException error");
            }
        }
        oTAService.f8106z = System.currentTimeMillis();
        p pVar = oTAService.C;
        h hVar = oTAService.L;
        pVar.getClass();
        l.c("SotaUpdateManager", "startSessionInstall");
        pVar.f("installStageAppList", hVar);
        n nVar = pVar.f8165e;
        if (arrayList.isEmpty()) {
            l.c("SotaUpdateManager", "there is no session install app, return!");
            com.oplus.ota.shelf.d.b(pVar.e(null));
            pVar.f8166f = 0.0f;
            Message messageObtainMessage = nVar.obtainMessage();
            messageObtainMessage.what = 12015;
            nVar.sendMessageDelayed(messageObtainMessage, 500L);
            return;
        }
        if (pVar.c == null) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) pVar.f8164b.getSystemService("power")).newWakeLock(1, "ota:SotaUpdateManager");
            pVar.c = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire(3600000L);
        }
        Message messageObtainMessage2 = nVar.obtainMessage();
        messageObtainMessage2.what = 12007;
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("appList", arrayList);
        messageObtainMessage2.obj = bundle;
        nVar.sendMessage(messageObtainMessage2);
    }

    public final void C(Runnable runnable) {
        ExecutorService executorService = this.f8097j;
        if (executorService == null || executorService.isTerminated() || this.f8097j.isShutdown()) {
            return;
        }
        l.c("OTAService", "the executor is not shut down. do it!");
        this.f8097j.execute(runnable);
    }

    public final void D() {
        boolean zN1 = n8.g.n1(this.f8096i);
        boolean zC0 = n8.g.c0();
        l.c("OTAService", "checkAndNotifyABUpdateIfNeeded manualDownloaded=" + zC0 + ", isNightUpdateEnabledByUserAndServer=" + zN1);
        if (zC0 || !zN1) {
            I();
        }
    }

    public final void F() {
        String strI = ic.f.f9938f.i("local_pkg_path");
        l.d("OTAService", "checkForbidLocalABUpdate file = " + strI);
        Context context = this.f8096i;
        i iVar = this.c;
        uc.b bVar = new uc.b();
        bVar.f13324a = context;
        bVar.c = strI;
        bVar.f13325b = iVar;
        C(bVar);
    }

    public final void G(int i9, String str) {
        ed.a.I(this.f8096i, "26", "notyfy_button");
        if (i9 == 1) {
            if (n8.g.v(this.f8096i, str)) {
                L(str);
                return;
            }
            return;
        }
        if (i9 != 7) {
            if ((i9 == 3 || i9 == 4 || i9 == 5) && n8.g.v(this.f8096i, str)) {
                L(str);
                return;
            }
            return;
        }
        ic.f.f9938f.p("have_manually_download", true);
        if (ic.f.f9938f.c("is_local_update", false)) {
            String strI = ic.f.f9938f.i("local_pkg_path");
            boolean zC = ic.f.f9938f.c("local_downgrade_pkg_flag", false);
            String strI2 = ic.f.f9938f.i("local_pkg_ota_type");
            l.c("OTAService", "filePath = " + strI + ", isDowngradePkg = " + zC + ", otaType = " + strI2);
            if (zC && new File(strI).exists() && ec.g.m() && "AB".equals(strI2)) {
                l.c("OTAService", "checkForbidLocalABUpdate");
                F();
            } else {
                K();
            }
        } else if (dd.a.c()) {
            hd.g.j(this.f8096i).b();
            this.c.sendEmptyMessage(6002);
        } else {
            ic.i.f9941f.p("last_install_failed", true);
            this.c.sendEmptyMessage(7003);
        }
        IStatusObserver iStatusObserver = this.f8098p;
        if (iStatusObserver != null) {
            try {
                iStatusObserver.notifyStateChange(8);
            } catch (RemoteException e3) {
                l.d("OTAService", "notifyStateChange error: " + e3.getMessage());
            }
        }
    }

    public final void H() {
        String str;
        try {
            int iE = ic.f.f9938f.e(-1, "update_state");
            l.c("OTAService", "handleManualDownloadFromNotification: state=" + iE);
            ic.f.f9938f.u("notification_download", "shelf_download_entry");
            if (iE == 4 || iE == 5) {
                str = "notifyDownloadContinue";
            } else {
                str = "notifyManualDownloadInstall";
                String str2 = (String) ic.f.f9938f.l("1,3,5,7,7,7", "upgrade_download_notify_time_interval");
                int iE2 = ic.f.f9938f.e(0, "show_download_notify_count_dcs");
                ArrayMap arrayMap = new ArrayMap();
                arrayMap.put("notification_type", String.valueOf(2));
                arrayMap.put("frequency", str2);
                arrayMap.put("notify_cur_index", String.valueOf(iE2));
                arrayMap.put("click_type", String.valueOf(4));
                ed.a.n(this.f8096i, arrayMap);
            }
            G(iE, str);
        } catch (Exception e3) {
            l.e("OTAService", "handleManualDownloadFromNotification: error", e3);
        }
    }

    public final void I() {
        if (dd.a.b0()) {
            dd.a.j0(this.f8096i);
        } else {
            n8.g.M1(this.f8096i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0417  */
    /* JADX WARN: Code duplicated, block: B:110:0x041a  */
    /* JADX WARN: Code duplicated, block: B:111:0x041d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0420  */
    /* JADX WARN: Code duplicated, block: B:113:0x0423  */
    /* JADX WARN: Code duplicated, block: B:114:0x0426  */
    /* JADX WARN: Code duplicated, block: B:115:0x0429  */
    /* JADX WARN: Code duplicated, block: B:116:0x042c  */
    /* JADX WARN: Code duplicated, block: B:117:0x043e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0441  */
    /* JADX WARN: Code duplicated, block: B:119:0x0444  */
    /* JADX WARN: Code duplicated, block: B:120:0x0446  */
    /* JADX WARN: Code duplicated, block: B:121:0x0448  */
    /* JADX WARN: Code duplicated, block: B:124:0x0463  */
    /* JADX WARN: Code duplicated, block: B:127:0x046c  */
    /* JADX WARN: Code duplicated, block: B:156:0x051a  */
    /* JADX WARN: Code duplicated, block: B:159:0x053e  */
    /* JADX WARN: Code duplicated, block: B:162:0x054c  */
    /* JADX WARN: Code duplicated, block: B:164:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:168:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:174:0x0648 A[Catch: RemoteException -> 0x064f, TRY_LEAVE, TryCatch #16 {RemoteException -> 0x064f, blocks: (B:172:0x0643, B:174:0x0648), top: B:346:0x0643 }] */
    /* JADX WARN: Code duplicated, block: B:315:0x02bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x047b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x0643 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x05ca A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void J(PackageListInfo packageListInfo) {
        ?? r10;
        boolean zContains;
        String str;
        boolean z10;
        int iE;
        int i9;
        ArrayList<String> arrayList;
        boolean z11;
        OTAService oTAService;
        String str2;
        int i10;
        IStatusObserver iStatusObserver;
        int i11;
        Object obj;
        boolean z12;
        OTAService oTAService2;
        String str3;
        Object obj2;
        String str4;
        boolean z13;
        String str5;
        OTAService oTAService3;
        IStatusObserver iStatusObserver2;
        String str6;
        String str7;
        OTAService oTAService4 = this;
        int i12 = packageListInfo.J;
        String str8 = "OTAService";
        String str9 = Constants.DataMigration.SPLIT_TAG;
        String str10 = ";type:";
        String str11 = ";ip:";
        String str12 = ";manualUrl:";
        String str13 = ";url:";
        String str14 = ":";
        String str15 = "moduleType";
        Object obj3 = "pcdn";
        String str16 = "download_url_type";
        String str17 = "cdn";
        String str18 = "component:";
        String str19 = "OTAServicestartFeedbackInfoToServer JSONException.";
        String str20 = "md5";
        String str21 = "shelf_download_entry";
        Object obj4 = "";
        switch (i12) {
            case 2:
                int i13 = 0;
                while (((Integer) packageListInfo.f7949i.get(i13)).intValue() != 1 && i13 < packageListInfo.f7949i.size() - 1) {
                    i13++;
                }
                Long l4 = (Long) packageListInfo.f7950j.get(i13);
                long jLongValue = l4.longValue();
                long jLongValue2 = ((Long) packageListInfo.d.get(i13)).longValue();
                String strSubstring = (String) packageListInfo.f7951p.get(i13);
                String str22 = (String) packageListInfo.f7945e.get(i13);
                ContentValues contentValues = new ContentValues();
                contentValues.put("md5", str22);
                contentValues.put("downloaded_size", l4);
                contentValues.put(Constants.MessagerConstants.PATH_KEY, strSubstring);
                if (jLongValue2 == jLongValue) {
                    l.c("OTAService", "download finished! path=" + strSubstring);
                    contentValues.put("download_state", (Integer) 2);
                }
                ic.b.e().p(contentValues, false);
                if (n8.g.o1(oTAService4.f8096i)) {
                    l.c("OTAService", "cancel download under roaming");
                    ic.b.e().p(null, true);
                    ic.f.v().r(1, "update_state");
                    oTAService4.f8092e.a();
                } else if (!hd.b.f9637o && n8.i.b(oTAService4.f8096i) == 1 && hg.c.u(oTAService4.f8096i) == 1) {
                    l.c("OTAService", "pause download under 2G network");
                    oTAService4.f8092e.h(true);
                } else {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i14 = (oTAService4.f8098p == null || !n8.g.s1()) ? 2000 : 1000;
                        if (jLongValue2 == jLongValue || Math.abs(jCurrentTimeMillis - oTAService4.f8103v) > i14) {
                            if (strSubstring.contains("/")) {
                                strSubstring = strSubstring.substring(strSubstring.lastIndexOf("/"));
                            }
                            l.g("OTAService", "downloading..., index/total=" + (i13 + 1) + "/" + packageListInfo.f7943a.size() + ", name=" + strSubstring + ", speed=" + (((jLongValue - oTAService4.f8104w) / 1024) / ((jCurrentTimeMillis - oTAService4.f8103v) / 1000)) + "K/s, current/size=" + jLongValue + "/" + jLongValue2 + ", percent=" + ((int) (((jLongValue * 1.0f) / jLongValue2) * 100.0f)) + "%");
                            oTAService4.f8103v = System.currentTimeMillis();
                            oTAService4.f8104w = jLongValue;
                            boolean zB = ic.f.v().b("have_manually_download");
                            if (dd.a.W() || !zB) {
                                hd.g.j(oTAService4.f8096i).b();
                            } else {
                                hd.g.j(oTAService4.f8096i).D();
                            }
                            boolean zB2 = ic.f.v().b("auto_download");
                            l.c("OTAService", "autoDownload = " + zB2);
                            boolean z14 = OtaAmapiOemClientHooks.shouldRunAmapiUucHooks(oTAService4.f8096i) && fc.e.c() == Instruction.InstructionType.FORCE;
                            if (zB2 && !z14) {
                                int i15 = Settings.Global.getInt(oTAService4.f8096i.getContentResolver(), "auto_download_network_type", 1);
                                int iB = n8.i.b(oTAService4.f8096i);
                                if (iB == 2) {
                                    if (i15 != 1 && i15 != 0) {
                                        l.c("OTAService", "Network type is Wifi, but user not agree auto download at wifi. Should pauseDownload, dataType = " + i15);
                                        oTAService4.f8092e.h(true);
                                    }
                                } else if (iB == 1 && i15 != 2 && i15 != 0) {
                                    l.c("OTAService", "Network type is mobile, but user not agree auto download at mobile. Should pauseDownload, dataType = " + i15);
                                    oTAService4.f8092e.h(true);
                                }
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    IStatusObserver iStatusObserver3 = oTAService4.f8098p;
                    if (iStatusObserver3 != null) {
                        try {
                            iStatusObserver3.updateDownloadProgress();
                        } catch (RemoteException unused) {
                            l.d("OTAService", "downloading error!");
                        }
                    }
                }
                break;
            case 3:
                ic.f.v().r(11, "update_state");
                boolean zB3 = ic.f.v().b("have_manually_download");
                if (dd.a.W() || !zB3) {
                    hd.g.j(oTAService4.f8096i).b();
                } else {
                    hd.g.j(oTAService4.f8096i).m();
                }
                if (oTAService4.f8098p != null) {
                    try {
                        oTAService4.f8098p.abUpdateFinalizing(ic.f.v().d("ab_finalizing_progress_float"));
                    } catch (RemoteException unused2) {
                        l.d("OTAService", "downloading error!");
                        return;
                    }
                }
                break;
            case 4:
                int iF = ic.f.v().f("reason");
                boolean zB4 = ic.f.v().b("have_manually_download");
                if (dd.a.W() || !zB4) {
                    hd.g.j(oTAService4.f8096i).b();
                } else {
                    hd.g.j(oTAService4.f8096i).y();
                }
                l.c("OTAService", "download paused! reason = " + iF);
                ic.f.v().r(iF, "reason");
                if (iF == -5) {
                    ic.f.v().r(4, "update_state");
                } else {
                    ic.f.v().r(5, "update_state");
                }
                IStatusObserver iStatusObserver4 = oTAService4.f8098p;
                if (iStatusObserver4 != null) {
                    try {
                        iStatusObserver4.downloadPause(iF);
                    } catch (RemoteException unused3) {
                        l.d("OTAService", "downloading error!");
                    }
                }
                ed.a.r(oTAService4.f8096i);
                n8.g.M2(oTAService4.f8096i, "download_job", false);
                break;
            case 5:
                if (!E(oTAService4.f8096i)) {
                    int iF2 = ic.f.v().f("update_state");
                    if (iF2 == 5 || iF2 == 4) {
                        l.g("OTAService", "download pause when check md5, so return");
                    } else {
                        PowerManager.WakeLock wakeLockNewWakeLock = oTAService4.f8095h.newWakeLock(1, "ota:ota_download_finish");
                        wakeLockNewWakeLock.acquire();
                        dd.a.g(oTAService4.f8096i);
                        l.g("OTAService", "ota download success and md5 verify success");
                        for (int i16 = 0; i16 < packageListInfo.f7943a.size(); i16++) {
                            String str23 = (String) packageListInfo.f7951p.get(i16);
                            String str24 = (String) packageListInfo.f7945e.get(i16);
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("md5", str24);
                            contentValues2.put(Constants.MessagerConstants.PATH_KEY, str23);
                            ic.b.e().p(contentValues2, false);
                        }
                        boolean zB5 = ic.f.v().b("auto_download");
                        PackageListInfo packageListInfoO = ic.b.e().o();
                        if (com.oplus.ota.shelf.g.q()) {
                            l.g("OTAService", "sota download success");
                            boolean zC = ic.i.f9941f.c("is_support_app_patch", true);
                            if (packageListInfoO == null || !zC) {
                                zContains = false;
                            } else {
                                zContains = packageListInfoO.c.contains(31);
                                if (zContains) {
                                    Context context = oTAService4.f8096i;
                                    i iVar = oTAService4.c;
                                    jc.f fVar = new jc.f();
                                    fVar.f10435e = false;
                                    fVar.f10434b = context;
                                    fVar.c = packageListInfoO;
                                    fVar.d = iVar;
                                    oTAService4.C(fVar);
                                }
                            }
                            if (!zContains) {
                                ArrayList arrayList2 = dd.a.f8590a;
                                ic.f.f9938f.r(0, "ab_update_retry_times");
                                oTAService4.C(new bd.a(oTAService4.f8096i, ic.f.f9938f.i(str21), "", "DOWN_SUCC", null));
                                ic.f.f9938f.r(7, "update_state");
                                Message messageObtainMessage = oTAService4.c.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
                                Bundle bundle = new Bundle();
                                bundle.putBoolean("result", true);
                                messageObtainMessage.setData(bundle);
                                oTAService4.c.sendMessage(messageObtainMessage);
                            }
                            wakeLockNewWakeLock.release();
                        } else {
                            hd.g.j(oTAService4.f8096i).b();
                            l.g("OTAService", "ota download success");
                            if (ec.g.q()) {
                                ic.f.v().p("status_verify_ota_package", true);
                                IStatusObserver iStatusObserver5 = oTAService4.f8098p;
                                if (iStatusObserver5 != null) {
                                    try {
                                        iStatusObserver5.updateDownloadProgress();
                                    } catch (RemoteException unused4) {
                                        l.d("OTAService", "verify error!");
                                    }
                                }
                                oTAService4.C(new jc.f(oTAService4.f8096i, packageListInfoO, oTAService4.c, zB5));
                            } else {
                                if (ec.g.r()) {
                                    ec.g.w();
                                }
                                ic.f.v().r(6, "update_state");
                                IStatusObserver iStatusObserver6 = oTAService4.f8098p;
                                if (iStatusObserver6 != null) {
                                    r10 = 1;
                                    r10 = 1;
                                    try {
                                        iStatusObserver6.downLoadFinished(true);
                                    } catch (RemoteException unused5) {
                                        l.d("OTAService", "download finish error!");
                                    }
                                } else {
                                    r10 = 1;
                                }
                                oTAService4.C(new fd.b(r10, oTAService4.f8096i, null));
                                oTAService4.C(new com.oplus.ota.query.c(r10, oTAService4.f8096i, new ArrayList()));
                                Message messageObtainMessage2 = oTAService4.c.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
                                Bundle bundle2 = new Bundle();
                                bundle2.putBoolean("result", r10);
                                bundle2.putInt("failedReason", 0);
                                bundle2.putBoolean("autoDownload", zB5);
                                messageObtainMessage2.setData(bundle2);
                                oTAService4.c.sendMessage(messageObtainMessage2);
                            }
                            wakeLockNewWakeLock.release();
                        }
                    }
                    break;
                }
                break;
            case 6:
            case 8:
            case 9:
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 22:
            case 25:
                String str25 = str9;
                OTAService oTAService5 = oTAService4;
                int iF3 = ic.f.v().f("update_state");
                if (!oTAService5.f8090a) {
                    String str26 = "OTAService";
                    if (iF3 <= 1) {
                        str = str26;
                    } else if (!E(oTAService5.f8096i)) {
                        boolean zR = ec.g.r();
                        if (zR) {
                            ec.g.g(oTAService5.f8096i, ec.a.c);
                            if (!ec.b.f8732b.contains(Integer.valueOf(i12))) {
                                ec.g.b();
                            }
                        }
                        boolean zB6 = ic.f.v().b("have_manually_download");
                        if (!dd.a.W() && zB6) {
                            if (9 == i12) {
                                if (zR) {
                                    long jN = (ic.b.e().n() * 3) / 2;
                                    ic.f.v().s("ab_update_free_memory_size", SystemProperties.getLong("persist.vendor.oplus.update_required_space", jN >= 524288000 ? jN : 524288000L));
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (hd.b.f9635m) {
                                    hd.g.j(oTAService5.f8096i).x();
                                }
                                z10 = z13;
                            } else {
                                hd.g.j(oTAService5.f8096i).x();
                            }
                            oTAService5.f8105y.removeStageProtectInfo(oTAService5.f8096i.getPackageName());
                            ic.f.v().r(3, "update_state");
                            iE = -1;
                            switch (i12) {
                                case 6:
                                    iE = ic.f.v().e(-1, "streaming_download_fail_extra_reason");
                                    ic.f.v().m("streaming_download_fail_extra_reason");
                                    break;
                                case 8:
                                    iE = -2;
                                    break;
                                case 9:
                                    iE = -3;
                                    break;
                                case 11:
                                    iE = -15;
                                    break;
                                case 12:
                                    iE = -16;
                                    break;
                                case 13:
                                    iE = ic.f.v().e(-14, "streaming_download_fail_extra_reason");
                                    ic.f.v().m("streaming_download_fail_extra_reason");
                                    break;
                                case 14:
                                case 18:
                                    iE = -17;
                                    break;
                                case 16:
                                    iE = packageListInfo.L;
                                    break;
                                case 17:
                                    iE = -30;
                                    break;
                                case 19:
                                    iE = -31;
                                    break;
                                case 21:
                                    iE = -32;
                                    break;
                                case 22:
                                    iE = -33;
                                    break;
                                case 25:
                                    iE = -43;
                                    break;
                            }
                            i9 = iE;
                            arrayList = new ArrayList<>();
                            if (com.oplus.ota.shelf.g.q()) {
                                i11 = 0;
                                while (i11 < packageListInfo.f7943a.size()) {
                                    if (((Integer) packageListInfo.f7949i.get(i11)).intValue() != 2) {
                                        try {
                                            JSONArray jSONArray = new JSONArray();
                                            String str27 = (String) packageListInfo.f7943a.get(i11);
                                            int i17 = Integer.parseInt((String) packageListInfo.f7944b.get(i11));
                                            z12 = z10;
                                            try {
                                                JSONObject jSONObject = new JSONObject();
                                                try {
                                                    jSONObject.put("sotaVersion", packageListInfo.x.get(i11));
                                                    jSONObject.put("moduleName", str27);
                                                    jSONObject.put("moduleVersion", i17);
                                                    jSONObject.put(str15, "apk");
                                                    jSONObject.put(com.heytap.mcssdk.mode.Message.TYPE, i9);
                                                    obj2 = obj;
                                                    try {
                                                        jSONObject.put("msg", obj2);
                                                        jSONArray.put(jSONObject);
                                                        arrayList.add(n8.g.x0(jSONArray).toString());
                                                        str3 = str21;
                                                        try {
                                                            oTAService2 = this;
                                                            str15 = str15;
                                                            try {
                                                                oTAService2.C(new bd.a(oTAService2.f8096i, ic.f.v().i(str3), "", "DOWN_FAIL", jSONArray));
                                                            } catch (Exception e10) {
                                                                e = e10;
                                                                e.printStackTrace();
                                                                str19 = str19;
                                                                str4 = str26;
                                                                l.d(str4, str19);
                                                            }
                                                        } catch (Exception e11) {
                                                            e = e11;
                                                            oTAService2 = this;
                                                            str15 = str15;
                                                        }
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        oTAService2 = this;
                                                        str15 = str15;
                                                        str3 = str21;
                                                    }
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    oTAService2 = this;
                                                    str3 = str21;
                                                    obj2 = obj;
                                                    e.printStackTrace();
                                                    str19 = str19;
                                                    str4 = str26;
                                                    l.d(str4, str19);
                                                    i11++;
                                                    str26 = str4;
                                                    str19 = str19;
                                                    obj = obj2;
                                                    oTAService5 = oTAService2;
                                                    str21 = str3;
                                                    z10 = z12;
                                                    str15 = str15;
                                                }
                                            } catch (Exception e14) {
                                                e = e14;
                                                oTAService2 = oTAService5;
                                                str3 = str21;
                                                obj2 = obj;
                                                e.printStackTrace();
                                                str19 = str19;
                                                str4 = str26;
                                                l.d(str4, str19);
                                                i11++;
                                                str26 = str4;
                                                str19 = str19;
                                                obj = obj2;
                                                oTAService5 = oTAService2;
                                                str21 = str3;
                                                z10 = z12;
                                                str15 = str15;
                                            }
                                        } catch (Exception e15) {
                                            e = e15;
                                            z12 = z10;
                                        }
                                    } else {
                                        z12 = z10;
                                        str15 = str15;
                                        oTAService2 = oTAService5;
                                        str3 = str21;
                                        obj2 = obj;
                                    }
                                    str4 = str26;
                                    i11++;
                                    str26 = str4;
                                    str19 = str19;
                                    obj = obj2;
                                    oTAService5 = oTAService2;
                                    str21 = str3;
                                    z10 = z12;
                                    str15 = str15;
                                }
                                z11 = z10;
                                oTAService = oTAService5;
                                str2 = str26;
                            } else {
                                z11 = z10;
                                oTAService = oTAService5;
                                str2 = str26;
                                i10 = 0;
                                while (i10 < packageListInfo.f7943a.size()) {
                                    String str28 = str18;
                                    StringBuilder sb2 = new StringBuilder(str28);
                                    sb2.append((String) packageListInfo.f7943a.get(i10));
                                    String str29 = str14;
                                    sb2.append(str29);
                                    sb2.append((String) packageListInfo.f7944b.get(i10));
                                    String str30 = str13;
                                    sb2.append(str30);
                                    sb2.append((String) packageListInfo.f7947g.get(i10));
                                    String str31 = str12;
                                    sb2.append(str31);
                                    sb2.append((String) packageListInfo.f7948h.get(i10));
                                    String str32 = str11;
                                    sb2.append(str32);
                                    sb2.append((String) packageListInfo.f7956v.get(i10));
                                    String str33 = str10;
                                    sb2.append(str33);
                                    sb2.append(packageListInfo.c.get(i10));
                                    String str34 = str25;
                                    sb2.append(str34);
                                    arrayList.add(sb2.toString());
                                    if (((Integer) packageListInfo.f7949i.get(i10)).intValue() == 1) {
                                        Q(packageListInfo, i10);
                                    }
                                    i10++;
                                    str18 = str28;
                                    str14 = str29;
                                    str13 = str30;
                                    str12 = str31;
                                    str11 = str32;
                                    str10 = str33;
                                    str25 = str34;
                                }
                                oTAService.A.e(packageListInfo);
                                if (ic.f.v().j(str16, str17).equals(obj3)) {
                                    ec.g.a();
                                }
                                oTAService.C(new fd.b(i9, oTAService.f8096i, arrayList));
                                oTAService.C(new com.oplus.ota.query.c(i9, oTAService.f8096i, arrayList));
                            }
                            Message messageObtainMessage3 = oTAService.c.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
                            Bundle bundle3 = new Bundle();
                            bundle3.putBoolean("result", false);
                            bundle3.putInt("failedReason", i9);
                            bundle3.putBoolean("autoDownload", ic.f.v().b("auto_download"));
                            bundle3.putStringArrayList("failedComponentInfo", arrayList);
                            messageObtainMessage3.setData(bundle3);
                            oTAService.c.sendMessage(messageObtainMessage3);
                            iStatusObserver = oTAService.f8098p;
                            if (iStatusObserver != null) {
                                try {
                                    iStatusObserver.downloadFailed();
                                    if (z11) {
                                        oTAService.f8098p.showDownloadLowMemory();
                                    }
                                } catch (RemoteException unused6) {
                                    l.d(str2, "download finish error!");
                                    return;
                                }
                            }
                            break;
                        }
                        z10 = false;
                        oTAService5.f8105y.removeStageProtectInfo(oTAService5.f8096i.getPackageName());
                        ic.f.v().r(3, "update_state");
                        iE = -1;
                        switch (i12) {
                            case 6:
                                iE = ic.f.v().e(-1, "streaming_download_fail_extra_reason");
                                ic.f.v().m("streaming_download_fail_extra_reason");
                                break;
                            case 8:
                                iE = -2;
                                break;
                            case 9:
                                iE = -3;
                                break;
                            case 11:
                                iE = -15;
                                break;
                            case 12:
                                iE = -16;
                                break;
                            case 13:
                                iE = ic.f.v().e(-14, "streaming_download_fail_extra_reason");
                                ic.f.v().m("streaming_download_fail_extra_reason");
                                break;
                            case 14:
                            case 18:
                                iE = -17;
                                break;
                            case 16:
                                iE = packageListInfo.L;
                                break;
                            case 17:
                                iE = -30;
                                break;
                            case 19:
                                iE = -31;
                                break;
                            case 21:
                                iE = -32;
                                break;
                            case 22:
                                iE = -33;
                                break;
                            case 25:
                                iE = -43;
                                break;
                        }
                        i9 = iE;
                        arrayList = new ArrayList<>();
                        if (com.oplus.ota.shelf.g.q()) {
                            i11 = 0;
                            while (i11 < packageListInfo.f7943a.size()) {
                                if (((Integer) packageListInfo.f7949i.get(i11)).intValue() != 2) {
                                    JSONArray jSONArray2 = new JSONArray();
                                    String str210 = (String) packageListInfo.f7943a.get(i11);
                                    int i18 = Integer.parseInt((String) packageListInfo.f7944b.get(i11));
                                    z12 = z10;
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("sotaVersion", packageListInfo.x.get(i11));
                                    jSONObject2.put("moduleName", str210);
                                    jSONObject2.put("moduleVersion", i18);
                                    jSONObject2.put(str15, "apk");
                                    jSONObject2.put(com.heytap.mcssdk.mode.Message.TYPE, i9);
                                    obj2 = obj;
                                    jSONObject2.put("msg", obj2);
                                    jSONArray2.put(jSONObject2);
                                    arrayList.add(n8.g.x0(jSONArray2).toString());
                                    str3 = str21;
                                    oTAService2 = this;
                                    str15 = str15;
                                    oTAService2.C(new bd.a(oTAService2.f8096i, ic.f.v().i(str3), "", "DOWN_FAIL", jSONArray2));
                                } else {
                                    z12 = z10;
                                    str15 = str15;
                                    oTAService2 = oTAService5;
                                    str3 = str21;
                                    obj2 = obj;
                                }
                                str4 = str26;
                                i11++;
                                str26 = str4;
                                str19 = str19;
                                obj = obj2;
                                oTAService5 = oTAService2;
                                str21 = str3;
                                z10 = z12;
                                str15 = str15;
                            }
                            z11 = z10;
                            oTAService = oTAService5;
                            str2 = str26;
                        } else {
                            z11 = z10;
                            oTAService = oTAService5;
                            str2 = str26;
                            i10 = 0;
                            while (i10 < packageListInfo.f7943a.size()) {
                                String str211 = str18;
                                StringBuilder sb3 = new StringBuilder(str211);
                                sb3.append((String) packageListInfo.f7943a.get(i10));
                                String str212 = str14;
                                sb3.append(str212);
                                sb3.append((String) packageListInfo.f7944b.get(i10));
                                String str35 = str13;
                                sb3.append(str35);
                                sb3.append((String) packageListInfo.f7947g.get(i10));
                                String str36 = str12;
                                sb3.append(str36);
                                sb3.append((String) packageListInfo.f7948h.get(i10));
                                String str37 = str11;
                                sb3.append(str37);
                                sb3.append((String) packageListInfo.f7956v.get(i10));
                                String str38 = str10;
                                sb3.append(str38);
                                sb3.append(packageListInfo.c.get(i10));
                                String str39 = str25;
                                sb3.append(str39);
                                arrayList.add(sb3.toString());
                                if (((Integer) packageListInfo.f7949i.get(i10)).intValue() == 1) {
                                    Q(packageListInfo, i10);
                                }
                                i10++;
                                str18 = str211;
                                str14 = str212;
                                str13 = str35;
                                str12 = str36;
                                str11 = str37;
                                str10 = str38;
                                str25 = str39;
                            }
                            oTAService.A.e(packageListInfo);
                            if (ic.f.v().j(str16, str17).equals(obj3)) {
                                ec.g.a();
                            }
                            oTAService.C(new fd.b(i9, oTAService.f8096i, arrayList));
                            oTAService.C(new com.oplus.ota.query.c(i9, oTAService.f8096i, arrayList));
                        }
                        Message messageObtainMessage4 = oTAService.c.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
                        Bundle bundle4 = new Bundle();
                        bundle4.putBoolean("result", false);
                        bundle4.putInt("failedReason", i9);
                        bundle4.putBoolean("autoDownload", ic.f.v().b("auto_download"));
                        bundle4.putStringArrayList("failedComponentInfo", arrayList);
                        messageObtainMessage4.setData(bundle4);
                        oTAService.c.sendMessage(messageObtainMessage4);
                        iStatusObserver = oTAService.f8098p;
                        if (iStatusObserver != null) {
                            iStatusObserver.downloadFailed();
                            if (z11) {
                                oTAService.f8098p.showDownloadLowMemory();
                            }
                        }
                        break;
                    }
                } else {
                    str = "OTAService";
                }
                oTAService5.f8090a = false;
                oTAService5.f8105y.removeStageProtectInfo(oTAService5.f8096i.getPackageName());
                l.c(str, "download failed is from delete item, return.");
                break;
            case 10:
                l.g("OTAService", "ota download cancel");
                if (ec.g.r()) {
                    ec.g.g(oTAService4.f8096i, ec.a.c);
                }
                if (n8.g.o1(oTAService4.f8096i)) {
                    Message messageObtainMessage5 = oTAService4.c.obtainMessage(11001);
                    Bundle bundle5 = new Bundle();
                    bundle5.putInt("failedReason", -42);
                    messageObtainMessage5.setData(bundle5);
                    oTAService4.c.sendMessage(messageObtainMessage5);
                }
                oTAService4.f8105y.removeStageProtectInfo(oTAService4.f8096i.getPackageName());
                break;
            case 15:
                ArrayList<String> arrayList3 = new ArrayList<>();
                ic.f.v().r(3, "update_state");
                int i19 = 0;
                while (true) {
                    if (i19 < packageListInfo.f7943a.size()) {
                        String str40 = (String) packageListInfo.f7945e.get(i19);
                        String str41 = (String) packageListInfo.f7946f.get(i19);
                        if (TextUtils.isEmpty(str41) || str41.equalsIgnoreCase(str40)) {
                            i19++;
                            str18 = str18;
                            obj4 = obj4;
                            oTAService4 = oTAService4;
                            str10 = str10;
                            str8 = str8;
                            str20 = str20;
                            obj3 = obj3;
                            str17 = str17;
                            str16 = str16;
                            str9 = str9;
                        } else {
                            l.g(str8, "ota download success but md5 verify fail, database md5=" + str40 + " localMd5=" + str41);
                            if (com.oplus.ota.shelf.g.q()) {
                                try {
                                    JSONArray jSONArray3 = new JSONArray();
                                    String str42 = (String) packageListInfo.f7943a.get(i19);
                                    str6 = str8;
                                    try {
                                        int i20 = Integer.parseInt((String) packageListInfo.f7944b.get(i19));
                                        try {
                                            JSONObject jSONObject3 = new JSONObject();
                                            jSONObject3.put("sotaVersion", packageListInfo.x.get(i19));
                                            jSONObject3.put("moduleName", str42);
                                            jSONObject3.put("moduleVersion", i20);
                                            jSONObject3.put("moduleType", "apk");
                                            jSONObject3.put(str20, str40);
                                            jSONObject3.put("localMd5", str41);
                                            jSONObject3.put(com.heytap.mcssdk.mode.Message.TYPE, -5);
                                            jSONObject3.put("msg", obj4);
                                            jSONArray3.put(jSONObject3);
                                            arrayList3 = arrayList3;
                                            arrayList3.add(n8.g.x0(jSONArray3).toString());
                                            oTAService3 = this;
                                            try {
                                                oTAService3.C(new bd.a(oTAService3.f8096i, ic.f.v().i(str21), "", "DOWN_FAIL", jSONArray3));
                                                str7 = str6;
                                            } catch (Exception e16) {
                                                e = e16;
                                                e.printStackTrace();
                                                str7 = str6;
                                                l.d(str7, str19);
                                            }
                                        } catch (Exception e17) {
                                            e = e17;
                                            oTAService3 = this;
                                            arrayList3 = arrayList3;
                                        }
                                    } catch (Exception e18) {
                                        e = e18;
                                        oTAService3 = this;
                                        e.printStackTrace();
                                        str7 = str6;
                                        l.d(str7, str19);
                                        boolean zB7 = ic.f.v().b("have_manually_download");
                                        if (!dd.a.W()) {
                                            hd.g.j(oTAService3.f8096i).x();
                                        }
                                        str5 = str7;
                                        oTAService3.A.e(packageListInfo);
                                        iStatusObserver2 = oTAService3.f8098p;
                                        if (iStatusObserver2 != null) {
                                            try {
                                                iStatusObserver2.downloadFailed();
                                            } catch (RemoteException unused7) {
                                                l.d(str5, "download finish error!");
                                            }
                                            break;
                                        }
                                        Message messageObtainMessage6 = oTAService3.c.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
                                        Bundle bundle6 = new Bundle();
                                        bundle6.putBoolean("result", false);
                                        bundle6.putInt("failedReason", -5);
                                        bundle6.putBoolean("autoDownload", ic.f.v().b("auto_download"));
                                        bundle6.putStringArrayList("failedComponentInfo", arrayList3);
                                        messageObtainMessage6.setData(bundle6);
                                        oTAService3.c.sendMessage(messageObtainMessage6);
                                        return;
                                    }
                                } catch (Exception e19) {
                                    e = e19;
                                    str6 = str8;
                                }
                            } else {
                                str7 = str8;
                                oTAService3 = this;
                                if (ic.f.v().j(str16, str17).equals(obj3)) {
                                    ec.g.a();
                                }
                                StringBuilder sb4 = new StringBuilder(str18);
                                sb4.append((String) packageListInfo.f7943a.get(i19));
                                sb4.append(str14);
                                sb4.append((String) packageListInfo.f7944b.get(i19));
                                sb4.append(str13);
                                sb4.append((String) packageListInfo.f7947g.get(i19));
                                sb4.append(str12);
                                sb4.append((String) packageListInfo.f7948h.get(i19));
                                sb4.append(str11);
                                dc.a.s(sb4, (String) packageListInfo.f7956v.get(i19), ";md5:", str40, ";localMd5:");
                                sb4.append(str41);
                                sb4.append(str10);
                                sb4.append(packageListInfo.c.get(i19));
                                sb4.append(str9);
                                arrayList3.add(sb4.toString());
                                Q(packageListInfo, i19);
                                oTAService3.C(new fd.b(-5, oTAService3.f8096i, arrayList3));
                                oTAService3.C(new com.oplus.ota.query.c(-5, oTAService3.f8096i, arrayList3));
                            }
                            boolean zB8 = ic.f.v().b("have_manually_download");
                            if (!dd.a.W() && zB8) {
                                hd.g.j(oTAService3.f8096i).x();
                            }
                            str5 = str7;
                        }
                    } else {
                        str5 = str8;
                        oTAService3 = oTAService4;
                    }
                }
                oTAService3.A.e(packageListInfo);
                iStatusObserver2 = oTAService3.f8098p;
                if (iStatusObserver2 != null) {
                    iStatusObserver2.downloadFailed();
                }
                Message messageObtainMessage7 = oTAService3.c.obtainMessage(MspSdkCode.CODE_REFUSE_GUIDE);
                Bundle bundle7 = new Bundle();
                bundle7.putBoolean("result", false);
                bundle7.putInt("failedReason", -5);
                bundle7.putBoolean("autoDownload", ic.f.v().b("auto_download"));
                bundle7.putStringArrayList("failedComponentInfo", arrayList3);
                messageObtainMessage7.setData(bundle7);
                oTAService3.c.sendMessage(messageObtainMessage7);
                break;
            case 23:
                ic.f.v().r(34, "update_state");
                boolean zB9 = ic.f.v().b("have_manually_download");
                if (dd.a.W() || !zB9) {
                    hd.g.j(oTAService4.f8096i).b();
                } else {
                    hd.g.j(oTAService4.f8096i).q();
                }
                if (oTAService4.f8098p != null) {
                    try {
                        oTAService4.f8098p.abUpdateVerifying(ic.f.v().d("ab_verifying_progress_float"));
                    } catch (RemoteException unused8) {
                        l.d("OTAService", "downloading error!");
                        return;
                    }
                }
                break;
            case 24:
                l.d("OTAService", "DOWNLOAD_STATE_TASTE_LIMIT!");
                IStatusObserver iStatusObserver7 = oTAService4.f8098p;
                if (iStatusObserver7 == null) {
                    oTAService4.c.sendEmptyMessage(10007);
                } else {
                    try {
                        iStatusObserver7.downloadTasteLimitFailed();
                    } catch (RemoteException unused9) {
                        l.d("OTAService", "download finish error!");
                        return;
                    }
                }
                break;
        }
    }

    public final void K() {
        if (ec.g.m()) {
            ic.f.f9938f.r(8, "update_state");
            hd.g.j(this.f8096i).p();
        } else {
            ic.f.f9938f.r(31, "update_state");
            this.c.sendEmptyMessage(11102);
        }
        this.f8105y.addStageProtectInfo(this.f8096i.getPackageName(), 7200000L);
        Context context = this.f8096i;
        String strI = ic.f.f9938f.i("local_pkg_uri");
        i iVar = this.c;
        uc.c cVar = new uc.c();
        cVar.d = null;
        cVar.f13326a = context;
        cVar.f13327b = strI;
        cVar.c = iVar;
        C(cVar);
    }

    public final void L(String str) {
        int iE;
        l.g("OTAService", "prepareDownload");
        if (n8.i.b(this) == 0 && (1 == (iE = ic.f.f9938f.e(-1, "update_state")) || 5 == iE || 4 == iE)) {
            l.c("OTAService", "network is not OK!");
            S(DataTypeConstants.USER_ACTION);
            return;
        }
        if (n8.g.o1(this.f8096i)) {
            l.c("OTAService", "under roaming popup can not download dialog");
            S(1002);
            return;
        }
        if (1 != dd.a.H(this.f8096i)) {
            OtaAmapiOemClientHooks.reportDownloadPreventedBeforeStart(this.f8096i, SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType.INSUFFICIENT_STORAGE, OtaAmapiOemClientHooks.OEM_PREVENTED_AUTO_STORAGE, "Insufficient storage for OTA download");
            S(123476);
            return;
        }
        int iB = n8.i.b(this.f8096i);
        dc.a.m(iB, "checkNetworkType net: ", "OTAService");
        if (1 != iB) {
            int i9 = Settings.Global.getInt(this.f8096i.getContentResolver(), "auto_download_network_type", 1);
            boolean z10 = hd.b.f9631i == 3;
            if (i9 == 3 && !z10) {
                S(DataTypeConstants.EXCEPTION);
            }
            R(str);
            return;
        }
        long jN = ic.b.f9933g.n();
        long jM = ic.b.f9933g.m();
        if (jN > 0 && jM >= jN) {
            StringBuilder sbK = dc.a.k("no_remaining_download_bytes, remainingBytes=", jN - jM, ", totalSize=");
            sbK.append(jN);
            sbK.append(", downloaded=");
            sbK.append(jM);
            sbK.append(", downloadType=");
            sbK.append(str);
            l.c("OTAService", sbK.toString());
            R(str);
            return;
        }
        if (!hd.b.f9637o && hg.c.u(this.f8096i) == 1) {
            l.c("OTAService", "popup 2G can not download dialog");
            S(DataTypeConstants.PAGE_VISIT);
            return;
        }
        Intent intent = new Intent("com.oplus.ota.MAIN");
        intent.setFlags(805306368);
        intent.setPackage("com.oplus.ota");
        intent.putExtra("show_dialog_type", DataTypeConstants.SPECIAL_APP_START);
        intent.putExtra("show_dialog_request_id", SystemClock.elapsedRealtimeNanos());
        intent.putExtra("downloadType", str);
        this.f8096i.startActivity(intent);
    }

    public final void M() {
        Context context = this.f8096i;
        if (context == null) {
            return;
        }
        int iE = re.c.E(context);
        if (iE == 4) {
            int iE2 = ic.f.f9938f.e(-1, "update_state");
            if (iE2 != 12) {
                dc.a.v(iE2, "prepareInstall, error state = ", "OTAService");
                return;
            }
            if (dd.a.V(this.f8096i)) {
                S(1);
                return;
            } else if (ic.f.f9938f.c("is_local_update", false)) {
                this.c.sendEmptyMessage(6003);
                return;
            } else {
                this.c.sendEmptyMessage(6002);
                return;
            }
        }
        if (iE == 3) {
            if (ec.g.q()) {
                S(20201217);
                return;
            } else {
                S(202008122);
                return;
            }
        }
        if (iE == 1) {
            S(1);
        } else if (iE == 2) {
            S(2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    public final void N(PackageListInfo packageListInfo, String str) {
        boolean zContains;
        hd.g.j(this.f8096i).b();
        dd.a.i(this.f8096i);
        if (this.f8092e == null || packageListInfo == null) {
            return;
        }
        if (n8.g.o1(this.f8096i)) {
            l.d("OTAService", "can not download under Roaming");
            return;
        }
        if (n8.i.b(this.f8096i) == 1 && hg.c.u(this.f8096i) == 1 && !hd.b.f9637o) {
            l.d("OTAService", "can not download under 2G network");
            return;
        }
        int iSchedule = 0;
        boolean zC = ic.f.f9938f.c("auto_download", false);
        boolean zE = n8.i.e(this.f8096i);
        NetworkInfo networkInfo = ((ConnectivityManager) this.f8096i.getSystemService("connectivity")).getNetworkInfo(7);
        NetworkInfo.State state = networkInfo == null ? NetworkInfo.State.UNKNOWN : networkInfo.getState();
        boolean z10 = state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING;
        if (zC && (zE || z10)) {
            l.c("OTAService", "personal wifi OR BT Network, do not auto download");
            return;
        }
        n8.g.p2(this.f8096i, true);
        l.c("OTAService", "prepareStartDownload");
        dd.a.f(this.f8096i);
        if (n8.g.i1(str)) {
            l.c("CommonUtil", "setManualDownloadFlag = true");
            ic.f.f9938f.p("isManualDownload", true);
        } else {
            if (TextUtils.isEmpty(str)) {
                zContains = false;
            } else {
                zContains = n8.k.f11869e.contains(str);
                dc.a.q("isDownloadCheckType = ", "CommonUtil", zContains);
            }
            if (zContains) {
                l.c("CommonUtil", "setManualDownloadFlag = true");
                ic.f.f9938f.p("isManualDownload", true);
            }
        }
        OtaAmapiOemClientHooks.reportSystemUpdateDownloadingBeforeTransferSync(this.f8096i);
        jc.d dVar = this.f8092e;
        dVar.getClass();
        if (0 == ic.b.f9933g.m()) {
            ic.f.f9938f.s("download_begin_time", System.currentTimeMillis());
            ic.f.f9938f.r(new ic.h(dVar.f10417a, 0).e(3, "key_download_threads_number"), "download_threads_number");
            ic.f.f9938f.s("total_download_time", 0L);
        }
        if (ic.f.f9938f.c("auto_download", false) && dVar.d) {
            if (dd.a.J(dVar.f10417a)) {
                l.d("OtaDownloadManager", "some job has already been in pending list, don`t add again!");
            } else {
                Context context = dVar.f10417a;
                try {
                    JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                    JobInfo.Builder builder = new JobInfo.Builder(2002101, new ComponentName(context.getPackageName(), AutoDownloadJobService.class.getName()));
                    try {
                        OplusJobInfo.Builder builder2 = new OplusJobInfo.Builder(builder);
                        builder2.setExtraJob(true);
                        builder2.setHasCpuConstraint(true);
                        builder2.setRequiresProtectFore(true, OplusJobInfo.PROTECT_FORE_NET);
                    } catch (Throwable th) {
                        l.d("OTAStrategy", "osVersion:" + OplusBuild.getOplusOSVERSION() + " oplusBuilder failed:" + th.toString());
                    }
                    builder.setOverrideDeadline(7200000L);
                    iSchedule = jobScheduler.schedule(builder.build());
                } catch (Exception unused) {
                    l.c("OTAStrategy", "oplus schedulejob is not supported");
                }
                if (iSchedule == 1) {
                    l.d("OtaDownloadManager", "auto download start, schedule job!");
                }
            }
            this.f8105y.addStageProtectInfo(this.f8096i.getPackageName(), 7200000L);
        }
        l.d("OtaDownloadManager", "Do not set AutoDownloadJob");
        l.c("OtaDownloadManager", "manual download start!");
        dVar.l(packageListInfo);
        this.f8105y.addStageProtectInfo(this.f8096i.getPackageName(), 7200000L);
    }

    public final void O(int i9, boolean z10) {
        Message message = new Message();
        message.what = i9;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_night_install", z10);
        message.setData(bundle);
        this.c.sendMessage(message);
    }

    public final void R(String str) {
        ic.f.f9938f.p("have_manually_download", true);
        this.f8090a = false;
        PackageListInfo packageListInfoC = ic.b.f9933g.c();
        ic.f.f9938f.r(1, "speed_mode");
        ic.f.f9938f.r(1, "support_mobile");
        ic.f.f9938f.p("auto_download", false);
        n8.g.M2(this.f8096i, "download_job", true);
        N(packageListInfoC, str);
    }

    public final void S(int i9) {
        try {
            Intent intent = new Intent("com.oplus.ota.MAIN");
            intent.setFlags(805306368);
            intent.setPackage("com.oplus.ota");
            intent.putExtra("show_dialog_type", i9);
            intent.putExtra("show_dialog_request_id", SystemClock.elapsedRealtimeNanos());
            this.f8096i.startActivity(intent);
            l.c("OTAService", "startEntryActivityWithError: errorType=" + i9);
        } catch (Exception e3) {
            l.e("OTAService", "startEntryActivityWithError error: " + e3.getMessage(), e3);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (this.d == null) {
            this.d = new j(this);
        }
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0175  */
    /* JADX WARN: Code duplicated, block: B:53:0x017c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0186  */
    /* JADX WARN: Code duplicated, block: B:57:0x018c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0193  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b3 A[ADDED_TO_REGION] */
    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        l.g("OTAService", "ota onCreate...");
        this.f8096i = getApplicationContext();
        this.f8091b.start();
        this.c = new i(this, this.f8091b.getLooper());
        this.f8097j = Executors.newSingleThreadExecutor();
        new ic.h(this.f8096i, 0);
        jc.d dVarD = jc.d.d(this.f8096i);
        this.f8092e = dVarD;
        dVarD.f10418b = this;
        ec.f fVarI = ec.f.i();
        this.x = fVarI;
        fVarI.e();
        this.f8095h = (PowerManager) this.f8096i.getSystemService("power");
        this.f8105y = new OplusWhiteListManager(this.f8096i);
        Context context = this.f8096i;
        this.A = new hc.b(context);
        if (p.f8162j == null) {
            synchronized (p.class) {
                try {
                    if (p.f8162j == null) {
                        p.f8162j = new p(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.C = p.f8162j;
        this.D = m.b(this.f8096i);
        if (hd.b.f9632j && ub.a.f(this.f8096i)) {
            this.c.sendEmptyMessage(10007);
            return;
        }
        Context context2 = this.f8096i;
        dd.c cVar = new dd.c(new Handler());
        cVar.f8594b = context2;
        this.f8102u = cVar;
        getContentResolver().registerContentObserver(Settings.Secure.getUriFor("ota_enable_config_custom"), true, this.f8102u);
        ic.f.f9938f.f9929e.registerOnSharedPreferenceChangeListener(this.I);
        Context context3 = this.f8096i;
        int iE = ic.f.f9938f.e(-1, "update_state");
        l.c("OTAService", "updateLastUnexpectedState lastState = " + iE + " ,netWorkType = " + n8.i.b(this.f8096i));
        ArrayList arrayList = dd.a.f8590a;
        boolean zH1 = n8.g.h1();
        boolean zC = ic.f.f9938f.c("have_manually_download", false);
        if (n8.g.n() && iE != 17 && iE != 13) {
            l.c("OTAService", "unexpected update.clear ota data");
            n8.g.j(this.f8096i);
            n8.g.D(context3);
            n8.g.z(this.f8096i, true);
            dd.a.o();
            return;
        }
        if ((iE == 34 || iE == 11) && ec.g.r()) {
            l.c("OTAService", "VAB streaming update change state to downloading");
            ic.f.f9938f.r(2, "update_state");
            iE = 2;
        }
        if (iE == -1 || iE == 0) {
            ec.g.f(context3, true);
        } else if (iE == 2) {
            ic.f.f9938f.r(5, "update_state");
            ic.f.f9938f.r(-6, "reason");
            ic.f.f9938f.p("status_verify_ota_package", false);
            if (ec.g.r()) {
                new Thread(new a2.k(this, 27)).start();
                int i9 = this.x.d;
                dc.a.m(i9, "UpdateEngine State = ", "OTAService");
                PackageListInfo packageListInfoO = ic.b.f9933g.o();
                if (packageListInfoO != null) {
                    if (i9 == 3) {
                        packageListInfoO.f7950j.set(0, Long.valueOf((long) (this.x.f8740e * ((Long) packageListInfoO.d.get(0)).longValue())));
                    } else if (i9 == 5) {
                        Long l4 = (Long) packageListInfoO.d.get(0);
                        l4.getClass();
                        packageListInfoO.f7950j.set(0, l4);
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("md5", (String) packageListInfoO.f7945e.get(0));
                    contentValues.put("downloaded_size", (Long) packageListInfoO.f7950j.get(0));
                    ic.b.f9933g.p(contentValues, false);
                }
            }
            if (!zH1 && zC) {
                hd.g.j(this.f8096i).y();
            }
        } else if (iE == 11) {
            if (ic.f.f9938f.c("is_local_update", false)) {
                ic.f.f9938f.r(7, "update_state");
                if (!ec.g.q() && !dd.a.c()) {
                    l.g("OTAService", "can not retry");
                    this.c.sendEmptyMessage(7003);
                } else if (!zH1 && zC) {
                    hd.g.j(this.f8096i).y();
                }
            } else if (ec.g.m()) {
                this.c.sendEmptyMessage(7003);
            }
        } else if (iE == 14) {
            this.c.sendEmptyMessage(7003);
        } else if (iE == 18) {
            l.c("OTAService", "In the failed upgrade state, we must first clear the data!");
            n8.g.j(this.f8096i);
            n8.g.D(context3);
            n8.g.z(this.f8096i, true);
            dd.a.o();
        } else if (iE == 31) {
            this.c.sendEmptyMessage(7003);
        } else if (iE == 34 || iE == 8 || iE == 9) {
            if (ic.f.f9938f.c("is_local_update", false)) {
                ic.f.f9938f.r(7, "update_state");
                if (!ec.g.q()) {
                    if (!zH1) {
                        hd.g.j(this.f8096i).y();
                    }
                } else if (!zH1) {
                    hd.g.j(this.f8096i).y();
                }
            } else if (ec.g.m()) {
                this.c.sendEmptyMessage(7003);
            }
        }
        Context context4 = this.f8096i;
        ArrayList arrayList2 = ec.g.f8747a;
        int iE2 = ic.f.f9938f.e(-1, "update_state");
        if (!ec.g.r()) {
            if (ec.b.d.contains(Integer.valueOf(iE2))) {
                return;
            }
            ec.g.g(context4, ec.a.d);
        } else {
            if (!ec.b.c.contains(Integer.valueOf(iE2))) {
                ec.g.g(context4, ec.a.c);
            }
            if (ec.b.d.contains(Integer.valueOf(iE2))) {
                return;
            }
            ec.g.g(context4, Arrays.asList(160));
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        l.i("OTAService", "onDestroy");
        ic.f.f9938f.f9929e.unregisterOnSharedPreferenceChangeListener(this.I);
        ExecutorService executorService = this.f8097j;
        if (executorService != null) {
            executorService.shutdown();
        }
        jc.d dVar = this.f8092e;
        dVar.f10418b = null;
        dVar.f10419e.release();
        dVar.f10423i = null;
        if (this.f8093f) {
            this.f8093f = false;
            dd.a.n0(this.f8096i);
        }
        if (hd.b.f9632j && this.f8102u != null) {
            getContentResolver().unregisterContentObserver(this.f8102u);
        }
        this.B = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        if (intent == null) {
            return 2;
        }
        String action = intent.getAction();
        l.g("OTAService", "ota onStartCommand action=" + action);
        if (dd.a.M(this.f8096i)) {
            n8.g.z(this.f8096i, true);
            IStatusObserver iStatusObserver = this.f8098p;
            if (iStatusObserver != null) {
                try {
                    iStatusObserver.hasUpdate(0);
                } catch (RemoteException e3) {
                    e3.printStackTrace();
                }
            } else {
                l.c("OTAService", "mUiObserver is empty");
            }
            return 2;
        }
        if (TextUtils.isEmpty(action)) {
            return 2;
        }
        action.getClass();
        switch (action) {
            case "oplus.intent.action.OTA_PAUSE_DOWNLOAD":
                l.c("OTAService", "ACTION_OTA_PAUSE_DOWNLOAD");
                ic.f.f9938f.r(4, "update_state");
                this.f8092e.h(false);
                IStatusObserver iStatusObserver2 = this.f8098p;
                if (iStatusObserver2 != null) {
                    try {
                        iStatusObserver2.notifyStateChange(4);
                    } catch (RemoteException e10) {
                        l.d("OTAService", "notifyStateChange error: " + e10.getMessage());
                    }
                    break;
                }
                return 2;
            case "oplus.intent.action.OTA_CLEAR_DATA_QUERY_AGAIN":
                this.c.sendEmptyMessage(7003);
                return 2;
            case "oplus.intent.action.OTA_REPORT_PUSH_RESULT":
                Message messageObtainMessage = this.c.obtainMessage(11002);
                messageObtainMessage.setData(intent.getExtras());
                this.c.sendMessage(messageObtainMessage);
                return 2;
            case "oplus.intent.action.OTA_LIVE_NOTIFICATION_CLEAR_DATA_QUERY_AGAIN":
                l.c("OTAService", "  OTA_LIVE_NOTIFICATION_CLEAR_DATA_QUERY_AGAIN");
                IStatusObserver iStatusObserver3 = this.f8098p;
                if (iStatusObserver3 != null) {
                    try {
                        iStatusObserver3.clearIntentAndShowLoading();
                    } catch (RemoteException e11) {
                        l.d("OTAService", "clearIntentAndShowLoading error: " + e11.getMessage());
                    }
                    break;
                }
                this.c.sendEmptyMessage(7003);
                return 2;
            case "oplus.intent.action.START_CHECK_RECRUIT_PROMOTE":
                this.c.sendEmptyMessage(11201);
                return 2;
            case "oplus.intent.action.OTA_REPORT_SHELF_RESULT":
                Message messageObtainMessage2 = this.c.obtainMessage(12004);
                messageObtainMessage2.setData(intent.getExtras());
                this.c.sendMessage(messageObtainMessage2);
                return 2;
            case "oplus.intent.action.DELETE_OTA_ITEM_BECAUSE_OF_APPOINTMENT":
            case "oplus.intent.action.OTA_DISABLE_SYSTEM_UPDATE":
                this.c.sendEmptyMessage(10007);
                return 2;
            case "oplus.intent.action.OTA_MANUAL_DOWNLOAD":
                l.c("OTAService", "ACTION_OTA_MANUAL_DOWNLOAD: start");
                H();
                return 2;
            case "oplus.intent.action.OTA_REPORT_DOWNLOAD_RESULT":
                Message messageObtainMessage3 = this.c.obtainMessage(10002);
                messageObtainMessage3.setData(intent.getExtras());
                this.c.sendMessage(messageObtainMessage3);
                return 2;
            case "oplus.intent.ota.PUSH_CHECK_NEW_VERSION_UPDATE":
                ic.i.f9941f.p("ota_push_action_flags", true);
                this.c.sendMessage(n8.g.y(this.c, DataTypeConstants.USER_ACTION, "push"));
                return 2;
            case "oplus.intent.action.OTA_KILL_SELF_WHEN_IDLE":
                this.c.sendEmptyMessageDelayed(10006, 120000L);
                return 2;
            case "oplus.intent.action.OTA_REBOOT_NOW":
                l.c("OTAService", "ACTION_OTA_REBOOT_NOW");
                try {
                    String str = (String) ic.f.f9938f.l("3,5,7,7,7", "upgrade_install_notify_time_interval");
                    int iE = ic.f.f9938f.e(0, "show_install_notify_count_dcs");
                    ArrayMap arrayMap = new ArrayMap();
                    arrayMap.put("notification_type", String.valueOf(2));
                    arrayMap.put("frequency", str);
                    arrayMap.put("notify_cur_index", String.valueOf(iE));
                    arrayMap.put("click_type", String.valueOf(4));
                    ed.a.o(this.f8096i, arrayMap);
                    if (n8.g.v(this.f8096i, "notification_install")) {
                        ic.f.f9938f.u("notification_install", "install_entry");
                        ed.a.I(this.f8096i, "27", "notyfy_button");
                        M();
                    }
                    break;
                } catch (Exception e12) {
                    l.e("OTAService", "handleManualInstallFromNotification: error", e12);
                }
                return 2;
            case "oplus.intent.action.UPDATE_FINISH_REFRESH_UI":
                this.c.sendEmptyMessage(10011);
                return 2;
            case "oplus.intent.action.OTA_CHECK_QUESTIONNAIRE_ENABLED":
                if (dd.a.d(this.f8096i)) {
                    l.c("OTAService", "sendCheckOtaQuestionnaireMessage");
                    this.c.sendMessage(this.c.obtainMessage(10008));
                }
                return 2;
            case "oplus.intent.action.OTA_DOWNLOAD_RETRY":
                l.c("OTAService", "ACTION_OTA_DOWNLOAD_RETRY: start");
                ic.b.f9933g.p(null, true);
                ic.f.f9938f.r(1, "update_state");
                this.f8092e.a();
                if (n8.g.c0() || n8.g.v(this.f8096i, "notifyManualDownloadInstall")) {
                    L("notifyManualDownloadInstall");
                }
                H();
                return 2;
            case "com.oplus.ota.action.HANDLE_UPLOAD_MAINLINE_SESSION":
                Message messageObtain = Message.obtain();
                messageObtain.what = 10013;
                messageObtain.obj = intent;
                this.c.sendMessage(messageObtain);
                return 2;
            case "oplus.intent.action.OTA_TASTE_RECORD_FEEDBACK":
                String stringExtra = intent.getStringExtra("taste_record_event_id");
                String stringExtra2 = intent.getStringExtra("taste_record_recruit_id");
                Message messageObtainMessage4 = this.c.obtainMessage(13011);
                messageObtainMessage4.getData().putString("taste_record_event_id", stringExtra);
                messageObtainMessage4.getData().putString("taste_record_recruit_id", stringExtra2);
                this.c.sendMessage(messageObtainMessage4);
                return 2;
            case "oplus.intent.action.QUERY_RECRUIT_INFO":
                this.c.sendEmptyMessage(13001);
                return 2;
            case "oplus.intent.ota.CHECK_NEW_VERSION_UPDATE":
                this.c.sendMessage(n8.g.y(this.c, DataTypeConstants.USER_ACTION, intent.getStringExtra("query_update_mode")));
                return 2;
            case "oplus.intent.action.FLOW_CONTROL_CHECK":
                l.c("OTAService", "flowcontrol start flow control check");
                this.c.sendEmptyMessage(13008);
                return 2;
            case "oplus.intent.action.OTA_UPGRADE_CARD_DATA":
                ic.i.f9941f.p("need_send_upgrade_card", false);
                n8.g.w2(this.f8096i, 1, "FZTJ0004", 14);
                return 2;
            case "oplus.intent.action.OTA_AUTO_DOWNLOAD":
            case "oplus.intent.action.OTA_PUSH_AUTO_DOWNLOAD":
                if (n8.g.a1()) {
                    l.c("OTAService", "service out, never auto download");
                    return 2;
                }
                if (n8.g.h1()) {
                    l.c("OTAService", "Maintenance space can't download ");
                    return 2;
                }
                this.c.sendEmptyMessage(MspSdkCode.CODE_NO_NETWORK);
                return 2;
            case "oplus.intent.action.OTA_DELAY_AUTO_INSTALL":
                if (n8.g.a1()) {
                    l.c("OTAService", "service out, never auto install");
                    return 2;
                }
                if (n8.g.d1()) {
                    l.c("OTAService", "device is a game version, never auto install");
                    return 2;
                }
                if (n8.g.h1()) {
                    l.c("OTAService", "Maintenance space can't install ");
                    return 2;
                }
                this.c.sendEmptyMessage(6001);
                return 2;
            case "oplus.intent.action.OTA_REPORT_INSTALL_RESULT":
                Message messageObtainMessage5 = this.c.obtainMessage(10012);
                messageObtainMessage5.setData(intent.getExtras());
                this.c.sendMessage(messageObtainMessage5);
                return 2;
            case "oplus.intent.action.START_QUERY_DESCRIPTION":
                this.c.sendEmptyMessage(1002);
                return 2;
            default:
                return 2;
        }
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        if (ic.f.f9938f.e(-1, "update_state") < 1) {
            this.f8093f = true;
        }
        return super.onUnbind(intent);
    }
}
