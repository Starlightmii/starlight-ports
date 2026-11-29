package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class n4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f6430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedHashMultimap.ValueEntry f6431b;
    public final /* synthetic */ LinkedHashMultimap c;

    public n4(LinkedHashMultimap linkedHashMultimap) {
        this.c = linkedHashMultimap;
        this.f6430a = linkedHashMultimap.f6220h.f6443a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6430a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        LinkedHashMultimap.ValueEntry valueEntry = this.f6430a;
        if (valueEntry == null) {
            throw new NoSuchElementException();
        }
        this.f6431b = valueEntry;
        this.f6430a = valueEntry.successorInMultimap;
        return valueEntry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.y.p("no calls to next() since the last call to remove()", this.f6431b != null);
        this.c.remove(this.f6431b.getKey(), this.f6431b.getValue());
        this.f6431b = null;
    }
}
