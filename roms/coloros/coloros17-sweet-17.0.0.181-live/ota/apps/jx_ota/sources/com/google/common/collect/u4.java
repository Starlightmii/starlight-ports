package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class u4 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f6502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinkedListMultimap.Node f6503b;
    public LinkedListMultimap.Node c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedListMultimap f6504e;

    public u4(LinkedListMultimap linkedListMultimap) {
        this.f6504e = linkedListMultimap;
        this.f6502a = new HashSet(u6.l(linkedListMultimap.keySet().size()));
        this.f6503b = linkedListMultimap.f6221f;
        this.d = linkedListMultimap.f6225j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6504e.f6225j == this.d) {
            return this.f6503b != null;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        LinkedListMultimap.Node<K, V> node;
        if (this.f6504e.f6225j != this.d) {
            throw new ConcurrentModificationException();
        }
        LinkedListMultimap.Node node2 = this.f6503b;
        if (node2 == null) {
            throw new NoSuchElementException();
        }
        this.c = node2;
        HashSet hashSet = this.f6502a;
        hashSet.add(node2.getKey());
        do {
            node = this.f6503b.next;
            this.f6503b = node;
            if (node == 0) {
                break;
            }
        } while (!hashSet.add(node.getKey()));
        return this.c.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        LinkedListMultimap linkedListMultimap = this.f6504e;
        if (linkedListMultimap.f6225j != this.d) {
            throw new ConcurrentModificationException();
        }
        com.google.common.base.y.p("no calls to next() since the last call to remove()", this.c != null);
        LinkedListMultimap.access$400(linkedListMultimap, this.c.getKey());
        this.c = null;
        this.d = linkedListMultimap.f6225j;
    }
}
