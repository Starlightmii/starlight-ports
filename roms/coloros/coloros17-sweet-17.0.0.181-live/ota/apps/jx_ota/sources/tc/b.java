package tc;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.ota.OplusRecoverySystem;
import com.oplus.ota.db.PackageListInfo;
import com.oplus.ota.service.i;
import hd.e;
import hd.x;
import hd.y;
import ic.f;
import ic.h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import n8.g;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hc.b f13191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13192b;
    public final i c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PowerManager.WakeLock f13193e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PackageListInfo f13194f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public File f13195g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f13196h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f13197i;

    public b(Context context, i iVar, hc.b bVar, boolean z10) {
        this.f13197i = null;
        this.f13192b = context;
        this.c = iVar;
        this.d = z10;
        this.f13197i = new h(context, 1);
        this.f13191a = bVar;
    }

    public static ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        File file = null;
        while (it.hasNext()) {
            File file2 = (File) it.next();
            String name = file2.getName();
            l.c("OTAInstallRunnable", "ota install file : " + name);
            if (name.contains("system_vendor")) {
                arrayList2.add(0, file2);
            } else if (name.contains("my_manifest") && file == null) {
                file = file2;
            } else {
                arrayList2.add(file2);
            }
        }
        if (file != null) {
            arrayList2.add(file);
        }
        return arrayList2;
    }

    public final void b(int i9) {
        i iVar = this.c;
        Message messageObtainMessage = iVar.obtainMessage(7002);
        Bundle bundle = new Bundle();
        bundle.putInt("reason", i9);
        messageObtainMessage.setData(bundle);
        iVar.sendMessage(messageObtainMessage);
    }

    public final boolean c() {
        int iB;
        l.g("OTAInstallRunnable", "ota start install!");
        PackageListInfo packageListInfo = this.f13194f;
        if (packageListInfo == null) {
            l.c("OTAInstallRunnable", "get install info null!");
            return false;
        }
        if (packageListInfo.f7943a.size() <= 0) {
            l.c("OTAInstallRunnable", "get install info exception!");
            b(7000);
            return false;
        }
        Context context = this.f13192b;
        PackageListInfo packageListInfo2 = this.f13194f;
        if (packageListInfo2 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = packageListInfo2.f7951p.iterator();
            while (true) {
                if (!it.hasNext()) {
                    iB = y.b(context, arrayList, 40, false);
                    break;
                }
                String str = (String) it.next();
                if (TextUtils.isEmpty(str)) {
                    l.d("VerifyOTAPackageUtil", "verifyPackage: " + packageListInfo2.f7943a + " not have pkg file.");
                    iB = -36;
                    break;
                }
                if (str.contains("my_manifest")) {
                    arrayList.add(0, new x(str));
                } else {
                    arrayList.add(new x(str));
                }
            }
        } else {
            iB = -41;
        }
        if (iB != 0) {
            b(7005);
            return false;
        }
        for (int i9 = 0; i9 < this.f13194f.f7943a.size(); i9++) {
            String str2 = (String) this.f13194f.f7943a.get(i9);
            String str3 = (String) this.f13194f.f7951p.get(i9);
            if (TextUtils.isEmpty(str3)) {
                l.c("OTAInstallRunnable", "get install info exception!");
                b(7000);
                return false;
            }
            this.f13195g = new File(str3);
            ArrayList arrayList2 = dd.a.f8590a;
            if (g.h1()) {
                String str4 = e.f9659a;
                File file = new File(e.g(), e.d);
                if (!file.exists() && !file.mkdirs()) {
                    l.c("FileManager", "silent dir mkdirs failed!");
                }
                File file2 = new File(file, this.f13195g.getName());
                if (this.f13195g.renameTo(file2)) {
                    this.f13195g = file2;
                    file2.getAbsolutePath();
                } else {
                    l.c("OTAInstallRunnable", "rename error");
                }
                l.c("OTAInstallRunnable", "real path=" + this.f13195g.getAbsolutePath());
            }
            File file3 = this.f13195g;
            if (file3 == null || !file3.exists()) {
                l.g("OTAInstallRunnable", str2 + ": ota patch file has been deleted");
                b(7001);
                return false;
            }
            String strI = f.f9938f.i("old_otaVersion");
            String strP0 = g.p0(this.f13192b);
            if (strI != null && strP0 != null) {
                HashMap map = new HashMap();
                map.put(strI, g.v0(strI));
                map.put(strP0, g.v0(strP0));
                l.h("OTAInstallRunnable", dc.a.f("recordOldVersion = ", strI, " curVersion: ", strP0), map);
                if (!strI.equals(strP0)) {
                    l.g("OTAInstallRunnable", " ota version not match!");
                    b(7000);
                    return false;
                }
            }
            this.f13196h.add(this.f13195g);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock;
        if (this.f13193e == null) {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f13192b.getSystemService("power")).newWakeLock(536870913, "ota:OTAInstallRunnable");
            this.f13193e = wakeLockNewWakeLock;
            wakeLockNewWakeLock.acquire();
        }
        try {
            this.f13194f = ic.b.f9933g.o();
            if (!ec.g.r() && !c()) {
                if (wakeLock != null) {
                    return;
                } else {
                    return;
                }
            }
            ic.i.f9941f.m("ota_push_action_flags");
            ic.i.f9941f.m("ota_push_expect_version_code");
            l.c("OTAInstallRunnable", "installMode = ota");
            this.f13197i.u("ota", "ota_update_type");
            ArrayList arrayListA = a(this.f13196h);
            this.f13196h = arrayListA;
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                l.c("OTAInstallRunnable", "ordered ota install file : " + ((File) it.next()));
            }
            g.D(this.f13192b);
            g.g2(Boolean.FALSE, this.f13192b);
            g.A2();
            if (!ec.g.r()) {
                if (n8.i.b(this.f13192b) != 0) {
                    dd.a.f0(this.f13192b);
                }
                this.f13191a.f();
                com.oplus.ota.opex.f.n(this.f13192b);
                f.f9938f.r(17, "update_state");
                i iVar = this.c;
                Message messageObtainMessage = iVar.obtainMessage(7002);
                Bundle bundle = new Bundle();
                bundle.putInt("reason", 7002);
                messageObtainMessage.setData(bundle);
                iVar.sendMessageDelayed(messageObtainMessage, 10000L);
                ArrayList arrayList = dd.a.f8590a;
                if (g.h1()) {
                    Settings.Global.putLong(this.f13192b.getContentResolver(), "silent_reboot", SystemClock.elapsedRealtime());
                    l.d("OTAInstallRunnable", "Call-Install silence");
                    OplusRecoverySystem.installOplusSauPackageSpecial(this.f13192b, this.f13196h);
                } else if (this.d) {
                    l.d("OTAInstallRunnable", "Call-Install novib");
                    a.a(this.f13192b, this.f13196h, "recovery", false);
                } else {
                    l.d("OTAInstallRunnable", "Call-Install");
                    OplusRecoverySystem.oplusInstallPackageList(this.f13192b, this.f13196h);
                }
                if (wakeLock != null) {
                    return;
                } else {
                    return;
                }
            }
            if (!ec.a.c.contains(Integer.valueOf(ec.g.u(this.f13192b)))) {
                b(7001);
                l.c("OTAInstallRunnable", "installFlag is cleared,so cannot switchSlot");
                if (wakeLock != null) {
                    return;
                } else {
                    return;
                }
            }
            try {
                ec.f.i().o();
                if (n8.i.b(this.f13192b) != 0) {
                    dd.a.f0(this.f13192b);
                }
                f.f9938f.r(17, "update_state");
                i iVar2 = this.c;
                Message messageObtainMessage2 = iVar2.obtainMessage(7002);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("reason", 7002);
                messageObtainMessage2.setData(bundle2);
                iVar2.sendMessageDelayed(messageObtainMessage2, 10000L);
                dd.a.d0(this.f13192b, this.d);
            } catch (Exception e3) {
                l.c("OTAInstallRunnable", "rebootToUpdate exception");
                e3.printStackTrace();
            }
        } catch (Exception e10) {
            l.g("OTAInstallRunnable", "OTAInstallRunnable  exception:" + e10.toString());
            e10.printStackTrace();
            b(7005);
            g.z(this.f13192b, true);
        } finally {
            wakeLock = this.f13193e;
            if (wakeLock != null) {
                wakeLock.release();
                this.f13193e = null;
            }
        }
    }
}
