package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
public final class j3 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h9 f6398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h9 f6399b = i4.d;

    public j3(ImmutableMultimap immutableMultimap) {
        this.f6398a = immutableMultimap.map.values().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6399b.hasNext() || this.f6398a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f6399b.hasNext()) {
            this.f6399b = ((ImmutableCollection) this.f6398a.next()).iterator();
        }
        return this.f6399b.next();
    }
}
