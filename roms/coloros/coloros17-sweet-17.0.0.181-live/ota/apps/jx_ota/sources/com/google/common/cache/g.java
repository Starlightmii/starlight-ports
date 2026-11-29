package com.google.common.cache;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.common.base.e0 f6065o = com.google.common.base.y.B(new d());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final j f6066p = new j(0, 0, 0, 0, 0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f6067q = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6069b;
    public long c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v0 f6070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LocalCache$Strength f6071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LocalCache$Strength f6072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f6074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.common.base.n f6075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.common.base.n f6076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public s0 f6077l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.common.base.h0 f6078m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.common.base.e0 f6079n;

    public final void a() {
        if (this.f6070e == null) {
            com.google.common.base.y.p("maximumWeight requires weigher", this.d == -1);
        } else if (this.f6068a) {
            com.google.common.base.y.p("weigher requires maximumWeight", this.d != -1);
        } else if (this.d == -1) {
            f.f6059a.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public final String toString() {
        com.coui.appcompat.poplist.d dVarE = com.google.common.base.y.E(this);
        int i9 = this.f6069b;
        if (i9 != -1) {
            dVarE.a(i9, "concurrencyLevel");
        }
        long j2 = this.c;
        if (j2 != -1) {
            dVarE.d("maximumSize", j2);
        }
        long j3 = this.d;
        if (j3 != -1) {
            dVarE.d("maximumWeight", j3);
        }
        if (this.f6073h != -1) {
            dVarE.b(androidx.view.e.n(new StringBuilder(), this.f6073h, "ns"), "expireAfterWrite");
        }
        if (this.f6074i != -1) {
            dVarE.b(androidx.view.e.n(new StringBuilder(), this.f6074i, "ns"), "expireAfterAccess");
        }
        LocalCache$Strength localCache$Strength = this.f6071f;
        if (localCache$Strength != null) {
            dVarE.b(com.google.common.base.y.D(localCache$Strength.toString()), "keyStrength");
        }
        LocalCache$Strength localCache$Strength2 = this.f6072g;
        if (localCache$Strength2 != null) {
            dVarE.b(com.google.common.base.y.D(localCache$Strength2.toString()), "valueStrength");
        }
        if (this.f6075j != null) {
            com.google.common.reflect.w wVar = new com.google.common.reflect.w(3);
            ((com.google.common.reflect.w) dVarE.f3968e).d = wVar;
            dVarE.f3968e = wVar;
            wVar.f6708b = "keyEquivalence";
        }
        if (this.f6076k != null) {
            com.google.common.reflect.w wVar2 = new com.google.common.reflect.w(3);
            ((com.google.common.reflect.w) dVarE.f3968e).d = wVar2;
            dVarE.f3968e = wVar2;
            wVar2.f6708b = "valueEquivalence";
        }
        if (this.f6077l != null) {
            com.google.common.reflect.w wVar3 = new com.google.common.reflect.w(3);
            ((com.google.common.reflect.w) dVarE.f3968e).d = wVar3;
            dVarE.f3968e = wVar3;
            wVar3.f6708b = "removalListener";
        }
        return dVarE.toString();
    }
}
