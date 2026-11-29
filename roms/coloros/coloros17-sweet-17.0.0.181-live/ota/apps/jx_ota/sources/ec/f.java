package ec;

import android.net.Uri;
import android.os.IUpdateEngine;
import android.os.PowerManager;
import android.os.RecoverySystem;
import android.os.UpdateEngine;
import com.oplus.ota.OTAApplication;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile f f8737l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OTAApplication f8738a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f8742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public UpdateEngine f8743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f8744i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PowerManager.WakeLock f8739b = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f8745j = new byte[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f8746k = false;
    public final ArrayList c = new ArrayList();
    public int d = 0;

    public f() {
        if (g.m()) {
            this.f8743h = new UpdateEngine();
            this.f8744i = new d(this);
        }
        j();
    }

    public static /* synthetic */ void a(f fVar) {
        dc.a.r(new StringBuilder("update_engine linkToDeath. state:"), fVar.d, "ABUpdateManager");
        boolean zContains = g.f8747a.contains(Integer.valueOf(fVar.d));
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException e3) {
            l.d("ABUpdateManager", "sleep error:" + e3.toString());
        }
        fVar.f8743h = new UpdateEngine();
        fVar.f8746k = false;
        fVar.e();
        d dVar = fVar.f8744i;
        l.c("ABUpdateManager", "isABUpdateCallback:" + Objects.nonNull(dVar) + " isUpdateEngineWork:" + zContains);
        if (dVar != null && zContains) {
            fVar.d = 0;
            fVar.f8744i.a();
        }
        fVar.j();
    }

    public static f i() {
        if (f8737l == null) {
            synchronized (f.class) {
                try {
                    if (f8737l == null) {
                        f8737l = new f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f8737l;
    }

    public final void d(String str, long j2, long j3, String[] strArr) {
        try {
            boolean zY = g.y(strArr);
            ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
            arrayList.removeIf(new com.oplus.account.netrequest.intercepter.g(6));
            if (zY) {
                arrayList.add("SWITCH_SLOT_ON_REBOOT=1");
                ic.f.v().p("ab_update_should_auto_switch_slot", true);
            } else {
                arrayList.add("SWITCH_SLOT_ON_REBOOT=0");
                ic.f.v().p("ab_update_should_auto_switch_slot", false);
            }
            String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
            l.d("ABUpdateManager", "Finally input headers=" + Arrays.toString(strArr2));
            this.f8743h.applyPayload(str, j2, j3, strArr2);
        } catch (Exception e3) {
            q(-1010);
            e3.printStackTrace();
            dc.a.o(e3, new StringBuilder("UpdateEngine applyPayload exception "), "ABUpdateManager");
        }
    }

    public final void e() {
        if (g.m()) {
            new Thread(new c(this)).start();
            synchronized (this.f8745j) {
                try {
                    if (!this.f8746k) {
                        this.d = -118;
                        this.f8745j.wait(600L);
                    }
                } catch (InterruptedException e3) {
                    l.d("ABUpdateManager", "wait BindUpdateEngine InterruptedException" + e3);
                }
            }
        }
    }

    public final void f() {
        try {
            this.f8743h.cancel();
        } catch (Exception e3) {
            l.i("ABUpdateManager", "UpdateEngine cancel exception " + e3.getMessage());
        }
    }

    public final int g() {
        if (this.f8743h == null) {
            return 0;
        }
        try {
            return ((Integer) UpdateEngine.class.getDeclaredMethod("checkPayloadPremise", null).invoke(this.f8743h, null)).intValue();
        } catch (Exception e3) {
            dc.a.o(e3, new StringBuilder("pre-detection check failed:"), "ABUpdateManager");
            return 0;
        }
    }

    public final void h() {
        l.c("ABUpdateManager", "clearUpdateEngine mUpdateEngineState = " + this.d);
        f();
        try {
            this.f8743h.resetStatus();
            if (n8.g.B1()) {
                this.f8743h.resetShouldSwitchSlotOnReboot();
            }
            RecoverySystem.cancelScheduledUpdate(this.f8738a);
        } catch (Exception e3) {
            l.i("ABUpdateManager", "UpdateEngine resetStatus exception " + e3.getMessage());
        }
    }

    public final void j() {
        if (!g.m()) {
            l.c("ABUpdateManager", "not support VAB");
            return;
        }
        try {
            Field declaredField = UpdateEngine.class.getDeclaredField("mUpdateEngine");
            declaredField.setAccessible(true);
            ((IUpdateEngine) declaredField.get(this.f8743h)).asBinder().linkToDeath(new com.heytap.mspsdk.core.b(this, 1), 0);
        } catch (Exception e3) {
            l.d("ABUpdateManager", "linkToDeath has exception:" + e3.toString());
        }
    }

    public final void k(e eVar) {
        synchronized (this.f8744i) {
            if (eVar != null) {
                try {
                    if (!this.c.contains(eVar)) {
                        l.c("ABUpdateManager", "registerUpdateStateListener");
                        this.c.add(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void l() {
        if (this.f8739b != null) {
            try {
                l.c("ABUpdateManager", "releaseWakeLock");
                this.f8739b.release();
            } catch (Exception e3) {
                l.c("ABUpdateManager", "releaseWakeLock Exception " + e3.getMessage());
            }
        }
    }

    public final void m(String str, e eVar, String... strArr) {
        String str2;
        String str3;
        l.c("ABUpdateManager", "startPayload enter...");
        try {
            if (this.f8739b == null) {
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f8738a.getSystemService("power")).newWakeLock(536870913, "ota:ABUpdateManager");
                this.f8739b = wakeLockNewWakeLock;
                wakeLockNewWakeLock.acquire(3600000L);
            }
            l.c("ABUpdateManager", "mUpdateEngineState = " + this.d);
            f();
            if (this.d == 6) {
                l.d("ABUpdateManager", "mUpdateEngine.resetStatus()");
                this.f8743h.resetStatus();
            }
            try {
                k(eVar);
                File file = new File(str);
                if (!file.exists()) {
                    l.c("ABUpdateManager", "File does not exists:" + file);
                    q(-1001);
                    return;
                }
                HashMap mapT = g.t(g.k(file, "META-INF/com/android/metadata"));
                if (mapT == null) {
                    l.d("ABUpdateManager", "applyPayload META-INF/com/android/metadata not exist");
                    q(-1002);
                    return;
                }
                if (mapT.containsKey("ota-type") && ((String) mapT.get("ota-type")).equalsIgnoreCase("AB")) {
                    String str4 = (String) mapT.get("ota-property-files");
                    if (!str4.contains("payload.bin")) {
                        l.d("ABUpdateManager", "applyPayload does not contains payload.bin");
                        q(-1002);
                        return;
                    }
                    String[] strArrSplit = str4.split(",");
                    int length = strArrSplit.length;
                    int i9 = 0;
                    while (true) {
                        str2 = "";
                        if (i9 >= length) {
                            str3 = "";
                            break;
                        }
                        str3 = strArrSplit[i9];
                        if (str3.startsWith("payload.bin")) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                    String[] strArrSplit2 = str3.split(":");
                    if (strArrSplit2.length < 3) {
                        l.d("ABUpdateManager", "payload.bin params is error");
                        q(-1002);
                        return;
                    }
                    long j2 = Long.parseLong(strArrSplit2[1]);
                    long j3 = Long.parseLong(strArrSplit2[2]);
                    for (String str5 : strArrSplit) {
                        if (str5.startsWith("payload_metadata.bin")) {
                            str2 = str5;
                            break;
                        }
                    }
                    String[] strArrSplit3 = str2.split(":");
                    if (strArrSplit3.length < 3) {
                        l.d("ABUpdateManager", "payloadMetadataBinItem.bin params is error");
                        q(-1002);
                        return;
                    }
                    Long.parseLong(strArrSplit3[1]);
                    Long.parseLong(strArrSplit3[2]);
                    ArrayList arrayListK = g.k(file, "payload_properties.txt");
                    if (arrayListK == null) {
                        l.d("ABUpdateManager", "payloadPropList is null");
                        q(-1002);
                        return;
                    }
                    if (arrayListK.size() == 0) {
                        l.d("ABUpdateManager", "payloadPropList.size() == 0 ");
                    }
                    if (strArr.length > 0) {
                        for (String str6 : strArr) {
                            l.d("ABUpdateManager", "payloadPropList add extra param to header:" + str6);
                            arrayListK.add(str6);
                        }
                    }
                    String[] strArrH = g.h(arrayListK);
                    String strValueOf = String.valueOf(Uri.fromFile(file));
                    l.d("ABUpdateManager", "payloadFile:" + strValueOf + " ,offset:" + j2 + " ,size:" + j3 + " ,headerKeyValuePairs:" + Arrays.toString(strArrH));
                    if (this.f8743h == null) {
                        l.d("ABUpdateManager", "mUpdateEngine == null");
                        q(-1010);
                        return;
                    }
                    l.d("ABUpdateManager", "Calling applyPayload...");
                    if (dd.a.W()) {
                        g.A("/data/ota_package/OTA/.otaPackage/.SAU/zip/xxx.zip");
                    } else {
                        g.A(str);
                    }
                    d(strValueOf, j2, j3, strArrH);
                    return;
                }
                l.d("ABUpdateManager", "applyPayload not AB install package");
                q(-1002);
            } catch (Exception e3) {
                l.g("ABUpdateManager", "ABUpdateManagerinstall exception:" + e3.toString());
                e3.printStackTrace();
                q(-1010);
            }
        } catch (Exception e10) {
            k(eVar);
            l.g("ABUpdateManager", "ABUpdateManageroperate state exception:" + e10.toString());
            e10.printStackTrace();
            q(-1010);
        }
    }

    public final void n() {
        l.c("ABUpdateManager", "suspend ");
        try {
            this.f8743h.suspend();
        } catch (Exception e3) {
            l.i("ABUpdateManager", "UpdateEngine suspend exception " + e3.getMessage());
        }
    }

    public final void o() {
        l.c("ABUpdateManager", "switchSlotIfNeed");
        if (!ic.f.f9938f.c("ab_update_have_switch_slot_method", false)) {
            l.i("ABUpdateManager", "switchSlotIfNeed: has not switchSlot, not need switch slot, it will be auto switched on reboot.");
            return;
        }
        if (ic.f.f9938f.c("ab_update_power_wash", false)) {
            l.i("ABUpdateManager", "switchSlotIfNeed: POWERWASH=1, not need switch slot, it will be auto switched on reboot.");
            return;
        }
        if (ic.f.f9938f.c("ab_update_switch_slot_on_reboot_flag", false)) {
            l.i("ABUpdateManager", "switchSlotIfNeed: SWITCH_SLOT_ON_REBOOT=1, not need switch slot, it will be auto switched on reboot.");
            return;
        }
        if (ic.f.f9938f.c("ab_update_auto_switch_slot_in_sell_mode", false)) {
            l.i("ABUpdateManager", "switchSlotIfNeed: in sell mode, not need switch slot, it will be auto switched on reboot.");
            return;
        }
        try {
            Class.forName("android.os.UpdateEngine").getMethod("switchSlot", null).invoke(this.f8743h, null);
            l.c("OsVersionDepDecoupling", "switchSlot success.");
        } catch (Exception e3) {
            l.d("OsVersionDepDecoupling", e3.getMessage());
        }
    }

    public final void p(e eVar) {
        synchronized (this.f8744i) {
            if (eVar != null) {
                try {
                    if (this.c.contains(eVar)) {
                        l.c("ABUpdateManager", "unRegisterUpdateStateListener");
                        this.c.remove(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void q(int i9) {
        ArrayList arrayList;
        synchronized (this.f8744i) {
            arrayList = new ArrayList(this.c);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((e) it.next()).b(i9);
        }
        l();
    }
}
