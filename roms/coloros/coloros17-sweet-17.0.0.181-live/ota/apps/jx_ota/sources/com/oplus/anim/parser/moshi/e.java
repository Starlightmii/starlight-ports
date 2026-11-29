package com.oplus.anim.parser.moshi;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinkedHashTreeMap f7345a;

    public e(LinkedHashTreeMap linkedHashTreeMap) {
        this.f7345a = linkedHashTreeMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f7345a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj instanceof Map.Entry) && this.f7345a.findByEntry((Map.Entry) obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new d(this.f7345a, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        LinkedHashTreeMap linkedHashTreeMap;
        g gVarFindByEntry;
        if (!(obj instanceof Map.Entry) || (gVarFindByEntry = (linkedHashTreeMap = this.f7345a).findByEntry((Map.Entry) obj)) == null) {
            return false;
        }
        linkedHashTreeMap.removeInternal(gVarFindByEntry, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f7345a.size;
    }
}
