package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class t5 implements h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t5 f6499a = new t5();

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i9) {
        return new MapMakerInternalMap.WeakKeyDummyValueSegment(mapMakerInternalMap, i9);
    }

    @Override // com.google.common.collect.h5
    public final g5 b(MapMakerInternalMap.Segment segment, g5 g5Var, g5 g5Var2) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        v5 v5Var = (v5) g5Var;
        v5 v5Var2 = (v5) g5Var2;
        T t4 = v5Var.get();
        if (t4 == 0) {
            return null;
        }
        int i9 = v5Var.f6292a;
        return v5Var2 == null ? new v5(weakKeyDummyValueSegment.queueForKeys, t4, i9) : new u5(weakKeyDummyValueSegment.queueForKeys, t4, i9, v5Var2);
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
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        v5 v5Var = (v5) g5Var;
        return v5Var == null ? new v5(weakKeyDummyValueSegment.queueForKeys, obj, i9) : new u5(weakKeyDummyValueSegment.queueForKeys, obj, i9, v5Var);
    }

    @Override // com.google.common.collect.h5
    public final /* bridge */ /* synthetic */ void f(MapMakerInternalMap.Segment segment, g5 g5Var, Object obj) {
    }
}
