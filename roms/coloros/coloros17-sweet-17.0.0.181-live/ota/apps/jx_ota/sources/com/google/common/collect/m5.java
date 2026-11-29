package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class m5 implements h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m5 f6427a = new m5();

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i9) {
        return new MapMakerInternalMap.StrongKeyStrongValueSegment(mapMakerInternalMap, i9);
    }

    @Override // com.google.common.collect.h5
    public final g5 b(MapMakerInternalMap.Segment segment, g5 g5Var, g5 g5Var2) {
        o5 o5Var = (o5) g5Var;
        o5 o5Var2 = (o5) g5Var2;
        Object obj = o5Var.f6283a;
        int i9 = o5Var.f6284b;
        o5 o5Var3 = o5Var2 == null ? new o5(obj, i9) : new n5(obj, i9, o5Var2);
        o5Var3.c = o5Var.c;
        return o5Var3;
    }

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Strength d() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.h5
    public final g5 e(MapMakerInternalMap.Segment segment, Object obj, int i9, g5 g5Var) {
        o5 o5Var = (o5) g5Var;
        return o5Var == null ? new o5(obj, i9) : new n5(obj, i9, o5Var);
    }

    @Override // com.google.common.collect.h5
    public final void f(MapMakerInternalMap.Segment segment, g5 g5Var, Object obj) {
        ((o5) g5Var).c = obj;
    }
}
