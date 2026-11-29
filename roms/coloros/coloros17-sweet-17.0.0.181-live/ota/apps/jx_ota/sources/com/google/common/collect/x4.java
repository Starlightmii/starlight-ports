package com.google.common.collect;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class x4 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6535b;
    public LinkedListMultimap.Node c;
    public LinkedListMultimap.Node d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinkedListMultimap.Node f6536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f6537f;

    public x4(LinkedListMultimap linkedListMultimap, Object obj) {
        this.f6537f = linkedListMultimap;
        this.f6534a = obj;
        v4 v4Var = (v4) linkedListMultimap.f6223h.get(obj);
        this.c = v4Var == null ? null : v4Var.f6509a;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f6536e = this.f6537f.a(this.f6534a, obj, this.c);
        this.f6535b++;
        this.d = null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.c != null;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6536e != null;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        LinkedListMultimap.Node node = this.c;
        if (node == null) {
            throw new NoSuchElementException();
        }
        this.d = node;
        this.f6536e = node;
        this.c = node.nextSibling;
        this.f6535b++;
        return node.getValue();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6535b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        LinkedListMultimap.Node node = this.f6536e;
        if (node == null) {
            throw new NoSuchElementException();
        }
        this.d = node;
        this.c = node;
        this.f6536e = node.previousSibling;
        this.f6535b--;
        return node.getValue();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6535b - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        com.google.common.base.y.p("no calls to next() since the last call to remove()", this.d != null);
        LinkedListMultimap.Node node = this.d;
        if (node != this.c) {
            this.f6536e = node.previousSibling;
            this.f6535b--;
        } else {
            this.c = node.nextSibling;
        }
        LinkedListMultimap.access$300(this.f6537f, node);
        this.d = null;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        com.google.common.base.y.q(this.d != null);
        this.d.setValue(obj);
    }

    public x4(LinkedListMultimap linkedListMultimap, Object obj, int i9) {
        this.f6537f = linkedListMultimap;
        v4 v4Var = (v4) linkedListMultimap.f6223h.get(obj);
        int i10 = v4Var == null ? 0 : v4Var.c;
        com.google.common.base.y.m(i9, i10);
        if (i9 >= i10 / 2) {
            this.f6536e = v4Var == null ? null : v4Var.f6510b;
            this.f6535b = i10;
            while (true) {
                int i11 = i9 + 1;
                if (i9 >= i10) {
                    break;
                }
                previous();
                i9 = i11;
            }
        } else {
            this.c = v4Var == null ? null : v4Var.f6509a;
            while (true) {
                int i12 = i9 - 1;
                if (i9 <= 0) {
                    break;
                }
                next();
                i9 = i12;
            }
        }
        this.f6534a = obj;
        this.d = null;
    }
}
