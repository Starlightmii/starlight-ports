package com.oplus.drs.track.init;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f7824a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f7825b = null;
    public volatile String c = null;
    public volatile JSONObject d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile String f7826e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile zb.a f7827f = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.j.b(this.f7824a, eVar.f7824a) && kotlin.jvm.internal.j.b(this.f7825b, eVar.f7825b) && kotlin.jvm.internal.j.b(this.c, eVar.c) && kotlin.jvm.internal.j.b(this.d, eVar.d) && kotlin.jvm.internal.j.b(this.f7826e, eVar.f7826e) && kotlin.jvm.internal.j.b(this.f7827f, eVar.f7827f);
    }

    public final int hashCode() {
        return ((((((((((this.f7824a == null ? 0 : this.f7824a.hashCode()) * 31) + (this.f7825b == null ? 0 : this.f7825b.hashCode())) * 31) + (this.c == null ? 0 : this.c.hashCode())) * 31) + (this.d == null ? 0 : this.d.hashCode())) * 31) + (this.f7826e == null ? 0 : this.f7826e.hashCode())) * 31) + (this.f7827f != null ? this.f7827f.hashCode() : 0);
    }

    public final String toString() {
        return "AppState(clientId=" + this.f7824a + ", userId=" + this.f7825b + ", customClientId=" + this.c + ", customHead=" + this.d + ", feedbackRegion=" + this.f7826e + ", exceptionProcess=" + this.f7827f + ')';
    }
}
