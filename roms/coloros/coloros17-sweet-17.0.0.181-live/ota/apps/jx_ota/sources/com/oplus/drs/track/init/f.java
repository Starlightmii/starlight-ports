package com.oplus.drs.track.init;

import com.oplus.drs.track.ITrackApi;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f7828a = new ConcurrentHashMap();

    public static void a(long j2, sf.a aVar) {
        ConcurrentHashMap concurrentHashMap = f7828a;
        e eVar = (e) concurrentHashMap.remove(Long.valueOf(j2));
        if (eVar == null) {
            return;
        }
        ITrackApi iTrackApi = (ITrackApi) aVar.mo43invoke();
        if (iTrackApi == null) {
            concurrentHashMap.putIfAbsent(Long.valueOf(j2), eVar);
            return;
        }
        String str = eVar.f7824a;
        if (str != null) {
            iTrackApi.setClientId(str);
        }
        String str2 = eVar.f7825b;
        if (str2 != null) {
            iTrackApi.setUserId(str2);
        }
        String str3 = eVar.c;
        if (str3 != null) {
            iTrackApi.setCustomClientId(str3);
        }
        JSONObject jSONObject = eVar.d;
        if (jSONObject != null) {
            iTrackApi.setCustomHead(jSONObject);
        }
        String str4 = eVar.f7826e;
        if (str4 != null) {
            iTrackApi.setFeedBackRegion(str4);
        }
        zb.a aVar2 = eVar.f7827f;
        if (aVar2 != null) {
            iTrackApi.setExceptionProcess(aVar2);
        }
    }
}
