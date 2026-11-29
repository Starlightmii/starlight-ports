package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class z5 implements h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z5 f6565a = new z5();

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i9) {
        return new MapMakerInternalMap.WeakKeyWeakValueSegment(mapMakerInternalMap, i9);
    }

    @Override // com.google.common.collect.h5
    public final g5 b(MapMakerInternalMap.Segment segment, g5 g5Var, g5 g5Var2) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        b6 b6Var = (b6) g5Var;
        b6 b6Var2 = (b6) g5Var2;
        T t4 = b6Var.get();
        b6 b6Var3 = null;
        if (t4 != 0 && !MapMakerInternalMap.Segment.isCollected(b6Var)) {
            int i9 = b6Var.f6292a;
            b6Var3 = b6Var2 == null ? new b6(weakKeyWeakValueSegment.queueForKeys, t4, i9) : new a6(weakKeyWeakValueSegment.queueForKeys, t4, i9, b6Var2);
            b6Var3.f6285b = b6Var.f6285b.a(weakKeyWeakValueSegment.queueForValues, b6Var3);
        }
        return b6Var3;
    }

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Strength d() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.h5
    public final g5 e(MapMakerInternalMap.Segment segment, Object obj, int i9, g5 g5Var) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        b6 b6Var = (b6) g5Var;
        return b6Var == null ? new b6(weakKeyWeakValueSegment.queueForKeys, obj, i9) : new a6(weakKeyWeakValueSegment.queueForKeys, obj, i9, b6Var);
    }

    @Override // com.google.common.collect.h5
    public final void f(MapMakerInternalMap.Segment segment, g5 g5Var, Object obj) {
        b6 b6Var = (b6) g5Var;
        d6 d6Var = b6Var.f6285b;
        b6Var.f6285b = new e6(((MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForValues, obj, b6Var);
        d6Var.clear();
    }
}
