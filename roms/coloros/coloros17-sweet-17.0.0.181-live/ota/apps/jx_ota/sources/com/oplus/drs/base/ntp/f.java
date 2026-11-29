package com.oplus.drs.base.ntp;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f7385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7386b;

    public f(e eVar, long j2) {
        this.f7386b = j2;
        this.f7385a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f7386b == fVar.f7386b && this.f7385a.equals(fVar.f7385a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7385a.f7383a) + (((int) this.f7386b) * 31);
    }
}
