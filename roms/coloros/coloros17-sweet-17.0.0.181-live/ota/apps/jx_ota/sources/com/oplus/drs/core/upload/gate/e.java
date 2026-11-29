package com.oplus.drs.core.upload.gate;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7581b;
    public final boolean c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7583f;

    public e(boolean z10, boolean z11, boolean z12, long j2, long j3, long j4) {
        this.f7580a = z10;
        this.f7581b = z11;
        this.c = z12;
        this.d = j2;
        this.f7582e = j3;
        this.f7583f = j4;
    }

    public final String toString() {
        return "EnvSnapshot{net=" + this.f7580a + ", normalOk=" + this.f7581b + ", rtOk=" + this.c + "}";
    }
}
