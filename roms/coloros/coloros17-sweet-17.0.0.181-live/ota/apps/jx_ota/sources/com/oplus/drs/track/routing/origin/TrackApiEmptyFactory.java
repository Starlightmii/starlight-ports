package com.oplus.drs.track.routing.origin;

import android.content.Context;
import com.oplus.drs.rom.sdk.comm.b;
import com.oplus.drs.rom.sdk.comm.log.c;
import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.routing.ITrackApiFactory;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/drs/track/routing/origin/TrackApiEmptyFactory;", "Lcom/oplus/drs/track/routing/ITrackApiFactory;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/drs/rom/sdk/comm/b;", "staticConfig", "Lkotlin/n;", "staticInit", "(Landroid/content/Context;Lcom/oplus/drs/rom/sdk/comm/b;)V", "", "appId", "Lcom/oplus/drs/track/ITrackApi;", "getInstance", "(J)Lcom/oplus/drs/track/ITrackApi;", "getInstanceForApp", "()Lcom/oplus/drs/track/ITrackApi;", "Ljava/util/concurrent/ConcurrentHashMap;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "getMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "map", "obus-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TrackApiEmptyFactory implements ITrackApiFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TrackApiEmptyFactory f7875a = new TrackApiEmptyFactory();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final ConcurrentHashMap map = new ConcurrentHashMap();

    private TrackApiEmptyFactory() {
    }

    @Override // com.oplus.drs.track.routing.ITrackApiFactory
    public ITrackApi getInstance(long appId) {
        ConcurrentHashMap concurrentHashMap = map;
        synchronized (concurrentHashMap) {
            ITrackApi iTrackApi = (ITrackApi) concurrentHashMap.get(Long.valueOf(appId));
            if (iTrackApi != null) {
                return iTrackApi;
            }
            a aVar = new a();
            concurrentHashMap.put(Long.valueOf(appId), aVar);
            return aVar;
        }
    }

    @Override // com.oplus.drs.track.routing.ITrackApiFactory
    public ITrackApi getInstanceForApp() {
        CopyOnWriteArrayList copyOnWriteArrayList = mb.a.f11560a;
        return getInstance(0L);
    }

    public final ConcurrentHashMap<Long, ITrackApi> getMap() {
        return map;
    }

    @Override // com.oplus.drs.track.routing.ITrackApiFactory
    public void staticInit(Context context, b staticConfig) {
        j.g(context, "context");
        j.g(staticConfig, "staticConfig");
        c.f("empty", "empty staticInit", new Object[0]);
    }
}
