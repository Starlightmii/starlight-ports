package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class t2 extends e3 {
    @Override // com.google.common.collect.e3
    public final ImmutableMap a() {
        return d();
    }

    @Override // com.google.common.collect.e3
    public final ImmutableMap c() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // com.google.common.collect.e3
    public final e3 e(e3 e3Var) {
        super.e(e3Var);
        return this;
    }

    @Override // com.google.common.collect.e3
    public final e3 g(Object obj, Object obj2) {
        super.g(obj, obj2);
        return this;
    }

    @Override // com.google.common.collect.e3
    public final e3 h(Iterable iterable) {
        super.h(iterable);
        return this;
    }

    @Override // com.google.common.collect.e3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final ImmutableBiMap d() {
        return this.f6321b == 0 ? ImmutableBiMap.of() : new RegularImmutableBiMap(this.f6320a, this.f6321b);
    }

    public final void k(t2 t2Var) {
        super.e(t2Var);
    }

    public final void l(Object obj, Object obj2) {
        super.g(obj, obj2);
    }

    public final void m(Iterable iterable) {
        super.h(iterable);
    }
}
