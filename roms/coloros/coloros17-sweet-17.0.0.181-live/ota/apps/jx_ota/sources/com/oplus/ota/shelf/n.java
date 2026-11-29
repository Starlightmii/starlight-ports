package com.oplus.ota.shelf;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.core.content.FileProvider;
import com.oplus.drs.statistics.OplusTrack;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.service.IStatusObserver;
import com.oplus.ota.service.OTAService;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f8160a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Looper looper) {
        super(looper);
        this.f8160a = pVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String str;
        String str2;
        ArrayList arrayList;
        String str3;
        super.handleMessage(message);
        int i9 = message.what;
        String str4 = "_";
        String str5 = "/data/sota_package/.app/";
        String str6 = "SotaUpdateManager";
        if (i9 == 12007) {
            String str7 = "_";
            String str8 = "/data/sota_package/.app/";
            n8.l.c("SotaUpdateManager", "MSG_OTA_SOTA_PRE_INSTALL");
            ArrayList parcelableArrayList = ((Bundle) message.obj).getParcelableArrayList("appList");
            if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                this.f8160a.f8165e.obtainMessage(12015).sendToTarget();
                return;
            }
            p pVar = this.f8160a;
            if (pVar.f8167g == null) {
                pVar.f8167g = IShelfCtrl.Stub.asInterface(p.a(pVar));
            }
            Context context = this.f8160a.f8164b;
            n8.l.c("ShelfOtaUtils", "getSotaSessionInfo");
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (!parcelableArrayList.isEmpty()) {
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    ShelfInfo shelfInfo = (ShelfInfo) it.next();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(shelfInfo.f8131a);
                    String str9 = str7;
                    sb2.append(str9);
                    Iterator it2 = it;
                    String str10 = str8;
                    File file = new File(androidx.view.e.D(str10, dc.a.h(sb2, shelfInfo.f8132b, ".apk")));
                    if (file.exists()) {
                        Uri uriB = FileProvider.b(context, "com.oplus.ota.fileprovider", file);
                        context.grantUriPermission("com.oplus.sau", uriB, 65);
                        shelfInfo.f8133e = uriB.toString();
                        arrayList2.add(shelfInfo);
                        n8.l.c("ShelfOtaUtils", "uri == " + uriB.toString());
                    } else {
                        n8.l.c("ShelfOtaUtils", shelfInfo.f8131a + ",apk file not found,install skip!!!");
                    }
                    it = it2;
                    str7 = str9;
                    str8 = str10;
                }
            }
            if (arrayList2.isEmpty()) {
                this.f8160a.j(-2004);
                return;
            }
            ArrayList<String> arrayListK = g.k();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("appList", arrayList2);
            bundle.putStringArrayList("installGroup", arrayListK);
            Request request = new Request();
            request.f8128b = bundle;
            request.f8127a = "installStageAppList";
            if (this.f8160a.f8167g == null) {
                n8.l.d("SotaUpdateManager", "mShelfService is null, pre-install failed!");
                this.f8160a.j(-2003);
                return;
            }
            try {
                ic.f.f9938f.r(9, "update_state");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("install request.bundle = ");
                sb3.append(request.f8128b);
                sb3.append(",install methodName = ");
                sb3.append(request.f8127a);
                sb3.append(",installService = null ?");
                sb3.append(this.f8160a.f8167g == null);
                n8.l.c("SotaUpdateManager", sb3.toString());
                g.y(AcTraceConstant.EVENT_START);
                p pVar2 = this.f8160a;
                pVar2.f8167g.call(request, pVar2.f8169i);
                this.f8160a.f8165e.sendEmptyMessageDelayed(12008, 180000L);
                return;
            } catch (Exception e3) {
                e3.printStackTrace();
                n8.l.c("SotaUpdateManager", "sota pre-install failed");
                this.f8160a.j(-2003);
                return;
            }
        }
        if (i9 == 12008) {
            n8.l.c("SotaUpdateManager", "MSG_SOTA_PRE_INSTALL_TIMEOUT");
            this.f8160a.j(-2002);
            return;
        }
        String str11 = "ShelfOtaUtils";
        if (i9 == 12015) {
            n8.l.c("SotaUpdateManager", "MSG_SOTA_PRE_INSTALL_PROGRESS");
            p pVar3 = this.f8160a;
            pVar3.f8166f += 0.25f;
            com.oplus.ota.service.h hVar = (com.oplus.ota.service.h) pVar3.d.get("installStageAppList");
            if (hVar == null) {
                return;
            }
            hVar.a(this.f8160a.f8166f);
            p pVar4 = this.f8160a;
            if (pVar4.f8166f < 1.0f) {
                this.f8160a.f8165e.sendMessageDelayed(pVar4.f8165e.obtainMessage(12015), 500L);
                return;
            }
            pVar4.f8166f = 0.0f;
            pVar4.f8165e.removeMessages(12015);
            this.f8160a.f8165e.sendMessageDelayed(this.f8160a.f8165e.obtainMessage(12016), 500L);
            return;
        }
        if (i9 == 12016) {
            n8.l.c("SotaUpdateManager", "MSG_SOTA_PRE_INSTALL_FINALIZING");
            p pVar5 = this.f8160a;
            pVar5.f8166f += 0.25f;
            com.oplus.ota.service.h hVar2 = (com.oplus.ota.service.h) pVar5.d.get("installStageAppList");
            if (hVar2 == null) {
                return;
            }
            hVar2.b(this.f8160a.f8166f);
            p pVar6 = this.f8160a;
            if (pVar6.f8166f < 1.0f) {
                this.f8160a.f8165e.sendMessageDelayed(pVar6.f8165e.obtainMessage(12016), 500L);
                return;
            }
            n8.l.c("OTAService", "SotaUpdateSuccess");
            int iC = dd.a.C();
            dc.a.m(iC, "need thermal delay reboot, delay time:", "OTAService");
            for (int i10 = 1; i10 <= iC; i10++) {
                try {
                    Thread.sleep(1000L);
                    hVar2.b((float) (((((double) i10) * 1.0d) / ((double) iC)) + 1.0d));
                } catch (InterruptedException unused) {
                    n8.l.d("OTAService", "thread interrupt exception, skip delay");
                }
            }
            OTAService oTAService = hVar2.f8115a;
            oTAService.C.l("installStageAppList", oTAService.L);
            long jCurrentTimeMillis = (System.currentTimeMillis() - hVar2.f8115a.f8106z) / 1000;
            r rVarQ = s.q(false);
            Context context2 = hVar2.f8115a.f8096i;
            String string = n8.g.x0((JSONArray) rVarQ.f8187b).toString();
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("total_time", String.valueOf(jCurrentTimeMillis));
            arrayMap.put("update_result", string);
            arrayMap.put("upgrade_type", String.valueOf(1));
            ed.a.d(arrayMap, "report sota payload success: ");
            OplusTrack.getInstance("2002").onCommon(context2, "ota_report", "payload_success", arrayMap);
            OTAService oTAService2 = hVar2.f8115a;
            oTAService2.f8105y.removeStageProtectInfo(oTAService2.f8096i.getPackageName());
            ic.f.f9938f.n("sota_finalizing_progress_float", 100.0f);
            n8.g.p2(hVar2.f8115a.f8096i, false);
            dd.a.o();
            n8.g.g2(Boolean.TRUE, hVar2.f8115a.f8096i);
            hd.g.j(hVar2.f8115a.f8096i).b();
            ic.f.f9938f.r(12, "update_state");
            new ic.h(hVar2.f8115a.f8096i, 1).u("ota", "ota_update_type");
            if (dd.a.e(hVar2.f8115a.f8096i)) {
                ic.f.f9938f.u("at_night_install_entry", "install_entry");
                dd.a.l0(hVar2.f8115a.f8096i, "at_night_install_entry");
            }
            hVar2.f8115a.D();
            IStatusObserver iStatusObserver = hVar2.f8115a.f8098p;
            if (iStatusObserver != null) {
                try {
                    iStatusObserver.abUpdateSuccess();
                } catch (RemoteException unused2) {
                    n8.l.d("OTAService", "onSotaUpdateSuccess RemoteException error");
                }
            }
            this.f8160a.f8165e.removeMessages(12016);
            return;
        }
        switch (i9) {
            case 12011:
                n8.l.c("SotaUpdateManager", "MSG_SOTA_FILTERING");
                int i11 = message.arg1;
                if (i11 > 2) {
                    n8.l.c("SotaUpdateManager", "sota filter failed");
                    this.f8160a.f8165e.obtainMessage(12012).sendToTarget();
                } else {
                    p pVar7 = this.f8160a;
                    if (pVar7.f8167g == null) {
                        pVar7.f8167g = IShelfCtrl.Stub.asInterface(p.a(pVar7));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    String str12 = (String) ic.f.f9938f.l("", "new_shelf_apk_list_array");
                    if (!TextUtils.isEmpty(str12)) {
                        try {
                            JSONArray jSONArray = new JSONArray(str12);
                            if (jSONArray.length() != 0) {
                                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i12);
                                    if (jSONObjectOptJSONObject != null) {
                                        ShelfInfo shelfInfo2 = new ShelfInfo();
                                        String strOptString = jSONObjectOptJSONObject.optString("moduleName");
                                        int iOptInt = jSONObjectOptJSONObject.optInt("moduleVersion");
                                        shelfInfo2.f8131a = strOptString;
                                        shelfInfo2.f8132b = iOptInt;
                                        arrayList3.add(shelfInfo2);
                                    }
                                }
                            }
                        } catch (JSONException e10) {
                            n8.l.e(str11, "parse firstAppInfo got ex", e10);
                        }
                        Iterator<? extends Parcelable> it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            ShelfInfo shelfInfo3 = (ShelfInfo) it3.next();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(shelfInfo3.f8131a);
                            sb4.append(",");
                            dc.a.r(sb4, shelfInfo3.f8132b, str11);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        n8.l.c("SotaUpdateManager", "first stage shelfInfoList is null, no update");
                        this.f8160a.f8165e.obtainMessage(12012).sendToTarget();
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("appList", arrayList3);
                        Request request2 = new Request();
                        request2.f8128b = bundle2;
                        request2.f8127a = "filterAppList";
                        if (this.f8160a.f8167g != null) {
                            try {
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("filter request.bundle = ");
                                sb5.append(request2.f8128b);
                                sb5.append(",filter methodName = ");
                                sb5.append(request2.f8127a);
                                sb5.append(",filterService = null ?");
                                sb5.append(this.f8160a.f8167g == null);
                                n8.l.c("SotaUpdateManager", sb5.toString());
                                p pVar8 = this.f8160a;
                                pVar8.f8167g.call(request2, pVar8.f8169i);
                                long jG = ic.i.f9941f.g("key_ota_shelf_filter_time_out", 10000L);
                                n8.l.c("SotaUpdateManager", "LOAD_TIME_OUT = " + jG);
                                this.f8160a.f8165e.sendEmptyMessageDelayed(12012, jG);
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                n8.l.c("SotaUpdateManager", "sota filter failed");
                                this.f8160a.f8165e.obtainMessage(12012).sendToTarget();
                            }
                        }
                        this.f8160a.f8165e.obtainMessage(12011, i11 + 1, 0).sendToTarget();
                    }
                }
                break;
            case 12012:
                n8.l.c("SotaUpdateManager", "MSG_SOTA_FILTER_FAILED");
                this.f8160a.i(null, 101);
                break;
            case 12013:
                n8.l.c("SotaUpdateManager", "MSG_SOTA_ABANDON_SESSION_INSTALL");
                p pVar9 = this.f8160a;
                if (pVar9.f8167g == null) {
                    pVar9.f8167g = IShelfCtrl.Stub.asInterface(p.a(pVar9));
                }
                ArrayList<String> stringArrayList = ((Bundle) message.obj).getStringArrayList("appList");
                Bundle bundle3 = new Bundle();
                bundle3.putStringArrayList("pkgList", stringArrayList);
                Request request3 = new Request();
                request3.f8128b = bundle3;
                request3.f8127a = "abandonStageApp";
                if (this.f8160a.f8167g == null) {
                    n8.l.d("SotaUpdateManager", "mShelfService is null, sota abandon session failed");
                    this.f8160a.h(message.arg2);
                } else {
                    try {
                        StringBuilder sb6 = new StringBuilder("abandon request.bundle = ");
                        sb6.append(request3.f8128b);
                        sb6.append(",abandon methodName = ");
                        sb6.append(request3.f8127a);
                        sb6.append(",abandonService = null ?");
                        sb6.append(this.f8160a.f8167g == null);
                        n8.l.c("SotaUpdateManager", sb6.toString());
                        p pVar10 = this.f8160a;
                        pVar10.f8167g.call(request3, pVar10.f8169i);
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        n8.l.c("SotaUpdateManager", "sota abandon session failed");
                        this.f8160a.h(message.arg2);
                        return;
                    }
                }
                break;
            default:
                switch (i9) {
                    case 12028:
                        n8.l.c("SotaUpdateManager", "MSG_SOTA_START_APEX_INSTALL");
                        p pVar11 = this.f8160a;
                        if (pVar11.f8167g == null) {
                            pVar11.f8167g = IShelfCtrl.Stub.asInterface(p.a(pVar11));
                        }
                        Context context3 = this.f8160a.f8164b;
                        ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                        PackageListInfo packageListInfoD = ic.b.f9933g.d();
                        if (packageListInfoD == null || (arrayList = packageListInfoD.f7943a) == null || arrayList.isEmpty()) {
                            str = "SotaUpdateManager";
                            n8.l.c(str11, "getSotaApexInstallList: no apex packages found or packageListInfo is null");
                        } else {
                            int i13 = 0;
                            while (i13 < packageListInfoD.f7943a.size()) {
                                ShelfInfo shelfInfo4 = new ShelfInfo();
                                String str13 = str6;
                                shelfInfo4.f8131a = (String) packageListInfoD.f7943a.get(i13);
                                shelfInfo4.f8132b = Integer.parseInt((String) packageListInfoD.f7944b.get(i13));
                                PackageListInfo packageListInfo = packageListInfoD;
                                StringBuilder sb7 = new StringBuilder(str5);
                                String str14 = str5;
                                sb7.append(shelfInfo4.f8131a);
                                sb7.append(str4);
                                String str15 = str4;
                                File file2 = new File(dc.a.h(sb7, shelfInfo4.f8132b, ".apex"));
                                if (file2.exists()) {
                                    Uri uriB2 = FileProvider.b(context3, "com.oplus.ota.fileprovider", file2);
                                    context3.grantUriPermission("com.oplus.sau", uriB2, 65);
                                    shelfInfo4.f8133e = uriB2.toString();
                                    str3 = str11;
                                    n8.l.c(str3, "uri == " + uriB2.toString());
                                } else {
                                    str3 = str11;
                                    n8.l.c(str3, shelfInfo4.f8131a + ",apex file not found,install skip!!!");
                                }
                                n8.l.g(str3, "getSotaApexInstallList and the info.packageName is: " + shelfInfo4.f8131a + " and the info.versionCode is: " + shelfInfo4.f8132b + " and the info.path is: " + shelfInfo4.f8133e);
                                arrayList4.add(shelfInfo4);
                                i13++;
                                packageListInfoD = packageListInfo;
                                str11 = str3;
                                str5 = str14;
                                str6 = str13;
                                str4 = str15;
                            }
                            str = str6;
                        }
                        Bundle bundle4 = new Bundle();
                        bundle4.putParcelableArrayList("apexList", arrayList4);
                        Request request4 = new Request();
                        request4.f8128b = bundle4;
                        request4.f8127a = "installStageApexList";
                        ic.f.f9938f.s("sota_apex_install_start_time", System.currentTimeMillis());
                        if (this.f8160a.f8167g == null) {
                            n8.l.d(str, "mShelfService is null, so start apex install error");
                            Message messageObtainMessage = this.f8160a.f8165e.obtainMessage(12030);
                            messageObtainMessage.arg2 = 202;
                            this.f8160a.f8165e.sendMessage(messageObtainMessage);
                        } else {
                            try {
                                str2 = str;
                                try {
                                    n8.l.c(str2, "filter request.bundle = " + request4.f8128b + ",filter methodName = " + request4.f8127a);
                                    p pVar12 = this.f8160a;
                                    pVar12.f8167g.call(request4, pVar12.f8169i);
                                    long size = (((long) arrayList4.size()) * 2000) + 3000;
                                    n8.l.c(str2, "install apex set timeOut = " + size);
                                    Message messageObtainMessage2 = this.f8160a.f8165e.obtainMessage(12030);
                                    messageObtainMessage2.arg2 = 201;
                                    this.f8160a.f8165e.sendMessageDelayed(messageObtainMessage2, size);
                                } catch (Exception unused3) {
                                    n8.l.d(str2, "Exception so start apex install error");
                                    Message messageObtainMessage3 = this.f8160a.f8165e.obtainMessage(12030);
                                    messageObtainMessage3.arg2 = 203;
                                    this.f8160a.f8165e.sendMessage(messageObtainMessage3);
                                    return;
                                }
                            } catch (Exception unused4) {
                                str2 = str;
                            }
                        }
                        break;
                    case 12029:
                        n8.l.c("SotaUpdateManager", "MSG_SOTA_APEX_INSTALL_ABANDON");
                        break;
                    case 12030:
                        n8.l.c("SotaUpdateManager", "MSG_SOTA_APEX_INSTALL_FINISH");
                        com.oplus.ota.service.h hVar3 = (com.oplus.ota.service.h) this.f8160a.d.get("installStageApexList");
                        if (hVar3 != null) {
                            int i14 = message.arg2;
                            hVar3.f8115a.H = true;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - ic.f.f9938f.g("sota_apex_install_start_time", System.currentTimeMillis());
                            ic.f.f9938f.s("sota_apex_install_total_time", jCurrentTimeMillis2 > 0 ? jCurrentTimeMillis2 : 0L);
                            ic.f.f9938f.r(i14, "sota_apex_update_result_code");
                            n8.l.c("OTAService", "onSotaApexInstallComplete, errorCode = " + i14 + " and the installTotalTime is: " + jCurrentTimeMillis2);
                            PackageListInfo packageListInfoI = ic.b.f9933g.i();
                            if (packageListInfoI == null || packageListInfoI.f7943a.isEmpty() || hVar3.f8115a.G) {
                                n8.l.c("OTAService", "onSotaApexInstallComplete do not have rus or rus install finish, so go on");
                                hVar3.f8115a.O(6004, ic.f.f9938f.c("is_night_install", false));
                            } else {
                                n8.l.c("OTAService", "onSotaApexInstallComplete and have rus but not install complete, so do nothing");
                            }
                            break;
                        }
                        break;
                }
                break;
        }
    }
}
