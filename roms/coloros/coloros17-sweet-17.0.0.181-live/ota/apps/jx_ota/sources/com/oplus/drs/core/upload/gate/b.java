package com.oplus.drs.core.upload.gate;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7575b;

    public b(long j2, int i9) {
        this.f7574a = j2;
        this.f7575b = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f7574a == bVar.f7574a && this.f7575b == bVar.f7575b;
    }

    public final int hashCode() {
        long j2 = this.f7574a;
        return (((int) (j2 ^ (j2 >>> 32))) * 31) + this.f7575b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChannelGateState{lastSuccessMs=");
        sb2.append(this.f7574a);
        sb2.append(", compRemain=");
        return dc.a.g(sb2, this.f7575b, '}');
    }
}
