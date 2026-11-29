package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v3 extends k3 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.k3
    public final int b(ImmutableCollection immutableCollection) {
        if (immutableCollection instanceof Set) {
            return Math.max(4, ((Set) immutableCollection).size());
        }
        return 4;
    }

    @Override // com.google.common.collect.k3
    public final x2 c(int i9) {
        return ImmutableSet.builderWithExpectedSize(i9);
    }

    @Override // com.google.common.collect.k3
    public final k3 d(Object obj, Object obj2) {
        super.d(obj, obj2);
        return this;
    }

    public final ImmutableSetMultimap f() {
        AbstractMap abstractMap = this.f6406a;
        return abstractMap == null ? ImmutableSetMultimap.of() : ImmutableSetMultimap.fromMapBuilderEntries(abstractMap.entrySet(), null);
    }

    public final void g(Object obj, Object obj2) {
        super.d(obj, obj2);
    }
}
