package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class u extends q implements Set {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f6500f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, Set set) {
        super(abstractMapBasedMultimap, obj, set, null);
        this.f6500f = abstractMapBasedMultimap;
    }

    @Override // com.google.common.collect.q, java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zV = u6.V((Set) this.f6460b, collection);
        if (zV) {
            AbstractMapBasedMultimap.access$212(this.f6500f, this.f6460b.size() - size);
            h();
        }
        return zV;
    }
}
