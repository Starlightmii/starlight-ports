package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class w4 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedListMultimap.Node f6522b;
    public LinkedListMultimap.Node c;
    public LinkedListMultimap.Node d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f6524f;

    public w4(LinkedListMultimap linkedListMultimap, int i9) {
        this.f6524f = linkedListMultimap;
        this.f6523e = linkedListMultimap.f6225j;
        int size = linkedListMultimap.size();
        com.google.common.base.y.m(i9, size);
        if (i9 >= size / 2) {
            this.d = linkedListMultimap.f6222g;
            this.f6521a = size;
            while (true) {
                int i10 = i9 + 1;
                if (i9 >= size) {
                    break;
                }
                a();
                LinkedListMultimap.Node node = this.d;
                if (node == null) {
                    throw new NoSuchElementException();
                }
                this.c = node;
                this.f6522b = node;
                this.d = node.previous;
                this.f6521a--;
                i9 = i10;
            }
        } else {
            this.f6522b = linkedListMultimap.f6221f;
            while (true) {
                int i11 = i9 - 1;
                if (i9 > 0) {
                    a();
                    LinkedListMultimap.Node node2 = this.f6522b;
                    if (node2 == null) {
                        throw new NoSuchElementException();
                    }
                    this.c = node2;
                    this.d = node2;
                    this.f6522b = node2.next;
                    this.f6521a++;
                    i9 = i11;
                }
            }
        }
        this.c = null;
    }

    public final void a() {
        if (this.f6524f.f6225j != this.f6523e) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.f6522b != null;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return this.d != null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        LinkedListMultimap.Node node = this.f6522b;
        if (node == null) {
            throw new NoSuchElementException();
        }
        this.c = node;
        this.d = node;
        this.f6522b = node.next;
        this.f6521a++;
        return node;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6521a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        LinkedListMultimap.Node node = this.d;
        if (node == null) {
            throw new NoSuchElementException();
        }
        this.c = node;
        this.f6522b = node;
        this.d = node.previous;
        this.f6521a--;
        return node;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6521a - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        com.google.common.base.y.p("no calls to next() since the last call to remove()", this.c != null);
        LinkedListMultimap.Node node = this.c;
        if (node != this.f6522b) {
            this.d = node.previous;
            this.f6521a--;
        } else {
            this.f6522b = node.next;
        }
        LinkedListMultimap linkedListMultimap = this.f6524f;
        LinkedListMultimap.access$300(linkedListMultimap, node);
        this.c = null;
        this.f6523e = linkedListMultimap.f6225j;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
