package com.oplus.drs.rom.sdk.comm;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.oplus.drs.core.model.TrackType;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Context f7698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f7699b = new ConcurrentHashMap();
    public static volatile Boolean c = null;
    public static final AtomicBoolean d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static w8.b f7700e;

    public static w8.b a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            return w8.b.a(context, "drs_sdk_storage");
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsChannelManager", "ensureStore failed", th, new Object[0]);
            return null;
        }
    }

    public static Boolean b(String str) {
        if (!d.compareAndSet(false, true)) {
            return null;
        }
        Boolean[] boolArr = new Boolean[1];
        Thread thread = new Thread(new a5.e(boolArr, 11, str, false), "drs-switch-provider-call");
        thread.setDaemon(true);
        thread.start();
        try {
            thread.join(2000L);
            if (!thread.isAlive()) {
                return boolArr[0];
            }
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsChannelManager", "getSwitchConfig via Provider timeout, fallback to legacy IPC, packageName=%s", null, str);
            return null;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            thread.interrupt();
            return null;
        }
    }

    public static void c(Context context, TrackType trackType, int i9) {
        if (f7698a == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            f7698a = context;
        }
        f7700e = w8.b.a(f7698a, "drs_sdk_storage");
        try {
            ScheduledExecutorService scheduledExecutorService = sa.d.f13051g;
            sa.d dVar = sa.c.f13050a;
            dVar.c(f7698a, trackType);
            if (i9 < 1) {
                i9 = 10;
            }
            dVar.c = i9;
            com.oplus.drs.rom.sdk.comm.log.c.e("IPCClientManager", "setIpcIdleUnbindMinutes=%d", Integer.valueOf(i9));
            dVar.f();
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsChannelManager", "initIPC failed", e3, new Object[0]);
        }
    }

    public static boolean d(TrackType trackType) {
        if (!e()) {
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_DrsChannelManager", "isConnectRemoteDrs: DRS APK not installed, return false", new Object[0]);
            return false;
        }
        if (trackType == TrackType.OBUS && g()) {
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsChannelManager", "isConnectRemoteDrs: OBUS forceStandalone active, return false", new Object[0]);
            return false;
        }
        ConcurrentHashMap concurrentHashMap = f7699b;
        boolean z10 = true;
        if (!concurrentHashMap.isEmpty()) {
            Iterator it = concurrentHashMap.values().iterator();
            while (it.hasNext()) {
                if (Boolean.TRUE.equals((Boolean) it.next())) {
                    com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_DrsChannelManager", "isConnectRemoteDrs: session cache hit true, return true", new Object[0]);
                    return true;
                }
            }
            com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_DrsChannelManager", "isConnectRemoteDrs: session cache all false, return false", new Object[0]);
            return false;
        }
        w8.b bVar = f7700e;
        if (bVar == null) {
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsChannelManager", "isConnectRemoteDrs: channelStore null (initIPC not yet called), return true optimistically", new Object[0]);
            return true;
        }
        SharedPreferences sharedPreferences = bVar.f13530a.f13531a;
        if (sharedPreferences != null) {
            try {
                z10 = sharedPreferences.getBoolean("channel_remote", true);
            } catch (Throwable unused) {
            }
        }
        com.oplus.drs.rom.sdk.comm.log.c.b("DRS_SDK_COMMON_DrsChannelManager", "isConnectRemoteDrs: persistent channel_remote=%s", Boolean.valueOf(z10));
        return z10;
    }

    public static boolean e() {
        Boolean bool = c;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context context = f7698a;
        boolean z10 = true;
        if (context == null) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsChannelManager", "isDrsInstalled: appContext is null, skip package check", null, new Object[0]);
            return true;
        }
        try {
            context.getPackageManager().getPackageInfo("com.oplus.framework.network.drs", 0);
        } catch (PackageManager.NameNotFoundException unused) {
            com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsChannelManager", "isDrsInstalled: DRS apk not found, pkg=%s", "com.oplus.framework.network.drs");
            z10 = false;
        } catch (Exception e3) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsChannelManager", "isDrsInstalled: check failed, keep useDrs enabled", e3, new Object[0]);
        }
        c = Boolean.valueOf(z10);
        return z10;
    }

    public static boolean f() {
        w8.b bVarA = f7700e;
        if (bVarA == null) {
            bVarA = a(f7698a);
        }
        return bVarA != null && bVarA.b("ipc_force_dcs_old_until_ms", 0L) > System.currentTimeMillis();
    }

    public static boolean g() {
        w8.b bVarA = f7700e;
        if (bVarA == null) {
            bVarA = a(f7698a);
        }
        return bVarA != null && bVarA.b("ipc_force_standalone_until_ms", 0L) > System.currentTimeMillis();
    }
}
