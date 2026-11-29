package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class j5 implements h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j5 f6402a = new j5();

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i9) {
        return new MapMakerInternalMap.StrongKeyDummyValueSegment(mapMakerInternalMap, i9);
    }

    @Override // com.google.common.collect.h5
    public final g5 b(MapMakerInternalMap.Segment segment, g5 g5Var, g5 g5Var2) {
        l5 l5Var = (l5) g5Var;
        l5 l5Var2 = (l5) g5Var2;
        Object obj = l5Var.f6283a;
        int i9 = l5Var.f6284b;
        return l5Var2 == null ? new l5(obj, i9) : new k5(obj, i9, l5Var2);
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
        l5 l5Var = (l5) g5Var;
        return l5Var == null ? new l5(obj, i9) : new k5(obj, i9, l5Var);
    }

    @Override // com.google.common.collect.h5
    public final /* bridge */ /* synthetic */ void f(MapMakerInternalMap.Segment segment, g5 g5Var, Object obj) {
    }
}
