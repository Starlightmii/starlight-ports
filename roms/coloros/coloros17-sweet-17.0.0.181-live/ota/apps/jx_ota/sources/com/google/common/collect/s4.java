package com.google.common.collect;

import java.util.AbstractSequentialList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class s4 extends AbstractSequentialList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f6489b;

    public /* synthetic */ s4(LinkedListMultimap linkedListMultimap, int i9) {
        this.f6488a = i9;
        this.f6489b = linkedListMultimap;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i9) {
        switch (this.f6488a) {
            case 0:
                return new w4(this.f6489b, i9);
            default:
                w4 w4Var = new w4(this.f6489b, i9);
                return new t4(w4Var, w4Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.f6488a) {
            case 0:
                break;
        }
        return this.f6489b.f6224i;
    }
}
