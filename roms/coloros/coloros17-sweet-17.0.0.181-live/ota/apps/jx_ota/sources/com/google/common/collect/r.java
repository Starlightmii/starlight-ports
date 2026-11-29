package com.google.common.collect;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class r extends i implements ListIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f6473e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super(sVar);
        this.f6473e = sVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        s sVar = this.f6473e;
        boolean zIsEmpty = sVar.isEmpty();
        c().add(obj);
        AbstractMapBasedMultimap.access$208(sVar.f6483f);
        if (zIsEmpty) {
            sVar.a();
        }
    }

    public final ListIterator c() {
        a();
        return (ListIterator) this.f6382b;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return c().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return c().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return c().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return c().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        c().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, int i9) {
        super(sVar, ((List) sVar.f6460b).listIterator(i9));
        this.f6473e = sVar;
    }
}
