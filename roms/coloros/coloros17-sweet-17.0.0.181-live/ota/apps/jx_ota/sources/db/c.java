package db;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import com.oplus.ota.db.PackageListInfo;
import hg.k;
import java.util.concurrent.ScheduledExecutorService;
import n8.i;
import n8.l;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8554b;
    public final Object c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8556f;

    public /* synthetic */ c(Object obj, Object obj2, String str, boolean z10, String str2, int i9) {
        this.f8553a = i9;
        this.f8556f = obj;
        this.c = obj2;
        this.d = str;
        this.f8554b = z10;
        this.f8555e = str2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x012f  */
    @Override // java.lang.Runnable
    public final void run() {
        final String str;
        String str2;
        String str3;
        PowerManager.WakeLock wakeLock;
        final boolean z10;
        Throwable th;
        String str4;
        boolean z11;
        boolean z12 = true;
        switch (this.f8553a) {
            case 0:
                h hVar = (h) this.f8556f;
                e eVar = (e) this.c;
                final String str5 = (String) this.d;
                boolean z13 = this.f8554b;
                String str6 = (String) this.f8555e;
                hVar.getClass();
                boolean z14 = z13 || !(eVar == null || !h.d(str5) || TextUtils.equals(str5, eVar.f8564h));
                StringBuilder sb2 = new StringBuilder("requestRulesInternal, appId=");
                dc.a.s(sb2, eVar.f8559a, ", reason=", str6, ", duidValid=");
                sb2.append(h.d(str5));
                sb2.append(", forceFull=");
                sb2.append(z13);
                sb2.append(", effectiveForceFull=");
                sb2.append(z14);
                sb2.append(", eventVersion=");
                sb2.append(eVar.d);
                sb2.append(", sampleVersion=");
                sb2.append(eVar.f8561e);
                String string = sb2.toString();
                a.a.C("DRS_SDK_COMMON_SdkRuleManager", string);
                try {
                    final Context context = k.f9724a;
                    try {
                        if (context != null) {
                            try {
                                context.getPackageManager().getPackageInfo("com.oplus.framework.network.drs", 0);
                                break;
                            } catch (PackageManager.NameNotFoundException unused) {
                            } catch (Exception unused2) {
                            }
                            final String str7 = eVar.f8559a;
                            final int i9 = eVar.d;
                            final int i10 = eVar.f8561e;
                            final String str8 = z14 ? null : eVar.f8567k;
                            if (z14) {
                                str2 = null;
                                str = null;
                            } else {
                                str = eVar.f8568l;
                                str2 = null;
                            }
                            final String[] strArr = {str2};
                            try {
                                final boolean z15 = z14;
                                Thread thread = new Thread(new Runnable() { // from class: db.a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String[] strArr2 = strArr;
                                        Context context2 = context;
                                        try {
                                            strArr2[0] = cb.b.d(context2).c(str7, i9, i10, str5, z15, str8, str);
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                }, "drs-rule-provider-call");
                                thread.setDaemon(true);
                                thread.start();
                                try {
                                    thread.join(3000L);
                                } catch (InterruptedException unused3) {
                                    Thread.currentThread().interrupt();
                                    thread.interrupt();
                                }
                                String str9 = strArr[0];
                                if (str9 == null || str9.isEmpty()) {
                                    a.a.T("DRS_SDK_COMMON_SdkRuleManager", "getEventRules via Provider null/empty, appId=" + eVar.f8559a + ", reason=" + str6);
                                } else {
                                    try {
                                        hVar.b(eVar, str5, str9);
                                        str3 = "DRS_SDK_COMMON_SdkRuleManager";
                                        try {
                                            a.a.C(str3, "sync rules ok via Provider, appId=" + eVar.f8559a + ", reason=" + str6 + ", ruleCount=" + eVar.f8566j.size());
                                        } catch (Throwable th2) {
                                            th = th2;
                                            a.a.T(str3, "apply rule snapshot failed, appId=" + eVar.f8559a + ", err=" + th.getMessage());
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str3 = "DRS_SDK_COMMON_SdkRuleManager";
                                    }
                                }
                                break;
                            } catch (Throwable th4) {
                                th = th4;
                                string = "DRS_SDK_COMMON_SdkRuleManager";
                                a.a.r(string, "requestRulesInternal exception, appId=" + eVar.f8559a + ": " + th.getMessage());
                            }
                            hVar.e(eVar);
                            return;
                        }
                        a.a.T("DRS_SDK_COMMON_SdkRuleManager", "requestRulesInternal: DRS not available, skip, appId=" + eVar.f8559a);
                        hVar.e(eVar);
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    string = "DRS_SDK_COMMON_SdkRuleManager";
                }
                break;
            case 1:
                if (((PowerManager.WakeLock) this.f8556f) == null) {
                    PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) ((Context) this.c).getSystemService("power")).newWakeLock(536870913, "ota:VABUpdateRebootInstallRunnableVABUpdateRebootInstallRunnable");
                    this.f8556f = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.acquire(20000L);
                }
                try {
                    ed.a.y((Context) this.c);
                    if (i.b((Context) this.c) != 0) {
                        dd.a.f0((Context) this.c);
                    }
                    ((hc.b) this.d).f();
                    if (!ic.f.f9938f.c("ab_update_should_auto_switch_slot", false)) {
                        l.c("VABUpdateRebootInstallRunnable", "not AutoSwitchSlot onReceiveInstall");
                        com.oplus.ota.opex.f.n((Context) this.c);
                    }
                    PackageListInfo packageListInfoJ = ic.b.f9933g.j();
                    if ((packageListInfoJ == null || packageListInfoJ.f7943a.isEmpty()) ? false : true) {
                        com.oplus.ota.opex.f.o((Context) this.c);
                    }
                    ic.f.f9938f.s("reboot_install_start_time", System.currentTimeMillis());
                    ic.f.f9938f.p("local_update_notify", false);
                    ec.g.v((Context) this.c, this.f8554b);
                    wakeLock = (PowerManager.WakeLock) this.f8556f;
                    if (wakeLock == null) {
                        return;
                    }
                } catch (Exception e3) {
                    com.oplus.ota.service.i iVar = (com.oplus.ota.service.i) this.f8555e;
                    Message messageObtainMessage = iVar.obtainMessage(7002);
                    Bundle bundle = new Bundle();
                    bundle.putInt("reason", 7005);
                    messageObtainMessage.setData(bundle);
                    iVar.sendMessage(messageObtainMessage);
                    n8.g.z((Context) this.c, true);
                    l.g("VABUpdateRebootInstallRunnable", "VABUpdateRebootInstallRunnable  exception:" + e3.toString());
                    wakeLock = (PowerManager.WakeLock) this.f8556f;
                    if (wakeLock == null) {
                        return;
                    }
                } finally {
                    PowerManager.WakeLock wakeLock2 = (PowerManager.WakeLock) this.f8556f;
                    if (wakeLock2 != null) {
                        wakeLock2.release();
                        this.f8556f = null;
                    }
                }
                wakeLock.release();
                return;
            default:
                va.f fVar = (va.f) this.f8556f;
                va.c cVar = (va.c) this.c;
                final String str10 = (String) this.d;
                boolean z16 = this.f8554b;
                String str11 = (String) this.f8555e;
                fVar.getClass();
                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "requestRulesInternal, appId=%s, reason=%s, duid=%s, forceFull=%s, eventVersion=%s, sampleVersion=%s", cVar.f13420a, str11, va.f.g(str10), Boolean.valueOf(z16), Integer.valueOf(cVar.d), Integer.valueOf(cVar.f13422e));
                if (com.oplus.drs.rom.sdk.comm.d.e()) {
                    try {
                        final Context context2 = a8.e.c;
                        if (context2 != null) {
                            final String str12 = cVar.f13420a;
                            final int i11 = cVar.d;
                            final int i12 = cVar.f13422e;
                            final String[] strArr2 = {null};
                            z10 = z16;
                            try {
                                Thread thread2 = new Thread(new Runnable() { // from class: va.a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String[] strArr3 = strArr2;
                                        Context context3 = context2;
                                        try {
                                            strArr3[0] = ta.c.e(context3).d(str12, i11, i12, str10, z10);
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                }, "drs-rule-provider-call");
                                thread2.setDaemon(true);
                                thread2.start();
                                try {
                                    thread2.join(3000L);
                                    str4 = strArr2[0];
                                    th = null;
                                } catch (InterruptedException unused4) {
                                    Thread.currentThread().interrupt();
                                    thread2.interrupt();
                                    th = null;
                                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "getEventRules via new Provider interrupted, fallback to legacy IPC, appId=%s, reason=%s", null, cVar.f13420a, str11);
                                    str4 = null;
                                }
                                if (str4 == null) {
                                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "getEventRules via new Provider timeout/null (3s), fallback to legacy IPC, appId=%s, reason=%s", th, cVar.f13420a, str11);
                                }
                                if (str4 != null && !str4.isEmpty()) {
                                    try {
                                        va.f.a(cVar, str10, str4);
                                        try {
                                            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_SdkRuleManager", "sync rules success via new Provider, appId=%s, reason=%s, eventVersion=%s, sampleVersion=%s, prefilterEnabled=%s, debugMode=%s, ruleCount=%s, appStateCount=%s, totalRuleCount=%s", cVar.f13420a, str11, Integer.valueOf(cVar.d), Integer.valueOf(cVar.f13422e), Boolean.valueOf(cVar.f13423f), Boolean.valueOf(cVar.f13424g), Integer.valueOf(cVar.f13427j.size()), Integer.valueOf(fVar.f13446a.size()), Integer.valueOf(fVar.c()));
                                        } catch (Throwable unused5) {
                                            z11 = true;
                                            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "apply rule snapshot (new Provider) failed, fallback to legacy IPC, appId=%s, reason=%s", null, cVar.f13420a, str11);
                                            z12 = z11;
                                        }
                                    } catch (Throwable unused6) {
                                        z11 = false;
                                    }
                                    if (z12) {
                                        fVar.h(cVar);
                                        return;
                                    }
                                }
                                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "getEventRules via new Provider returned null/empty, fallback to legacy IPC, appId=%s, reason=%s", null, cVar.f13420a, str11);
                            } catch (Throwable th7) {
                                th = th7;
                                com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_SdkRuleManager", "getEventRules via new Provider exception, fallback to legacy IPC, appId=%s, reason=%s, err=%s", null, cVar.f13420a, str11, th.getMessage());
                            }
                        } else {
                            z10 = z16;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        z10 = z16;
                    }
                } else {
                    z10 = z16;
                }
                try {
                    ScheduledExecutorService scheduledExecutorService = sa.d.f13051g;
                    sa.c.f13050a.b(cVar.f13420a, cVar.d, cVar.f13422e, str10, z10, new cb.a(fVar, cVar, str10, str11));
                    return;
                } catch (Throwable th9) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_SdkRuleManager", "requestRules exception, appId=%s, reason=%s", th9, cVar.f13420a, str11);
                    fVar.h(cVar);
                    return;
                }
        }
    }

    public c(Context context, com.oplus.ota.service.i iVar, hc.b bVar, boolean z10) {
        this.f8553a = 1;
        this.f8556f = null;
        this.c = context;
        this.f8554b = z10;
        this.d = bVar;
        this.f8555e = iVar;
    }
}
