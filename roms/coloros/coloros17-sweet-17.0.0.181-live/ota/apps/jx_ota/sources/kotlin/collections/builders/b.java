package kotlin.collections.builders;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListBuilder f10860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10861b;
    public int c;
    public int d;

    public b(ListBuilder list, int i9) {
        kotlin.jvm.internal.j.g(list, "list");
        this.f10860a = list;
        this.f10861b = i9;
        this.c = -1;
        this.d = ((AbstractList) list).modCount;
    }

    public final void a() {
        if (((AbstractList) this.f10860a).modCount != this.d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i9 = this.f10861b;
        this.f10861b = i9 + 1;
        ListBuilder listBuilder = this.f10860a;
        listBuilder.add(i9, obj);
        this.c = -1;
        this.d = ((AbstractList) listBuilder).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f10861b < this.f10860a.length;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10861b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i9 = this.f10861b;
        ListBuilder listBuilder = this.f10860a;
        if (i9 >= listBuilder.length) {
            throw new NoSuchElementException();
        }
        int i10 = this.f10861b;
        this.f10861b = i10 + 1;
        this.c = i10;
        return listBuilder.backing[this.c];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10861b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i9 = this.f10861b;
        if (i9 <= 0) {
            throw new NoSuchElementException();
        }
        int i10 = i9 - 1;
        this.f10861b = i10;
        this.c = i10;
        return this.f10860a.backing[this.c];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10861b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i9 = this.c;
        if (i9 == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        ListBuilder listBuilder = this.f10860a;
        listBuilder.remove(i9);
        this.f10861b = this.c;
        this.c = -1;
        this.d = ((AbstractList) listBuilder).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i9 = this.c;
        if (i9 == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        this.f10860a.set(i9, obj);
    }
}
