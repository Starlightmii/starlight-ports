package com.oplus.drs.track.impl;

import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.routing.ITrackApiFactory;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ITrackApiFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f7802a = new ConcurrentHashMap();

    public abstract ITrackApi createTrackApi(long j2);

    @Override // com.oplus.drs.track.routing.ITrackApiFactory
    public ITrackApi getInstance(long j2) {
        ConcurrentHashMap concurrentHashMap = this.f7802a;
        Long lValueOf = Long.valueOf(j2);
        Object obj = concurrentHashMap.get(lValueOf);
        if (obj == null) {
            ITrackApi iTrackApiCreateTrackApi = createTrackApi(j2);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, iTrackApiCreateTrackApi);
            obj = objPutIfAbsent == null ? iTrackApiCreateTrackApi : objPutIfAbsent;
        }
        j.f(obj, "instanceCache.getOrPut(a…TrackApi(appId)\n        }");
        return (ITrackApi) obj;
    }

    @Override // com.oplus.drs.track.routing.ITrackApiFactory
    public ITrackApi getInstanceForApp() {
        CopyOnWriteArrayList copyOnWriteArrayList = mb.a.f11560a;
        return null;
    }
}
