package com.oplus.drs.track.init;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.appcompat.app.l0;
import androidx.core.view.z;
import androidx.emoji2.text.n;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.DrsSdkCore;
import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.ITrackEventCallBack;
import com.oplus.drs.track.TrackApi;
import com.oplus.drs.track.config.TrackApiRouteType;
import com.oplus.drs.track.config.TrackRouteConfigManager;
import com.oplus.drs.track.internal2.common.AppLifeManager;
import com.oplus.drs.track.routing.TrackApiRouter;
import hg.k;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static volatile long c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap.KeySetView f7843f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference f7840a = new AtomicReference(InitState.NOT_STARTED);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile CountDownLatch f7841b = new CountDownLatch(1);
    public static final ConcurrentLinkedQueue d = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicLong f7842e = new AtomicLong(0);

    static {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        kotlin.jvm.internal.j.f(keySetViewNewKeySet, "newKeySet()");
        f7843f = keySetViewNewKeySet;
    }

    public static void a(h hVar) {
        ITrackApi iTrackApiG = g(hVar.f7832b);
        ITrackEventCallBack iTrackEventCallBack = hVar.f7834f;
        String str = hVar.d;
        String str2 = hVar.c;
        if (iTrackApiG == null) {
            com.oplus.drs.rom.sdk.comm.log.c.c("TrackApiBootstrapper", "resolveRealDelegate null, drop event %s/%s", null, str2, str);
            if (iTrackEventCallBack != null) {
                iTrackEventCallBack.onTrackEvent(str2, str, false);
                return;
            }
            return;
        }
        int i9 = l.$EnumSwitchMapping$1[hVar.f7831a.ordinal()];
        JSONObject jSONObject = hVar.f7833e;
        if (i9 == 1) {
            iTrackApiG.track(str2, str, jSONObject, iTrackEventCallBack);
        } else if (i9 == 2) {
            iTrackApiG.trackTimerStart(str2, str);
        } else {
            if (i9 != 3) {
                return;
            }
            iTrackApiG.trackTimerEnd(str2, str, jSONObject, iTrackEventCallBack);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.oplus.drs.rom.sdk.comm.util.NetworkUtil$NetworkStateReceiver] */
    public static void b(Application application, TrackApi.StaticConfig staticConfig) {
        TrackApiRouteType trackApiRouteType;
        int i9 = 4;
        com.oplus.drs.rom.sdk.comm.b clientAppConfig = staticConfig.toClientAppConfig();
        if (clientAppConfig.f7688e) {
            a8.e.D(v8.j.i(application));
        } else {
            a8.e.D(application);
        }
        DrsSdkCore.init(application, clientAppConfig);
        ((AppLifeManager) AppLifeManager.f7845i.getValue()).init(a8.e.s(), com.oplus.drs.track.impl.c.f7815a);
        if (kotlin.jvm.internal.j.b(Looper.myLooper(), Looper.getMainLooper())) {
            ((AppLifeManager) AppLifeManager.f7845i.getValue()).ensureColdStartCompensation();
        } else {
            new Handler(Looper.getMainLooper()).post(new com.coloros.operationmanual.sdk.b(1));
        }
        com.oplus.drs.rom.sdk.comm.util.f.a(new androidx.view.b(clientAppConfig, 13));
        try {
            Context context = com.oplus.drs.rom.sdk.comm.d.f7698a;
            boolean zD = com.oplus.drs.rom.sdk.comm.d.d(TrackType.OBUS);
            com.oplus.drs.rom.sdk.comm.util.f.a(new n(i9));
            if (zD) {
                trackApiRouteType = TrackApiRouteType.DRS_REMOTE_IPC;
            } else {
                trackApiRouteType = staticConfig.getDirectMode() ? TrackApiRouteType.DRS_LOCAL_DIRECT : TrackApiRouteType.DRS_LOCAL_IPC;
            }
            TrackRouteConfigManager.INSTANCE.getClass();
            TrackRouteConfigManager.b(trackApiRouteType);
            com.oplus.drs.rom.sdk.comm.log.c.f("TrackApiBootstrapper", "routerType=" + trackApiRouteType, new Object[0]);
            TrackApiRouter.f7871a.staticInit(a8.e.s(), clientAppConfig);
            Context contextS = a8.e.s();
            final z zVar = new z(0);
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) contextS.getSystemService("connectivity");
                if (hg.k.f9725b == null) {
                    com.oplus.drs.rom.sdk.comm.util.a aVar = new com.oplus.drs.rom.sdk.comm.util.a(zVar);
                    hg.k.f9725b = aVar;
                    if (connectivityManager != null) {
                        connectivityManager.registerDefaultNetworkCallback(aVar);
                    }
                }
            } catch (Exception unused) {
                if (hg.k.c == null) {
                    hg.k.c = new BroadcastReceiver(zVar) { // from class: com.oplus.drs.rom.sdk.comm.util.NetworkUtil$NetworkStateReceiver

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final z f7723a;

                        {
                            this.f7723a = zVar;
                        }

                        @Override // android.content.BroadcastReceiver
                        public final void onReceive(Context context2, Intent intent) {
                            if (context2 == null || intent == null || !"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                                return;
                            }
                            k.M(context2);
                            if (this.f7723a != null) {
                                com.oplus.drs.rom.sdk.comm.log.c.f("TrackApiBootstrapper", "net connect", new Object[0]);
                            }
                        }
                    };
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    contextS.registerReceiver(hg.k.c, intentFilter);
                }
            }
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.util.f.a(new n(i9));
            throw th;
        }
    }

    public static void c() {
        while (true) {
            Runnable runnable = (Runnable) d.poll();
            if (runnable == null) {
                return;
            }
            f7842e.decrementAndGet();
            try {
                runnable.run();
            } catch (Throwable th) {
                com.oplus.drs.rom.sdk.comm.log.c.c("TrackApiBootstrapper", "ready callback throw", th, new Object[0]);
            }
        }
    }

    public static void d(h hVar) {
        InitState initState = (InitState) f7840a.get();
        int i9 = initState == null ? -1 : l.$EnumSwitchMapping$0[initState.ordinal()];
        ConcurrentHashMap.KeySetView keySetView = f7843f;
        long j2 = hVar.f7832b;
        if (i9 == 1) {
            if (keySetView.contains(Long.valueOf(j2))) {
                a(hVar);
                return;
            }
            g.b(hVar);
            if (keySetView.contains(Long.valueOf(j2))) {
                j.a(new k(j2, 1));
                return;
            }
            return;
        }
        if (i9 != 2) {
            g.b(hVar);
            if (keySetView.contains(Long.valueOf(j2))) {
                j.a(new k(j2, 1));
                return;
            }
            return;
        }
        ITrackEventCallBack iTrackEventCallBack = hVar.f7834f;
        if (iTrackEventCallBack != null) {
            iTrackEventCallBack.onTrackEvent(hVar.c, hVar.d, false);
        }
    }

    public static boolean e() {
        return f7840a.get() == InitState.READY;
    }

    public static void f(long j2) {
        if (f7843f.contains(Long.valueOf(j2))) {
            j.a(new k(j2, 0));
        }
    }

    public static ITrackApi g(long j2) {
        try {
            return TrackApiRouter.f7871a.getFactory$obus_sdk_release().getInstance(j2);
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.c("TrackApiBootstrapper", "resolveRealDelegate failed, appId=%s", th, Long.valueOf(j2));
            return null;
        }
    }

    public static void h(Runnable runnable) {
        AtomicReference atomicReference = f7840a;
        InitState initState = (InitState) atomicReference.get();
        int i9 = initState == null ? -1 : l.$EnumSwitchMapping$0[initState.ordinal()];
        if (i9 == 1) {
            j.a(runnable);
            return;
        }
        if (i9 != 2) {
            d.offer(runnable);
            f7842e.incrementAndGet();
            InitState initState2 = (InitState) atomicReference.get();
            if (initState2 == InitState.READY || initState2 == InitState.FAILED) {
                j.a(new com.coloros.operationmanual.sdk.b(2));
            }
        }
    }

    public static void i(Application application, TrackApi.StaticConfig staticConfig) {
        kotlin.jvm.internal.j.g(application, "application");
        kotlin.jvm.internal.j.g(staticConfig, "staticConfig");
        if (f7840a.compareAndSet(InitState.NOT_STARTED, InitState.IN_PROGRESS)) {
            c = SystemClock.elapsedRealtime();
            boolean enableLog = staticConfig.getEnableLog();
            com.oplus.drs.rom.sdk.comm.log.c.f7717b = true;
            com.oplus.drs.rom.sdk.comm.log.c.f7716a = enableLog;
            com.oplus.drs.rom.sdk.comm.log.a logHook = staticConfig.getLogHook();
            com.oplus.drs.rom.sdk.comm.log.c.f7717b = true;
            com.oplus.drs.rom.sdk.comm.log.c.c = logHook;
            j.a(new l0(21, application, staticConfig));
        }
    }
}
