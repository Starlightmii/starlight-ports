package com.oplus.drs.track.routing;

import android.content.Context;
import com.oplus.drs.rom.sdk.comm.b;
import com.oplus.drs.track.TrackApi;
import com.oplus.drs.track.config.TrackApiRouteType;
import com.oplus.drs.track.config.TrackRouteConfigManager;
import com.oplus.drs.track.routing.direct.DirectTrackApiFactory;
import com.oplus.drs.track.routing.local.LocalIPCTrackApiFactory;
import com.oplus.drs.track.routing.origin.TrackApiEmptyFactory;
import com.oplus.drs.track.routing.remote.RemoteTrackApiImplFactory;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.j;
import mb.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\f\u0010\u0011J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010$\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/drs/track/routing/TrackApiRouter;", "", "<init>", "()V", "", "appId", "Lcom/oplus/drs/track/TrackApi;", "getInstance", "(J)Lcom/oplus/drs/track/TrackApi;", "getInstanceForApp", "()Lcom/oplus/drs/track/TrackApi;", "Lcom/oplus/drs/track/routing/ITrackApiFactory;", "getFactory$obus_sdk_release", "()Lcom/oplus/drs/track/routing/ITrackApiFactory;", "getFactory", "Lcom/oplus/drs/track/config/TrackApiRouteType;", "implType", "(Lcom/oplus/drs/track/config/TrackApiRouteType;)Lcom/oplus/drs/track/routing/ITrackApiFactory;", "Landroid/content/Context;", "context", "Lcom/oplus/drs/rom/sdk/comm/b;", "staticConfig", "Lkotlin/n;", "staticInit", "(Landroid/content/Context;Lcom/oplus/drs/rom/sdk/comm/b;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "getTrackInstanceMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "trackInstanceMap", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInit", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "init", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackApiRouter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TrackApiRouter f7871a = new TrackApiRouter();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final ConcurrentHashMap trackInstanceMap = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final AtomicBoolean init = new AtomicBoolean(false);
    public static volatile ITrackApiFactory d;

    private TrackApiRouter() {
    }

    public final ITrackApiFactory getFactory$obus_sdk_release() {
        ITrackApiFactory factory$obus_sdk_release;
        ITrackApiFactory iTrackApiFactory = d;
        if (iTrackApiFactory != null) {
            return iTrackApiFactory;
        }
        synchronized (this) {
            factory$obus_sdk_release = d;
            if (factory$obus_sdk_release == null) {
                TrackApiRouter trackApiRouter = f7871a;
                TrackRouteConfigManager.INSTANCE.getClass();
                factory$obus_sdk_release = trackApiRouter.getFactory$obus_sdk_release(TrackRouteConfigManager.a());
                d = factory$obus_sdk_release;
            }
        }
        return factory$obus_sdk_release;
    }

    public final AtomicBoolean getInit() {
        return init;
    }

    public final TrackApi getInstance(long appId) {
        ConcurrentHashMap concurrentHashMap = trackInstanceMap;
        synchronized (concurrentHashMap) {
            TrackApi trackApi = (TrackApi) concurrentHashMap.get(Long.valueOf(appId));
            if (trackApi != null) {
                return trackApi;
            }
            TrackApi trackApi2 = new TrackApi(appId);
            concurrentHashMap.put(Long.valueOf(appId), trackApi2);
            return trackApi2;
        }
    }

    public final TrackApi getInstanceForApp() {
        CopyOnWriteArrayList copyOnWriteArrayList = a.f11560a;
        return null;
    }

    public final ConcurrentHashMap<Long, TrackApi> getTrackInstanceMap() {
        return trackInstanceMap;
    }

    public final void staticInit(Context context, b staticConfig) {
        j.g(context, "context");
        j.g(staticConfig, "staticConfig");
        if (init.compareAndSet(false, true)) {
            TrackRouteConfigManager.INSTANCE.getClass();
            ITrackApiFactory factory$obus_sdk_release = getFactory$obus_sdk_release(TrackRouteConfigManager.a());
            d = factory$obus_sdk_release;
            factory$obus_sdk_release.staticInit(context, staticConfig);
        }
    }

    public final ITrackApiFactory getFactory$obus_sdk_release(TrackApiRouteType implType) {
        j.g(implType, "implType");
        int i9 = ob.a.$EnumSwitchMapping$0[implType.ordinal()];
        if (i9 == 1) {
            return TrackApiEmptyFactory.f7875a;
        }
        if (i9 == 2) {
            return RemoteTrackApiImplFactory.f7878b;
        }
        if (i9 == 3) {
            return LocalIPCTrackApiFactory.f7874b;
        }
        if (i9 == 4) {
            return DirectTrackApiFactory.f7873b;
        }
        throw new NoWhenBranchMatchedException();
    }
}
