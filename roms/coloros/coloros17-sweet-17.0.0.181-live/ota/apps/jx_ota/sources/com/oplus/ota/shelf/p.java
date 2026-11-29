package com.oplus.ota.shelf;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.text.TextUtils;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.service.IStatusObserver;
import com.oplus.ota.service.OTAService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile p f8162j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8164b;
    public PowerManager.WakeLock c;
    public final HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f8165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public IShelfCtrl f8167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f8168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f8169i;

    public p(Context context) {
        HandlerThread handlerThread = new HandlerThread("SotaUpdateManager", 10);
        this.f8163a = new Object();
        this.c = null;
        this.f8167g = null;
        this.f8168h = new h(this, 1);
        this.f8169i = new o(this);
        n8.l.c("SotaUpdateManager", "SotaUpdateManager");
        this.f8164b = context;
        this.d = new HashMap();
        handlerThread.start();
        this.f8165e = new n(this, handlerThread.getLooper());
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 14 */
    public static IBinder a(p pVar) {
        return null;
    }

    public static void b(p pVar) {
        pVar.m();
        int iE = ic.f.f9938f.e(-1, "update_state");
        int iE2 = ic.f.f9938f.e(-3002, "sota_abandon_reason");
        n8.l.c("SotaUpdateManager", "handleError, state = " + iE + " abandonReason = " + iE2);
        if (9 == iE || 8 == iE) {
            n8.l.c("SotaUpdateManager", "sota pre install error");
            pVar.f8165e.removeMessages(12008);
            pVar.j(-2001);
        } else if (-3001 == iE2) {
            n8.l.c("SotaUpdateManager", "sota install error");
            pVar.h(-3001);
        } else if (1 == iE) {
            n8.l.c("SotaUpdateManager", "abandon fail,but there has new version");
        } else {
            n8.l.c("SotaUpdateManager", "sota filter error");
            pVar.f8165e.obtainMessage(12012).sendToTarget();
        }
    }

    public static void c(p pVar, Bundle bundle, int i9) {
        pVar.getClass();
        n8.l.c("SotaUpdateManager", "performApexInstallProgress");
        if (bundle == null) {
            n8.l.c("SotaUpdateManager", "performUpdatePreInstallProgress,bundle is null");
            pVar.g(206);
            return;
        }
        ArrayList<ShelfInfo> parcelableArrayList = bundle.getParcelableArrayList("apexList");
        if (i9 == 1) {
            n8.l.g("SotaUpdateManager", "ShelfConstants.CALL_RESULT.SUCCESS");
            pVar.m();
            g.w(pVar.f8164b);
            pVar.f8165e.removeMessages(12030);
            if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                n8.l.d("SotaUpdateManager", "ShelfConstants.CALL_RESULT.SUCCESS shelfApexInfoList is empty");
                pVar.g(204);
                return;
            } else {
                n8.l.g("SotaUpdateManager", "ShelfConstants.CALL_RESULT.SUCCESS shelfApexInfoList is not empty, so save it");
                ic.f.f9938f.u(new com.google.gson.b().j(parcelableArrayList), "sota_apex_install_result_form_sau");
                pVar.g(101);
                return;
            }
        }
        if (i9 != 2) {
            pVar.g(205);
            return;
        }
        n8.l.g("SotaUpdateManager", "ShelfConstants.CALL_RESULT.PROCESS");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            n8.l.d("SotaUpdateManager", "ShelfConstants.CALL_RESULT.PROCESS shelfApexInfoList is empty, return");
            return;
        }
        n8.l.g("SotaUpdateManager", "ShelfConstants.CALL_RESULT.PROCESS shelfApexInfoList is not empty, so save it");
        ic.f.f9938f.u(new com.google.gson.b().j(parcelableArrayList), "sota_apex_install_result_form_sau");
        int i10 = 0;
        for (ShelfInfo shelfInfo : parcelableArrayList) {
            n8.l.c("SotaUpdateManager", "ShelfConstants.CALL_RESULT.PROCESS returned apexInfo : " + shelfInfo);
            if (shelfInfo.f8135g != -1000) {
                i10++;
            }
        }
        float size = i10 / parcelableArrayList.size();
        StringBuilder sbR = androidx.view.e.r(i10, "current = ", " ,shelfApexInfoList.size() = ");
        sbR.append(parcelableArrayList.size());
        sbR.append(" ,percent = ");
        sbR.append(size);
        n8.l.c("SotaUpdateManager", sbR.toString());
    }

    public final void d(ArrayList arrayList, int i9, com.oplus.ota.service.h hVar) {
        dc.a.m(i9, "abandonSessionInstall, reason = ", "SotaUpdateManager");
        if (this.c == null) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8164b.getSystemService("power")).newWakeLock(1, "ota:SotaUpdateManager");
            this.c = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire(3600000L);
        }
        ic.f.f9938f.r(i9, "sota_abandon_reason");
        f("abandonStageApp", hVar);
        Message messageObtainMessage = this.f8165e.obtainMessage();
        messageObtainMessage.what = 12013;
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("appList", arrayList);
        messageObtainMessage.obj = bundle;
        messageObtainMessage.arg2 = i9;
        this.f8165e.sendMessage(messageObtainMessage);
    }

    public final ArrayList e(ArrayList arrayList) {
        PackageListInfo packageListInfoO = ic.b.f9933g.o();
        ArrayList arrayList2 = new ArrayList();
        String strI = ic.f.f9938f.i("shelf_multi_install_list");
        if (packageListInfoO != null && packageListInfoO.f7943a.size() != 0) {
            for (int i9 = 0; i9 < packageListInfoO.f7943a.size(); i9++) {
                String str = (String) packageListInfoO.f7943a.get(i9);
                int iIntValue = ((Integer) packageListInfoO.B.get(i9)).intValue();
                String str2 = (String) packageListInfoO.C.get(i9);
                int iIntValue2 = ((Integer) packageListInfoO.c.get(i9)).intValue();
                if (TextUtils.isEmpty(str)) {
                    n8.l.c("SotaUpdateManager", "packageName not valid!");
                } else if (30 == iIntValue2 || 31 == iIntValue2) {
                    String strH = g.h(this.f8164b, str);
                    if (TextUtils.isEmpty(strH)) {
                        n8.l.c("SotaUpdateManager", "sota package is invalid");
                    } else if (strH.startsWith("/data") && !strI.contains(str)) {
                        n8.l.c("SotaUpdateManager", str + " is data app,need pms install by scan");
                        c cVar = new c();
                        cVar.f8140a = str;
                        cVar.f8141b = "scan";
                        if (iIntValue == -1 || iIntValue == 0) {
                            iIntValue = 0;
                        }
                        cVar.d = iIntValue;
                        cVar.f8142e = str2;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hd.e.k());
                        sb2.append("/");
                        sb2.append(str);
                        sb2.append("_");
                        cVar.c = androidx.view.e.p(sb2, (String) packageListInfoO.f7944b.get(i9), ".apk");
                        arrayList2.add(cVar);
                    }
                } else {
                    n8.l.c("SotaUpdateManager", "not app type!");
                }
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayListK = g.k();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ShelfInfo shelfInfo = (ShelfInfo) it.next();
                n8.l.c("SotaUpdateManager", "returned appInfo : " + shelfInfo);
                if (!arrayList2.toString().contains(shelfInfo.f8131a)) {
                    Iterator it2 = arrayListK.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            c cVar2 = new c();
                            cVar2.f8140a = shelfInfo.f8131a;
                            cVar2.f8141b = "session";
                            cVar2.d = shelfInfo.f8135g;
                            cVar2.f8142e = "";
                            cVar2.c = "";
                            arrayList2.add(cVar2);
                            break;
                        }
                        String str3 = (String) it2.next();
                        if (str3.contains(shelfInfo.f8131a)) {
                            c cVar3 = new c();
                            cVar3.f8140a = str3;
                            cVar3.f8141b = "session";
                            cVar3.d = shelfInfo.f8135g;
                            cVar3.f8142e = "";
                            cVar3.c = "";
                            arrayList2.add(cVar3);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList2;
    }

    public final void f(String str, com.oplus.ota.service.h hVar) {
        synchronized (this.f8169i) {
            if (hVar != null) {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        n8.l.c("SotaUpdateManager", "registerSotaUpdateStateListener");
                        this.d.put(str, hVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void g(int i9) {
        Message messageObtainMessage = this.f8165e.obtainMessage(12030);
        synchronized (messageObtainMessage) {
            messageObtainMessage.arg2 = i9;
            this.f8165e.sendMessage(messageObtainMessage);
        }
    }

    public final void h(int i9) {
        n8.l.c("SotaUpdateManager", "sotaAbandonFinished");
        m();
        com.oplus.ota.service.h hVar = (com.oplus.ota.service.h) this.d.get("abandonStageApp");
        if (hVar != null) {
            dc.a.m(i9, "onAbandonFinished, reason = ", "OTAService");
            OTAService oTAService = hVar.f8115a;
            oTAService.f8105y.removeStageProtectInfo(oTAService.f8096i.getPackageName());
            oTAService.C.l("abandonStageApp", oTAService.L);
            oTAService.c.removeMessages(12014);
            if (i9 == -3001) {
                oTAService.c.obtainMessage(12014).sendToTarget();
            }
        }
    }

    public final void i(ArrayList arrayList, int i9) {
        n8.l.c("SotaUpdateManager", "sotaFilterFinished");
        m();
        com.oplus.ota.service.h hVar = (com.oplus.ota.service.h) this.d.get("filterAppList");
        if (hVar != null) {
            OTAService oTAService = hVar.f8115a;
            oTAService.B = false;
            oTAService.f8105y.removeStageProtectInfo(oTAService.f8096i.getPackageName());
            oTAService.C.l("filterAppList", oTAService.L);
            Message messageObtainMessage = oTAService.c.obtainMessage();
            messageObtainMessage.what = 12002;
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("appList", arrayList);
            messageObtainMessage.obj = bundle;
            messageObtainMessage.arg1 = i9;
            messageObtainMessage.arg2 = 201;
            oTAService.c.sendMessage(messageObtainMessage);
        }
    }

    public final void j(int i9) {
        n8.l.c("SotaUpdateManager", "sotaUpdateError");
        m();
        com.oplus.ota.service.h hVar = (com.oplus.ota.service.h) this.d.get("installStageAppList");
        if (hVar != null) {
            n8.l.d("OTAService", "sotaUpdateError ,errorCode = " + i9);
            OTAService oTAService = hVar.f8115a;
            oTAService.C.l("installStageAppList", oTAService.L);
            OTAService oTAService2 = hVar.f8115a;
            oTAService2.f8105y.removeStageProtectInfo(oTAService2.f8096i.getPackageName());
            g.y("none");
            ic.f.f9938f.r(i9, "sota_update_error_code");
            dd.a.a();
            ic.f.f9938f.r(10, "update_state");
            if (i9 == -2004 || i9 == -2000) {
                dd.a.m0();
            }
            if (dd.a.c()) {
                n8.l.c("OTAService", "auto retry install");
                OTAService.z(hVar.f8115a);
                return;
            }
            n8.g.p2(hVar.f8115a.f8096i, false);
            n8.l.c("OTAService", "retry times run out, notify user");
            IStatusObserver iStatusObserver = hVar.f8115a.f8098p;
            if (iStatusObserver != null) {
                try {
                    iStatusObserver.abUpdateError(i9);
                } catch (RemoteException unused) {
                    n8.l.d("OTAService", "onSotaUpdateError RemoteException error");
                }
            }
            ed.a.t(i9, hVar.f8115a.f8096i);
            if (ic.f.f9938f.c("have_manually_download", false)) {
                hd.g.j(hVar.f8115a.f8096i).n();
            }
        }
    }

    public final void k(com.oplus.ota.service.h hVar) {
        n8.l.c("SotaUpdateManager", "startFilterSotaApp");
        if (this.c == null) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8164b.getSystemService("power")).newWakeLock(1, "ota:SotaUpdateManager");
            this.c = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire(3600000L);
        }
        f("filterAppList", hVar);
        n nVar = this.f8165e;
        Message messageObtainMessage = nVar.obtainMessage();
        messageObtainMessage.what = 12011;
        nVar.sendMessage(messageObtainMessage);
    }

    public final void l(String str, com.oplus.ota.service.h hVar) {
        synchronized (this.f8169i) {
            if (hVar != null) {
                try {
                    if (this.d.containsKey(str)) {
                        n8.l.c("SotaUpdateManager", "unRegisterUpdateStateListener");
                        this.d.remove(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void m() {
        n8.l.c("SotaUpdateManager", "unbindShelfService");
        this.f8167g = null;
        h hVar = this.f8168h;
        Context context = this.f8164b;
        com.oplus.ota.service.a aVarA = com.oplus.ota.service.a.a(hVar);
        if (aVarA != null) {
            context.unbindService(aVarA);
        }
        if (this.c != null) {
            try {
                n8.l.c("SotaUpdateManager", "releaseWakeLock");
                this.c.release();
                this.c = null;
            } catch (Exception e3) {
                n8.l.c("SotaUpdateManager", "releaseWakeLock Exception " + e3.getMessage());
            }
        }
    }
}
