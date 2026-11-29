package com.google.common.collect;

import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
class Synchronized$SynchronizedQueue<E> extends Synchronized$SynchronizedCollection<E> implements Queue<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedQueue(Queue<E> queue, Object obj) {
        super(queue, obj, null);
    }

    @Override // java.util.Queue
    public E element() {
        E eElement;
        synchronized (this.mutex) {
            eElement = delegate().element();
        }
        return eElement;
    }

    @Override // java.util.Queue
    public boolean offer(E e3) {
        boolean zOffer;
        synchronized (this.mutex) {
            zOffer = delegate().offer(e3);
        }
        return zOffer;
    }

    @Override // java.util.Queue
    public E peek() {
        E ePeek;
        synchronized (this.mutex) {
            ePeek = delegate().peek();
        }
        return ePeek;
    }

    @Override // java.util.Queue
    public E poll() {
        E ePoll;
        synchronized (this.mutex) {
            ePoll = delegate().poll();
        }
        return ePoll;
    }

    @Override // java.util.Queue
    public E remove() {
        E eRemove;
        synchronized (this.mutex) {
            eRemove = delegate().remove();
        }
        return eRemove;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedCollection, com.google.common.collect.Synchronized$SynchronizedObject
    public Queue<E> delegate() {
        return (Queue) super.delegate();
    }
}
