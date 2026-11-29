package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class d0 extends j6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6301b;
    public final /* synthetic */ a7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(a7 a7Var, int i9) {
        super(2);
        this.f6301b = i9;
        this.c = a7Var;
    }

    @Override // com.google.common.collect.j6
    public a7 b() {
        switch (this.f6301b) {
            case 0:
                return (e0) this.c;
            default:
                return (j0) this.c;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f6301b) {
            case 0:
                return ((e0) this.c).entryIterator();
            default:
                return ((j0) this.c).d.descendingEntryIterator();
        }
    }

    @Override // com.google.common.collect.j6, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f6301b) {
            case 0:
                return ((e0) this.c).distinctElements();
            default:
                return ((j0) this.c).d.entrySet().size();
        }
    }
}
