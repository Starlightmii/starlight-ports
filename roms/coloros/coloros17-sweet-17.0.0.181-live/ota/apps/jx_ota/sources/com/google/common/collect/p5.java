package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class p5 implements h5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p5 f6457a = new p5();

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i9) {
        return new MapMakerInternalMap.StrongKeyWeakValueSegment(mapMakerInternalMap, i9);
    }

    @Override // com.google.common.collect.h5
    public final g5 b(MapMakerInternalMap.Segment segment, g5 g5Var, g5 g5Var2) {
        MapMakerInternalMap.StrongKeyWeakValueSegment strongKeyWeakValueSegment = (MapMakerInternalMap.StrongKeyWeakValueSegment) segment;
        r5 r5Var = (r5) g5Var;
        r5 r5Var2 = (r5) g5Var2;
        if (MapMakerInternalMap.Segment.isCollected(r5Var)) {
            return null;
        }
        Object obj = r5Var.f6283a;
        int i9 = r5Var.f6284b;
        r5 r5Var3 = r5Var2 == null ? new r5(obj, i9) : new q5(obj, i9, r5Var2);
        r5Var3.c = r5Var.c.a(strongKeyWeakValueSegment.queueForValues, r5Var3);
        return r5Var3;
    }

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.h5
    public final MapMakerInternalMap.Strength d() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.h5
    public final g5 e(MapMakerInternalMap.Segment segment, Object obj, int i9, g5 g5Var) {
        r5 r5Var = (r5) g5Var;
        return r5Var == null ? new r5(obj, i9) : new q5(obj, i9, r5Var);
    }

    @Override // com.google.common.collect.h5
    public final void f(MapMakerInternalMap.Segment segment, g5 g5Var, Object obj) {
        r5 r5Var = (r5) g5Var;
        d6 d6Var = r5Var.c;
        r5Var.c = new e6(((MapMakerInternalMap.StrongKeyWeakValueSegment) segment).queueForValues, obj, r5Var);
        d6Var.clear();
    }
}
