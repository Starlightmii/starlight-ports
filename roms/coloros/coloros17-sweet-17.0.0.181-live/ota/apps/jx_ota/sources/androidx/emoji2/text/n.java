package androidx.emoji2.text;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import com.oplus.drs.core.model.TrackType;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1569a;

    public /* synthetic */ n(int i9) {
        this.f1569a = i9;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = true;
        switch (this.f1569a) {
            case 0:
                try {
                    androidx.core.os.h.a("EmojiCompat.EmojiCompatInitializer.run");
                    if (j.f1558j == null) {
                        z10 = false;
                    }
                    if (z10) {
                        j.a().c();
                        break;
                    }
                    return;
                } finally {
                    androidx.core.os.h.b();
                }
            case 1:
                return;
            case 2:
                if (ec.g.s()) {
                    return;
                }
                ec.f.i().h();
                return;
            case 3:
                x8.b.c.d();
                return;
            case 4:
                String packageName = a8.e.s().getPackageName();
                Context context = com.oplus.drs.rom.sdk.comm.d.f7698a;
                TrackType trackType = TrackType.OBUS;
                if (packageName == null || packageName.isEmpty()) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsChannelManager", "useDrs: empty packageName", null, new Object[0]);
                    return;
                }
                if (trackType == TrackType.DCS && com.oplus.drs.rom.sdk.comm.d.f()) {
                    return;
                }
                ConcurrentHashMap concurrentHashMap = com.oplus.drs.rom.sdk.comm.d.f7699b;
                if (((Boolean) concurrentHashMap.get(packageName)) != null) {
                    return;
                }
                if (!com.oplus.drs.rom.sdk.comm.d.e()) {
                    concurrentHashMap.put(packageName, Boolean.FALSE);
                    return;
                }
                if (com.oplus.drs.rom.sdk.comm.d.f7698a != null) {
                    try {
                        Boolean boolB = com.oplus.drs.rom.sdk.comm.d.b(packageName);
                        if (boolB != null) {
                            w8.b bVar = com.oplus.drs.rom.sdk.comm.d.f7700e;
                            if (bVar != null) {
                                boolean zBooleanValue = boolB.booleanValue();
                                SharedPreferences sharedPreferences = bVar.f13530a.f13531a;
                                if (sharedPreferences != null) {
                                    try {
                                        sharedPreferences.edit().putBoolean("channel_remote", zBooleanValue).apply();
                                        break;
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                            concurrentHashMap.put(packageName, boolB);
                            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsChannelManager", "useDrs via new Provider, pkg=%s, result=%s", packageName, boolB);
                            return;
                        }
                    } catch (Throwable th) {
                        com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsChannelManager", "useDrs via new Provider failed, fallback to legacy IPC, pkg=%s, err=%s", null, packageName, th.getMessage());
                    }
                }
                synchronized (com.oplus.drs.rom.sdk.comm.d.class) {
                    try {
                        ConcurrentHashMap concurrentHashMap2 = com.oplus.drs.rom.sdk.comm.d.f7699b;
                        if (((Boolean) concurrentHashMap2.get(packageName)) == null) {
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            boolean[] zArr2 = new boolean[1];
                            ScheduledExecutorService scheduledExecutorService = sa.d.f13051g;
                            sa.d dVar = sa.c.f13050a;
                            com.google.common.reflect.w wVar = new com.google.common.reflect.w(zArr, 4, zArr2, countDownLatch);
                            dVar.getClass();
                            dVar.d("/getSwitchConfig", packageName.getBytes(StandardCharsets.UTF_8), new i6.e(28)).enqueue(new j8.c(wVar));
                            try {
                                if (!countDownLatch.await(2000L, TimeUnit.MILLISECONDS)) {
                                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsChannelManager", "getSwitchConfig timeout, useDrs=false, packageName=%s", null, packageName);
                                } else if (zArr2[0]) {
                                    concurrentHashMap2.put(packageName, Boolean.valueOf(zArr[0]));
                                }
                            } catch (InterruptedException e3) {
                                Thread.currentThread().interrupt();
                                com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsChannelManager", "getSwitchConfig interrupted, packageName=%s", e3, packageName);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 5:
                if (ec.g.s()) {
                    return;
                }
                ec.f.i().h();
                return;
            case 6:
                y8.b.f13659a.e();
                Context context2 = q8.a.f12647a;
                String strJ = v8.j.j(context2);
                PackageInfo packageInfoG = v8.j.g(context2);
                v8.d.j("DrsCore", dc.a.h(dc.a.l("Appinfo{", context2 != null ? context2.getPackageName() : "", ",", strJ, ","), packageInfoG != null ? packageInfoG.versionCode : 0, "}") + "DrsCore{1.0.0}");
                return;
            case 7:
                com.oplus.drs.base.ntp.b.f7378a.b();
                return;
            case 8:
                x8.b.g();
                return;
            case 9:
                x8.b.g();
                return;
            default:
                v8.i.i(q8.a.f12648b, new x8.a());
                return;
        }
    }
}
