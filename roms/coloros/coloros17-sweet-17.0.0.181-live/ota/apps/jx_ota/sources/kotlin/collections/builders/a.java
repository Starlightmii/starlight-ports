package kotlin.collections.builders;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListBuilder.BuilderSubList f10858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10859b;
    public int c;
    public int d;

    public a(ListBuilder.BuilderSubList list, int i9) {
        kotlin.jvm.internal.j.g(list, "list");
        this.f10858a = list;
        this.f10859b = i9;
        this.c = -1;
        this.d = ((AbstractList) list).modCount;
    }

    public final void a() {
        if (((AbstractList) this.f10858a.root).modCount != this.d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i9 = this.f10859b;
        this.f10859b = i9 + 1;
        ListBuilder.BuilderSubList builderSubList = this.f10858a;
        builderSubList.add(i9, obj);
        this.c = -1;
        this.d = ((AbstractList) builderSubList).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f10859b < this.f10858a.length;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10859b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i9 = this.f10859b;
        ListBuilder.BuilderSubList builderSubList = this.f10858a;
        if (i9 >= builderSubList.length) {
            throw new NoSuchElementException();
        }
        int i10 = this.f10859b;
        this.f10859b = i10 + 1;
        this.c = i10;
        return builderSubList.backing[builderSubList.offset + this.c];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10859b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i9 = this.f10859b;
        if (i9 <= 0) {
            throw new NoSuchElementException();
        }
        int i10 = i9 - 1;
        this.f10859b = i10;
        this.c = i10;
        ListBuilder.BuilderSubList builderSubList = this.f10858a;
        return builderSubList.backing[builderSubList.offset + this.c];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10859b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i9 = this.c;
        if (i9 == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        ListBuilder.BuilderSubList builderSubList = this.f10858a;
        builderSubList.remove(i9);
        this.f10859b = this.c;
        this.c = -1;
        this.d = ((AbstractList) builderSubList).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i9 = this.c;
        if (i9 == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        this.f10858a.set(i9, obj);
    }
}
