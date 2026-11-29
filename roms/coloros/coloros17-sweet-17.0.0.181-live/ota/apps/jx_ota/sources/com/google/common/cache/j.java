package com.google.common.cache;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6087b;
    public final long c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6089f;

    public j(long j2, long j3, long j4, long j10, long j11, long j12) {
        com.google.common.base.y.g(j2 >= 0);
        com.google.common.base.y.g(j3 >= 0);
        com.google.common.base.y.g(j4 >= 0);
        com.google.common.base.y.g(j10 >= 0);
        com.google.common.base.y.g(j11 >= 0);
        com.google.common.base.y.g(j12 >= 0);
        this.f6086a = j2;
        this.f6087b = j3;
        this.c = j4;
        this.d = j10;
        this.f6088e = j11;
        this.f6089f = j12;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f6086a == jVar.f6086a && this.f6087b == jVar.f6087b && this.c == jVar.c && this.d == jVar.d && this.f6088e == jVar.f6088e && this.f6089f == jVar.f6089f;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f6086a), Long.valueOf(this.f6087b), Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.f6088e), Long.valueOf(this.f6089f));
    }

    public final String toString() {
        com.coui.appcompat.poplist.d dVarE = com.google.common.base.y.E(this);
        dVarE.d("hitCount", this.f6086a);
        dVarE.d("missCount", this.f6087b);
        dVarE.d("loadSuccessCount", this.c);
        dVarE.d("loadExceptionCount", this.d);
        dVarE.d("totalLoadTime", this.f6088e);
        dVarE.d("evictionCount", this.f6089f);
        return dVarE.toString();
    }
}
