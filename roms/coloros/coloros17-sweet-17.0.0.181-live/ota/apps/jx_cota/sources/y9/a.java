package y9;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ListIterator, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f10818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10820c = -1;
    public int d;

    public a(b bVar, int i7) {
        this.f10818a = bVar;
        this.f10819b = i7;
        this.d = ((AbstractList) bVar).modCount;
    }

    public final void a() {
        if (((AbstractList) this.f10818a).modCount != this.d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i7 = this.f10819b;
        this.f10819b = i7 + 1;
        b bVar = this.f10818a;
        bVar.add(i7, obj);
        this.f10820c = -1;
        this.d = ((AbstractList) bVar).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f10819b < this.f10818a.f10824c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f10819b > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i7 = this.f10819b;
        b bVar = this.f10818a;
        if (i7 >= bVar.f10824c) {
            throw new NoSuchElementException();
        }
        this.f10819b = i7 + 1;
        this.f10820c = i7;
        return bVar.f10822a[bVar.f10823b + i7];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f10819b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i7 = this.f10819b;
        if (i7 <= 0) {
            throw new NoSuchElementException();
        }
        int i10 = i7 - 1;
        this.f10819b = i10;
        this.f10820c = i10;
        b bVar = this.f10818a;
        return bVar.f10822a[bVar.f10823b + i10];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f10819b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i7 = this.f10820c;
        if (i7 == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        b bVar = this.f10818a;
        bVar.b(i7);
        this.f10819b = this.f10820c;
        this.f10820c = -1;
        this.d = ((AbstractList) bVar).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i7 = this.f10820c;
        if (i7 == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        this.f10818a.set(i7, obj);
    }
}
