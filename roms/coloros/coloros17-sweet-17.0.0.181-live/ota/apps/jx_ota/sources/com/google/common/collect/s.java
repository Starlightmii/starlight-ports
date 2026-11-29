package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class s extends q implements List {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractMapBasedMultimap f6483f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, List list, q qVar) {
        super(abstractMapBasedMultimap, obj, list, qVar);
        this.f6483f = abstractMapBasedMultimap;
    }

    @Override // java.util.List
    public final void add(int i9, Object obj) {
        b();
        boolean zIsEmpty = this.f6460b.isEmpty();
        ((List) this.f6460b).add(i9, obj);
        AbstractMapBasedMultimap.access$208(this.f6483f);
        if (zIsEmpty) {
            a();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i9, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f6460b).addAll(i9, collection);
        if (zAddAll) {
            AbstractMapBasedMultimap.access$212(this.f6483f, this.f6460b.size() - size);
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i9) {
        b();
        return ((List) this.f6460b).get(i9);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        return ((List) this.f6460b).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        return ((List) this.f6460b).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        b();
        return new r(this);
    }

    @Override // java.util.List
    public final Object remove(int i9) {
        b();
        Object objRemove = ((List) this.f6460b).remove(i9);
        AbstractMapBasedMultimap.access$210(this.f6483f);
        h();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i9, Object obj) {
        b();
        return ((List) this.f6460b).set(i9, obj);
    }

    @Override // java.util.List
    public final List subList(int i9, int i10) {
        b();
        List listSubList = ((List) this.f6460b).subList(i9, i10);
        q qVar = this.c;
        if (qVar == null) {
            qVar = this;
        }
        return this.f6483f.wrapList(this.f6459a, listSubList, qVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i9) {
        b();
        return new r(this, i9);
    }
}
