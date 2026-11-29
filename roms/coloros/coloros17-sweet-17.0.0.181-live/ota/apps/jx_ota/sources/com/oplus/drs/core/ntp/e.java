package com.oplus.drs.core.ntp;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7504b;

    public e(d dVar, long j2) {
        this.f7504b = j2;
        this.f7503a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f7504b == eVar.f7504b && this.f7503a.equals(eVar.f7503a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7503a.f7501a) + (((int) this.f7504b) * 31);
    }
}
