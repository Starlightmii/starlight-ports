package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class a3 extends w2 {
    @Override // com.google.common.collect.x2
    public final x2 a(Object obj) {
        d(obj);
        return this;
    }

    @Override // com.google.common.collect.x2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final ImmutableList b() {
        this.c = true;
        return ImmutableList.asImmutableList(this.f6518a, this.f6519b);
    }
}
