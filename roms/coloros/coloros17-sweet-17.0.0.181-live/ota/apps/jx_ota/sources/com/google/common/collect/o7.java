package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class o7 extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparable f6447b;
    public final /* synthetic */ RegularContiguousSet c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(RegularContiguousSet regularContiguousSet, Comparable comparable) {
        super(comparable);
        this.c = regularContiguousSet;
        this.f6447b = regularContiguousSet.first();
    }

    @Override // com.google.common.collect.i0
    public final Object a(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (RegularContiguousSet.access$000(comparable, this.f6447b)) {
            return null;
        }
        return this.c.domain.previous(comparable);
    }
}
