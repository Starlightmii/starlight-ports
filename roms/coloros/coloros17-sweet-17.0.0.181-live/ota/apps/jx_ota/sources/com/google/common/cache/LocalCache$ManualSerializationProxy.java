package com.google.common.cache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
class LocalCache$ManualSerializationProxy<K, V> extends k implements Serializable {
    private static final long serialVersionUID = 1;
    final int concurrencyLevel;
    transient c delegate;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final com.google.common.base.n keyEquivalence;
    final LocalCache$Strength keyStrength;
    final i loader;
    final long maxWeight;
    final s0 removalListener;
    final com.google.common.base.h0 ticker;
    final com.google.common.base.n valueEquivalence;
    final LocalCache$Strength valueStrength;
    final v0 weigher;

    public LocalCache$ManualSerializationProxy(m0 m0Var) {
        this.keyStrength = m0Var.f6098g;
        this.valueStrength = m0Var.f6099h;
        this.keyEquivalence = m0Var.f6096e;
        this.valueEquivalence = m0Var.f6097f;
        this.expireAfterWriteNanos = m0Var.f6103r;
        this.expireAfterAccessNanos = m0Var.f6102p;
        this.maxWeight = m0Var.f6100i;
        this.weigher = m0Var.f6101j;
        this.concurrencyLevel = m0Var.d;
        this.removalListener = m0Var.f6105t;
        com.google.common.base.g0 g0Var = com.google.common.base.h0.f6027a;
        com.google.common.base.h0 h0Var = m0Var.f6106u;
        this.ticker = (h0Var == g0Var || h0Var == g.f6067q) ? null : h0Var;
        this.loader = m0Var.x;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        g gVarRecreateCacheBuilder = recreateCacheBuilder();
        gVarRecreateCacheBuilder.a();
        this.delegate = new LocalCache$LocalManualCache(gVarRecreateCacheBuilder);
    }

    private Object readResolve() {
        return this.delegate;
    }

    public g recreateCacheBuilder() {
        g gVar = new g();
        gVar.f6068a = true;
        gVar.f6069b = -1;
        gVar.c = -1L;
        gVar.d = -1L;
        gVar.f6073h = -1L;
        gVar.f6074i = -1L;
        gVar.f6079n = g.f6065o;
        LocalCache$Strength localCache$Strength = this.keyStrength;
        LocalCache$Strength localCache$Strength2 = gVar.f6071f;
        com.google.common.base.y.s(localCache$Strength2 == null, "Key strength was already set to %s", localCache$Strength2);
        localCache$Strength.getClass();
        gVar.f6071f = localCache$Strength;
        LocalCache$Strength localCache$Strength3 = this.valueStrength;
        LocalCache$Strength localCache$Strength4 = gVar.f6072g;
        com.google.common.base.y.s(localCache$Strength4 == null, "Value strength was already set to %s", localCache$Strength4);
        localCache$Strength3.getClass();
        gVar.f6072g = localCache$Strength3;
        com.google.common.base.n nVar = this.keyEquivalence;
        com.google.common.base.n nVar2 = gVar.f6075j;
        com.google.common.base.y.s(nVar2 == null, "key equivalence was already set to %s", nVar2);
        nVar.getClass();
        gVar.f6075j = nVar;
        com.google.common.base.n nVar3 = this.valueEquivalence;
        com.google.common.base.n nVar4 = gVar.f6076k;
        com.google.common.base.y.s(nVar4 == null, "value equivalence was already set to %s", nVar4);
        nVar3.getClass();
        gVar.f6076k = nVar3;
        int i9 = this.concurrencyLevel;
        int i10 = gVar.f6069b;
        com.google.common.base.y.o("concurrency level was already set to %s", i10, i10 == -1);
        com.google.common.base.y.g(i9 > 0);
        gVar.f6069b = i9;
        s0 s0Var = this.removalListener;
        com.google.common.base.y.q(gVar.f6077l == null);
        s0Var.getClass();
        gVar.f6077l = s0Var;
        gVar.f6068a = false;
        long j2 = this.expireAfterWriteNanos;
        if (j2 > 0) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long j3 = gVar.f6073h;
            com.google.common.base.y.r(j3 == -1, "expireAfterWrite was already set to %s ns", j3);
            if (j2 < 0) {
                throw new IllegalArgumentException(com.google.common.base.y.y("duration cannot be negative: %s %s", Long.valueOf(j2), timeUnit));
            }
            gVar.f6073h = timeUnit.toNanos(j2);
        }
        long j4 = this.expireAfterAccessNanos;
        if (j4 > 0) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            long j10 = gVar.f6074i;
            com.google.common.base.y.r(j10 == -1, "expireAfterAccess was already set to %s ns", j10);
            if (j4 < 0) {
                throw new IllegalArgumentException(com.google.common.base.y.y("duration cannot be negative: %s %s", Long.valueOf(j4), timeUnit2));
            }
            gVar.f6074i = timeUnit2.toNanos(j4);
        }
        v0 v0Var = this.weigher;
        if (v0Var != CacheBuilder$OneWeigher.INSTANCE) {
            com.google.common.base.y.q(gVar.f6070e == null);
            if (gVar.f6068a) {
                long j11 = gVar.c;
                com.google.common.base.y.r(j11 == -1, "weigher can not be combined with maximum size (%s provided)", j11);
            }
            v0Var.getClass();
            gVar.f6070e = v0Var;
            long j12 = this.maxWeight;
            if (j12 != -1) {
                long j13 = gVar.d;
                com.google.common.base.y.r(j13 == -1, "maximum weight was already set to %s", j13);
                long j14 = gVar.c;
                com.google.common.base.y.r(j14 == -1, "maximum size was already set to %s", j14);
                com.google.common.base.y.f("maximum weight must not be negative", j12 >= 0);
                gVar.d = j12;
            }
        } else {
            long j15 = this.maxWeight;
            if (j15 != -1) {
                long j16 = gVar.c;
                com.google.common.base.y.r(j16 == -1, "maximum size was already set to %s", j16);
                long j17 = gVar.d;
                com.google.common.base.y.r(j17 == -1, "maximum weight was already set to %s", j17);
                com.google.common.base.y.p("maximum size can not be combined with weigher", gVar.f6070e == null);
                com.google.common.base.y.f("maximum size must not be negative", j15 >= 0);
                gVar.c = j15;
            }
        }
        com.google.common.base.h0 h0Var = this.ticker;
        if (h0Var != null) {
            com.google.common.base.y.q(gVar.f6078m == null);
            gVar.f6078m = h0Var;
        }
        return gVar;
    }

    @Override // com.google.common.collect.i2
    public c delegate() {
        return this.delegate;
    }
}
