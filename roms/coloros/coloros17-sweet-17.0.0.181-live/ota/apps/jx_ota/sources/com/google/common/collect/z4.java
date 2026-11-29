package com.google.common.collect;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public final class z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6562b = -1;
    public int c = -1;
    public MapMakerInternalMap.Strength d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MapMakerInternalMap.Strength f6563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.common.base.n f6564f;

    public final MapMakerInternalMap.Strength a() {
        return (MapMakerInternalMap.Strength) com.google.common.base.y.w(this.d, MapMakerInternalMap.Strength.STRONG);
    }

    public final MapMakerInternalMap.Strength b() {
        return (MapMakerInternalMap.Strength) com.google.common.base.y.w(this.f6563e, MapMakerInternalMap.Strength.STRONG);
    }

    public final ConcurrentMap c() {
        if (this.f6561a) {
            return MapMakerInternalMap.create(this);
        }
        int i9 = this.f6562b;
        if (i9 == -1) {
            i9 = 16;
        }
        int i10 = this.c;
        if (i10 == -1) {
            i10 = 4;
        }
        return new ConcurrentHashMap(i9, 0.75f, i10);
    }

    public final void d(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.d;
        com.google.common.base.y.s(strength2 == null, "Key strength was already set to %s", strength2);
        strength.getClass();
        this.d = strength;
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f6561a = true;
        }
    }

    public final void e() {
        d(MapMakerInternalMap.Strength.WEAK);
    }

    public final String toString() {
        com.coui.appcompat.poplist.d dVarE = com.google.common.base.y.E(this);
        int i9 = this.f6562b;
        if (i9 != -1) {
            dVarE.a(i9, "initialCapacity");
        }
        int i10 = this.c;
        if (i10 != -1) {
            dVarE.a(i10, "concurrencyLevel");
        }
        MapMakerInternalMap.Strength strength = this.d;
        if (strength != null) {
            dVarE.b(com.google.common.base.y.D(strength.toString()), "keyStrength");
        }
        MapMakerInternalMap.Strength strength2 = this.f6563e;
        if (strength2 != null) {
            dVarE.b(com.google.common.base.y.D(strength2.toString()), "valueStrength");
        }
        if (this.f6564f != null) {
            com.google.common.reflect.w wVar = new com.google.common.reflect.w(3);
            ((com.google.common.reflect.w) dVarE.f3968e).d = wVar;
            dVarE.f3968e = wVar;
            wVar.f6708b = "keyEquivalence";
        }
        return dVarE.toString();
    }
}
