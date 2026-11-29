package com.google.common.collect;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes.dex */
public final class b3 extends k3 {
    @Override // com.google.common.collect.k3
    public final k3 d(Object obj, Object obj2) {
        super.d(obj, obj2);
        return this;
    }

    public final ImmutableListMultimap f() {
        AbstractMap abstractMap = this.f6406a;
        return abstractMap == null ? ImmutableListMultimap.of() : ImmutableListMultimap.fromMapBuilderEntries(abstractMap.entrySet(), null);
    }

    public final void g(Object obj, Object obj2) {
        super.d(obj, obj2);
    }
}
