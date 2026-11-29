package com.oplus.drs.core.upload;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7544e = new a(AppServerDirectiveStore$DirectiveType.NONE, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppServerDirectiveStore$DirectiveType f7545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7546b;
    public final long c;
    public final int d;

    public a(AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType, long j2, long j3, int i9) {
        this.f7545a = appServerDirectiveStore$DirectiveType;
        this.f7546b = Math.max(0L, j2);
        this.c = Math.max(0L, j3);
        this.d = Math.max(0, i9);
    }

    public final boolean a() {
        return this.f7545a != AppServerDirectiveStore$DirectiveType.NONE && this.c > 0;
    }
}
