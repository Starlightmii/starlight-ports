package com.coui.animatekit.core.calculator;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f3085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3086b;

    public /* synthetic */ b() {
        this(null, 0L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.b(this.f3085a, bVar.f3085a) && this.f3086b == bVar.f3086b;
    }

    public final int hashCode() {
        Float f3 = this.f3085a;
        return Long.hashCode(this.f3086b) + ((f3 == null ? 0 : f3.hashCode()) * 31);
    }

    public final String toString() {
        return "SpringBlendConfig(initialResponse=" + this.f3085a + ", blendDurationNanos=" + this.f3086b + ")";
    }

    public b(Float f3, long j2) {
        this.f3085a = f3;
        this.f3086b = j2;
    }
}
