package com.oplus.drs.track.init;

import androidx.appcompat.app.l0;
import com.oplus.drs.track.ITrackApi;
import com.oplus.drs.track.ITrackEventCallBack;
import com.oplus.drs.track.TrackConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.collections.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ITrackApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7818a;

    public a(long j2) {
        this.f7818a = j2;
    }

    public final JSONObject a(JSONObject jSONObject) {
        Object objM48constructorimpl;
        Object obj;
        if (jSONObject == null) {
            return null;
        }
        if (m.e()) {
            if (m.f7843f.contains(Long.valueOf(this.f7818a))) {
                return jSONObject;
            }
        }
        try {
            objM48constructorimpl = Result.m48constructorimpl(new JSONObject(jSONObject.toString()));
        } catch (Throwable th) {
            objM48constructorimpl = Result.m48constructorimpl(kotlin.d.a(th));
        }
        if (Result.m51exceptionOrNullimpl(objM48constructorimpl) == null) {
            obj = objM48constructorimpl;
        } else {
            com.oplus.drs.rom.sdk.comm.log.c.g("LazyDelegateTrackApi", "deep copy JSONObject failed, fallback to original ref", null, new Object[0]);
            obj = jSONObject;
        }
        return (JSONObject) obj;
    }

    public final ITrackApi b() {
        if (!m.e()) {
            return null;
        }
        long j2 = this.f7818a;
        if (m.f7843f.contains(Long.valueOf(j2))) {
            return m.g(j2);
        }
        return null;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearClientId() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.clearClientId();
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new b(0));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearCustomClientId() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.clearCustomClientId();
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new b(1));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearCustomHead() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.clearCustomHead();
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new b(4));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void clearUserId() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.clearUserId();
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new b(3));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void flush() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.flush();
        } else {
            m.h(new androidx.view.b(this, 12));
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final String getClientId() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            return iTrackApiB.getClientId();
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        e eVar = (e) f.f7828a.get(Long.valueOf(this.f7818a));
        String str = eVar != null ? eVar.f7824a : null;
        return str == null ? "" : str;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final String getCustomClientId() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            return iTrackApiB.getCustomClientId();
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        e eVar = (e) f.f7828a.get(Long.valueOf(this.f7818a));
        String str = eVar != null ? eVar.c : null;
        return str == null ? "" : str;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final JSONObject getCustomHead() {
        JSONObject customHead;
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null && (customHead = iTrackApiB.getCustomHead()) != null) {
            return customHead;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        e eVar = (e) f.f7828a.get(Long.valueOf(this.f7818a));
        JSONObject jSONObject = eVar != null ? eVar.d : null;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final zb.a getExceptionProcess() {
        zb.a exceptionProcess;
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null && (exceptionProcess = iTrackApiB.getExceptionProcess()) != null) {
            return exceptionProcess;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        e eVar = (e) f.f7828a.get(Long.valueOf(this.f7818a));
        return eVar != null ? eVar.f7827f : null;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final long getMaxCacheSize() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            return iTrackApiB.getMaxCacheSize();
        }
        return 536870912L;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void getStdId(sf.b callback) {
        kotlin.jvm.internal.j.g(callback, "callback");
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.getStdId(callback);
        } else {
            m.h(new l0(20, this, callback));
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final String getUserId() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            return iTrackApiB.getUserId();
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        e eVar = (e) f.f7828a.get(Long.valueOf(this.f7818a));
        String str = eVar != null ? eVar.f7825b : null;
        return str == null ? "" : str;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final long id() {
        return this.f7818a;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final boolean init(TrackConfig config) {
        kotlin.jvm.internal.j.g(config, "config");
        l0 l0Var = new l0(19, this, config);
        if (m.e()) {
            j.a(l0Var);
            return true;
        }
        m.h(l0Var);
        return true;
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void removeExceptionProcess() {
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.removeExceptionProcess();
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new b(2));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setClientId(String clientId) {
        kotlin.jvm.internal.j.g(clientId, "clientId");
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.setClientId(clientId);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new d(clientId, 0));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setCustomClientId(String customClientId) {
        kotlin.jvm.internal.j.g(customClientId, "customClientId");
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.setCustomClientId(customClientId);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new d(customClientId, 1));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setCustomHead(JSONObject customHead) {
        kotlin.jvm.internal.j.g(customHead, "customHead");
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.setCustomHead(customHead);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        JSONObject jSONObject = new JSONObject(customHead.toString());
        ConcurrentHashMap concurrentHashMap2 = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap2.compute(Long.valueOf(j2), new c(jSONObject, 1));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setExceptionProcess(zb.a process) {
        kotlin.jvm.internal.j.g(process, "process");
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.setExceptionProcess(process);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new c(process, 0));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setFeedBackRegion(String feedbackRegion) {
        kotlin.jvm.internal.j.g(feedbackRegion, "feedbackRegion");
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.setFeedBackRegion(feedbackRegion);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new d(feedbackRegion, 2));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void setUserId(String userId) {
        kotlin.jvm.internal.j.g(userId, "userId");
        ITrackApi iTrackApiB = b();
        if (iTrackApiB != null) {
            iTrackApiB.setUserId(userId);
            return;
        }
        ConcurrentHashMap concurrentHashMap = f.f7828a;
        long j2 = this.f7818a;
        concurrentHashMap.compute(Long.valueOf(j2), new d(userId, 3));
        m.f(j2);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        track(eventGroup, eventId, new JSONObject(), (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        trackTimerEnd(eventGroup, eventId, new JSONObject(), (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerStart(String eventGroup, String eventId) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        AtomicReference atomicReference = m.f7840a;
        m.d(new h(PendingTrackEvent$EventType.TRACK_TIMER_START, this.f7818a, eventGroup, eventId, null, null));
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, ITrackEventCallBack iTrackEventCallBack) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        track(eventGroup, eventId, new JSONObject(), iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, ITrackEventCallBack iTrackEventCallBack) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        trackTimerEnd(eventGroup, eventId, new JSONObject(), iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, JSONObject jSONObject) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        track(eventGroup, eventId, jSONObject, (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, JSONObject jSONObject) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        trackTimerEnd(eventGroup, eventId, jSONObject, (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, Map properties) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        kotlin.jvm.internal.j.g(properties, "properties");
        track(eventGroup, eventId, new JSONObject(properties), (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, Map map) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        if (map == null) {
            map = x.n0();
        }
        trackTimerEnd(eventGroup, eventId, new JSONObject(map), (ITrackEventCallBack) null);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        AtomicReference atomicReference = m.f7840a;
        m.d(new h(PendingTrackEvent$EventType.TRACK, this.f7818a, eventGroup, eventId, a(jSONObject), iTrackEventCallBack));
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        AtomicReference atomicReference = m.f7840a;
        m.d(new h(PendingTrackEvent$EventType.TRACK_TIMER_END, this.f7818a, eventGroup, eventId, a(jSONObject), iTrackEventCallBack));
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void track(String eventGroup, String eventId, Map map, ITrackEventCallBack iTrackEventCallBack) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        if (map == null) {
            map = x.n0();
        }
        track(eventGroup, eventId, new JSONObject(map), iTrackEventCallBack);
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void trackTimerEnd(String eventGroup, String eventId, Map map, ITrackEventCallBack iTrackEventCallBack) {
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        if (map == null) {
            map = x.n0();
        }
        trackTimerEnd(eventGroup, eventId, new JSONObject(map), iTrackEventCallBack);
    }
}
