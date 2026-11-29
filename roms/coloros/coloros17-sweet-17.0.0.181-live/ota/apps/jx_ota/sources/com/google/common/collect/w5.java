package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class w5 implements h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w5 f6525a = new w5();

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i9) {
        return new MapMakerInternalMap.WeakKeyStrongValueSegment(mapMakerInternalMap, i9);
    }

    @Override // com.google.common.collect.h5
    public final g5 b(MapMakerInternalMap.Segment segment, g5 g5Var, g5 g5Var2) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        y5 y5Var = (y5) g5Var;
        y5 y5Var2 = (y5) g5Var2;
        T t4 = y5Var.get();
        if (t4 == 0) {
            return null;
        }
        int i9 = y5Var.f6292a;
        y5 y5Var3 = y5Var2 == null ? new y5(weakKeyStrongValueSegment.queueForKeys, t4, i9) : new x5(weakKeyStrongValueSegment.queueForKeys, t4, i9, y5Var2);
        y5Var3.f6549b = y5Var.f6549b;
        return y5Var3;
    }

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Strength d() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.h5
    public final g5 e(MapMakerInternalMap.Segment segment, Object obj, int i9, g5 g5Var) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        y5 y5Var = (y5) g5Var;
        return y5Var == null ? new y5(weakKeyStrongValueSegment.queueForKeys, obj, i9) : new x5(weakKeyStrongValueSegment.queueForKeys, obj, i9, y5Var);
    }

    @Override // com.google.common.collect.h5
    public final void f(MapMakerInternalMap.Segment segment, g5 g5Var, Object obj) {
        ((y5) g5Var).f6549b = obj;
    }
}
