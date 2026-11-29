package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class EvictingQueue<E> extends j2 implements Serializable {
    private static final long serialVersionUID = 0;
    private final Queue<E> delegate;
    final int maxSize;

    public EvictingQueue(int i9) {
        com.google.common.base.y.e("maxSize (%s) must >= 0", i9, i9 >= 0);
        this.delegate = new ArrayDeque(i9);
        this.maxSize = i9;
    }

    public static <E> EvictingQueue<E> create(int i9) {
        return new EvictingQueue<>(i9);
    }

    @Override // com.google.common.collect.c2, java.util.Collection, java.util.Queue
    public boolean add(E e3) {
        e3.getClass();
        if (this.maxSize == 0) {
            return true;
        }
        if (size() == this.maxSize) {
            this.delegate.remove();
        }
        this.delegate.add(e3);
        return true;
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size < this.maxSize) {
            return standardAddAll(collection);
        }
        clear();
        int i9 = size - this.maxSize;
        Collection<? extends E> collection2 = collection;
        com.google.common.base.y.f("number to skip cannot be negative", i9 >= 0);
        return u6.g(this, new e4(collection2, i9));
    }

    @Override // java.util.Queue
    public boolean offer(E e3) {
        return add(e3);
    }

    public int remainingCapacity() {
        return this.maxSize - size();
    }

    @Override // com.google.common.collect.c2, java.util.Collection
    public Object[] toArray() {
        return super.toArray();
    }

    @Override // com.google.common.collect.c2, com.google.common.collect.i2
    public Queue<E> delegate() {
        return this.delegate;
    }
}
