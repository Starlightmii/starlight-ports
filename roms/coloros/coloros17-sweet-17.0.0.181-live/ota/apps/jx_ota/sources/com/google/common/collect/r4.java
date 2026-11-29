package com.google.common.collect;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class r4 extends AbstractSequentialList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f6480b;

    public r4(LinkedListMultimap linkedListMultimap, Object obj) {
        this.f6479a = obj;
        this.f6480b = linkedListMultimap;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i9) {
        return new x4(this.f6480b, this.f6479a, i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        v4 v4Var = (v4) this.f6480b.f6223h.get(this.f6479a);
        if (v4Var == null) {
            return 0;
        }
        return v4Var.c;
    }
}
