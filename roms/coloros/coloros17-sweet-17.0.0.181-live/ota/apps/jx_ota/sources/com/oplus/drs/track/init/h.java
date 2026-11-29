package com.oplus.drs.track.init;

import android.os.SystemClock;
import com.oplus.drs.track.ITrackEventCallBack;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingTrackEvent$EventType f7831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7832b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONObject f7833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ITrackEventCallBack f7834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7835g;

    public h(PendingTrackEvent$EventType type, long j2, String eventGroup, String eventId, JSONObject jSONObject, ITrackEventCallBack iTrackEventCallBack) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        kotlin.jvm.internal.j.g(type, "type");
        kotlin.jvm.internal.j.g(eventGroup, "eventGroup");
        kotlin.jvm.internal.j.g(eventId, "eventId");
        this.f7831a = type;
        this.f7832b = j2;
        this.c = eventGroup;
        this.d = eventId;
        this.f7833e = jSONObject;
        this.f7834f = iTrackEventCallBack;
        this.f7835g = jElapsedRealtime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f7831a == hVar.f7831a && this.f7832b == hVar.f7832b && kotlin.jvm.internal.j.b(this.c, hVar.c) && kotlin.jvm.internal.j.b(this.d, hVar.d) && kotlin.jvm.internal.j.b(this.f7833e, hVar.f7833e) && kotlin.jvm.internal.j.b(this.f7834f, hVar.f7834f) && this.f7835g == hVar.f7835g;
    }

    public final int hashCode() {
        int iB = dc.a.b(dc.a.b((Long.hashCode(this.f7832b) + (this.f7831a.hashCode() * 31)) * 31, 31, this.c), 31, this.d);
        JSONObject jSONObject = this.f7833e;
        int iHashCode = (iB + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        ITrackEventCallBack iTrackEventCallBack = this.f7834f;
        return Long.hashCode(this.f7835g) + ((iHashCode + (iTrackEventCallBack != null ? iTrackEventCallBack.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PendingTrackEvent(type=" + this.f7831a + ", appId=" + this.f7832b + ", eventGroup=" + this.c + ", eventId=" + this.d + ", properties=" + this.f7833e + ", callback=" + this.f7834f + ", enqueueElapsedMs=" + this.f7835g + ')';
    }
}
