package com.oplus.drs.track.legacy;

import a2.k;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.oplus.drs.core.upload.gate.n;
import com.oplus.drs.track.TrackConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f7857a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f7858b = false;
    public static volatile boolean c = false;

    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    public static void a(Context context, com.oplus.drs.rom.sdk.comm.b bVar, String str, h9.a aVar) throws Throwable {
        File parentFile;
        boolean zM;
        u8.a aVar2;
        boolean z10;
        boolean z11;
        String strSubstring;
        String str2 = bVar.f7693j;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        String packageName = context.getPackageName();
        String strU = w.u(context);
        String str4 = bVar.f7694k;
        if (str4 != null) {
            String strTrim = str4.trim();
            if (!strTrim.isEmpty()) {
                packageName = strTrim.startsWith(":") ? androidx.view.e.l(packageName, strTrim) : strTrim.contains(":") ? strTrim : dc.a.e(packageName, ":", strTrim);
            }
        }
        if (!TextUtils.equals(packageName, strU)) {
            com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainBootstrap", "startIfNeeded: not legacy drain executor, skip. current=%s, target=%s, appId=%s", String.valueOf(strU), String.valueOf(packageName), str);
            return;
        }
        try {
            parentFile = context.getDatabasePath("drs_legacy_probe_dummy").getParentFile();
        } catch (Throwable unused) {
            parentFile = null;
        }
        if (parentFile == null || !parentFile.isDirectory()) {
            com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "startIfNeeded: database dir invalid, skip. appId=%s", null, str);
            return;
        }
        ArrayList<c> arrayList = new ArrayList();
        String strConcat = str3.concat("track_sqlite_");
        File[] fileArrListFiles = parentFile.listFiles();
        boolean z12 = true;
        boolean z13 = false;
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    String name = file.getName();
                    if (!name.endsWith("-wal") && !name.endsWith("-shm") && name.startsWith(strConcat) && name.endsWith(str)) {
                        String strSubstring2 = name.substring(strConcat.length(), name.length() - str.length());
                        if (strSubstring2.isEmpty()) {
                            strSubstring = null;
                            arrayList.add(new c(name, strSubstring));
                        } else if (strSubstring2.endsWith("_")) {
                            strSubstring = strSubstring2.substring(0, strSubstring2.length() - 1);
                            if (strSubstring.isEmpty()) {
                                strSubstring = null;
                            }
                            arrayList.add(new c(name, strSubstring));
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainBootstrap", "startIfNeeded: no legacy db for appId=%s, skip.", str);
            return;
        }
        int i9 = 0;
        int i10 = 0;
        for (c cVar : arrayList) {
            String str5 = cVar.f7855a;
            String str6 = cVar.f7856b;
            try {
                zM = s4.a.m(context.getApplicationContext(), str3, str, str6).m();
            } catch (Throwable unused2) {
                zM = z12;
            }
            if (zM) {
                StringBuilder sbU = androidx.view.e.u(str, "#");
                sbU.append(str6 == null ? "" : str6);
                String string = sbU.toString();
                ConcurrentHashMap concurrentHashMap = f7857a;
                if (concurrentHashMap.containsKey(string)) {
                    aVar2 = new u8.a(z13, z13);
                } else {
                    g gVar = new g(context, str3, str, str6, aVar);
                    synchronized (concurrentHashMap) {
                        try {
                            if (concurrentHashMap.containsKey(string)) {
                                aVar2 = new u8.a(false, false);
                                z10 = true;
                                z11 = false;
                            } else {
                                concurrentHashMap.put(string, gVar);
                                if (!gVar.f7866g) {
                                    synchronized (gVar) {
                                        try {
                                            if (!gVar.f7866g) {
                                                gVar.f7866g = true;
                                                gVar.f7868i = ((ScheduledThreadPoolExecutor) r8.e.h()).scheduleAtFixedRate(new k(gVar, 24), 5000L, 300000L, TimeUnit.MILLISECONDS);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                z10 = true;
                                z11 = false;
                                aVar2 = new u8.a(true, false);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                i9 += aVar2.f13285a ? 1 : 0;
                i10 += aVar2.f13286b ? 1 : 0;
                z12 = z10;
                z13 = z11;
            } else {
                try {
                    File databasePath = context.getDatabasePath(str5);
                    boolean z14 = (databasePath.exists() && databasePath.delete()) ? z12 : z13;
                    File databasePath2 = context.getDatabasePath(str5 + "-wal");
                    if (databasePath2.exists()) {
                        databasePath2.delete();
                    }
                    File databasePath3 = context.getDatabasePath(str5 + "-shm");
                    if (databasePath3.exists()) {
                        databasePath3.delete();
                    }
                    com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainBootstrap", "tryDeleteLegacyDbFiles: db=%s, deleted=%b", str5, Boolean.valueOf(z14));
                } catch (Throwable th3) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "tryDeleteLegacyDbFiles failed, db=%s", th3, str5);
                }
                aVar2 = new u8.a(z13, z12);
            }
            z10 = z12;
            z11 = z13;
            i9 += aVar2.f13285a ? 1 : 0;
            i10 += aVar2.f13286b ? 1 : 0;
            z12 = z10;
            z13 = z11;
        }
        com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainBootstrap", "startIfNeeded: done, appId=%s, started=%d, deletedEmpty=%d, dbHits=%d, executor=%s", str, Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(arrayList.size()), String.valueOf(strU));
    }

    public static void b(Context context, com.oplus.drs.rom.sdk.comm.b bVar, TrackConfig trackConfig, long j2) {
        if (trackConfig == null) {
            com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "startIfNeeded: invalid args, context/staticCfg/trackConfig is null.", null, new Object[0]);
            return;
        }
        if (j2 <= 0) {
            com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "startIfNeeded: invalid appId=%s", null, String.valueOf(j2));
            return;
        }
        String strValueOf = String.valueOf(j2);
        String first = trackConfig.getKeyAndSecret().getFirst();
        String second = trackConfig.getKeyAndSecret().getSecond();
        if (TextUtils.isEmpty(second)) {
            throw new IllegalStateException(androidx.view.e.D("TrackConfig.appSecret is empty for appId=", strValueOf));
        }
        com.oplus.drs.rom.sdk.comm.util.f.a(new aa.b(context.getApplicationContext(), bVar, strValueOf, new h9.a(strValueOf, first, second), 3));
        if (!f7858b) {
            synchronized (d.class) {
                try {
                    if (!f7858b) {
                        f7858b = true;
                        a aVar = new a();
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            aVar.run();
                        } else {
                            new Handler(Looper.getMainLooper()).post(aVar);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c) {
            return;
        }
        synchronized (d.class) {
            try {
                if (!c) {
                    c = true;
                    try {
                        n.d(context.getApplicationContext()).a(new b());
                        com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainBootstrap", "ensureEnvObserverRegistered: ok (via UploadGateFacade)", new Object[0]);
                    } catch (Throwable th2) {
                        com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "ensureEnvObserverRegistered failed", th2, new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
