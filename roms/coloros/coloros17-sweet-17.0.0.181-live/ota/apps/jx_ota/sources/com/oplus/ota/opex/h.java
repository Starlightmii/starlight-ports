package com.oplus.ota.opex;

import android.content.Context;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.oplus.drs.core.config.NoConfigAppStateManager$Mode;
import com.oplus.drs.core.db.service.i;
import com.oplus.otaui.activity.OpexUpdateActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile h f8058f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f8059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8060b;
    public final Object c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f8061e;

    public h(Context context, i iVar) {
        this.f8059a = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new Object();
        w8.b bVarA = w8.b.a(context != null ? context.getApplicationContext() : q8.a.f12648b, "no_config_app_state");
        this.f8060b = bVarA;
        this.f8061e = iVar;
        String[] strArrD = bVarA.d();
        if (strArrD == null || strArrD.length == 0) {
            return;
        }
        int length = strArrD.length;
        int i9 = 0;
        while (true) {
            ConcurrentHashMap concurrentHashMap = this.f8059a;
            if (i9 >= length) {
                v8.d.j("NoConfigAppState", "preload no-config firstSeen cache, size=" + concurrentHashMap.size());
                return;
            }
            String str = strArrD[i9];
            if (!TextUtils.isEmpty(str) && str.endsWith("_first_seen_ms")) {
                String strSubstring = str.substring(0, str.length() - 14);
                if (!TextUtils.isEmpty(strSubstring)) {
                    long jB = bVarA.b(str, 0L);
                    if (jB > 0) {
                        concurrentHashMap.put(strSubstring, Long.valueOf(jB));
                    }
                }
            }
            i9++;
        }
    }

    public static void c() {
        ArrayList<xc.a> arrayList = new ArrayList();
        File file = new File("/data/oplus/os/opex/OpexResult");
        if (!file.exists()) {
            l.i("OpexUtils", "opex result file is not exists.");
        } else if (file.canRead()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    bufferedReader.lines().forEach(new com.oplus.ota.shelf.i(arrayList, 1));
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                l.d("OpexUtils", e3.getMessage());
            }
        } else {
            l.d("OpexUtils", "opex result file can not access.");
        }
        int i9 = 0;
        for (xc.a aVar : arrayList) {
            if (aVar.c && aVar.f13612a.startsWith("ovl_update")) {
                i9++;
            }
        }
        ic.f.f9938f.r(i9, "local_opex_num");
    }

    public androidx.appcompat.app.i a(androidx.appcompat.app.i iVar) {
        Integer num;
        long jLongValue;
        NoConfigAppStateManager$Mode noConfigAppStateManager$Mode;
        h9.c cVar = (h9.c) iVar.f477b;
        if (cVar == null || iVar.f476a != 1) {
            return iVar;
        }
        String str = cVar.f9582i;
        if ("149700".equals(str) || !b(str)) {
            return iVar;
        }
        int i9 = cVar.f9595v;
        if (i9 == 1 || i9 == 1) {
            num = 1;
        } else {
            num = (i9 == 2 || i9 == 2) ? 2 : null;
        }
        if (num == null) {
            StringBuilder sbV = androidx.view.e.v("skip no-config fallback due to unsupported eventSource, appId=", str, ", eventSource=");
            sbV.append(cVar.f9595v);
            sbV.append(", triplet=");
            sbV.append(cVar.a());
            v8.d.k("NoConfigAppState", sbV.toString());
            return iVar;
        }
        if (TextUtils.isEmpty(str)) {
            noConfigAppStateManager$Mode = NoConfigAppStateManager$Mode.REVERT_TO_PENDING;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l4 = (Long) this.f8059a.get(str);
            if (l4 == null || l4.longValue() <= 0) {
                synchronized (this.d) {
                    try {
                        Long l10 = (Long) this.f8059a.get(str);
                        if (l10 == null || l10.longValue() <= 0) {
                            this.f8059a.put(str, Long.valueOf(jCurrentTimeMillis));
                            ((w8.b) this.f8060b).e(str + "_first_seen_ms", jCurrentTimeMillis);
                            v8.d.j("NoConfigAppState", "record first no-config time, appId=" + str + ", firstSeenMs=" + jCurrentTimeMillis);
                            jLongValue = jCurrentTimeMillis;
                        } else {
                            jLongValue = l10.longValue();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                jLongValue = l4.longValue();
            }
            long j2 = jCurrentTimeMillis - jLongValue;
            if (j2 < 86400000) {
                noConfigAppStateManager$Mode = NoConfigAppStateManager$Mode.REALTIME_FALLBACK;
            } else {
                noConfigAppStateManager$Mode = j2 < 604800000 ? NoConfigAppStateManager$Mode.NORMAL_FALLBACK : NoConfigAppStateManager$Mode.REVERT_TO_PENDING;
            }
        }
        if (noConfigAppStateManager$Mode == NoConfigAppStateManager$Mode.REVERT_TO_PENDING) {
            cVar.f9577b = 0L;
            cVar.f9591r = 1;
            cVar.f9589p = 0;
            cVar.f9588o = 0;
            cVar.f9587n = 1;
            cVar.f9595v = num.intValue();
            v8.d.j("NoConfigAppState", "no-config fallback expired, revert to pending, appId=" + str);
            return iVar;
        }
        cVar.f9577b = 0L;
        cVar.f9591r = 0;
        cVar.f9589p = noConfigAppStateManager$Mode != NoConfigAppStateManager$Mode.REALTIME_FALLBACK ? 0 : 2;
        cVar.f9588o = 0;
        cVar.f9587n = 1;
        cVar.f9595v = num.intValue();
        v8.d.j("NoConfigAppState", "apply no-config fallback, appId=" + str + ", mode=" + noConfigAppStateManager$Mode + ", uploadType=" + cVar.f9589p);
        return new androidx.appcompat.app.i(cVar, 0);
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if ("149700".equals(str)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        z8.d dVar = (z8.d) ((ConcurrentHashMap) this.c).get(str);
        if (dVar != null && jCurrentTimeMillis <= dVar.f13799b) {
            return dVar.f13798a;
        }
        i iVar = (i) this.f8061e;
        if (iVar != null) {
            boolean zG = iVar.g(str);
            ((ConcurrentHashMap) this.c).put(str, new z8.d(zG, jCurrentTimeMillis + 300000));
            return zG;
        }
        v8.d.k("NoConfigAppState", "isAppWithoutEventRules: configRepository not ready, appId=" + str);
        return false;
    }

    public void d(String str, Runnable runnable) {
        synchronized (h.class) {
            try {
                Future future = (Future) this.f8059a.get(str);
                if (future != null) {
                    if (!future.isDone()) {
                        l.c("OpexUpdateManager", "task is not done, skip submit");
                        return;
                    }
                    this.f8059a.remove(str);
                }
                this.f8059a.put(str, ((ExecutorService) this.d).submit(runnable));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public h(OpexUpdateActivity opexUpdateActivity) {
        this.c = opexUpdateActivity;
        this.d = Executors.newFixedThreadPool(5);
        this.f8059a = new ConcurrentHashMap();
        HandlerThread handlerThread = new HandlerThread("opex_update");
        handlerThread.start();
        this.f8060b = new aa.e(this, handlerThread.getLooper(), 6);
    }
}
