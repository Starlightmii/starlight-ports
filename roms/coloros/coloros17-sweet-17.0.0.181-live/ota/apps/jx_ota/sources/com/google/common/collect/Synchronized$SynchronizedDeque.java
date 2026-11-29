package com.google.common.collect;

import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class Synchronized$SynchronizedDeque<E> extends Synchronized$SynchronizedQueue<E> implements Deque<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedDeque(Deque<E> deque, Object obj) {
        super(deque, obj);
    }

    @Override // java.util.Deque
    public void addFirst(E e3) {
        synchronized (this.mutex) {
            delegate().addFirst(e3);
        }
    }

    @Override // java.util.Deque
    public void addLast(E e3) {
        synchronized (this.mutex) {
            delegate().addLast(e3);
        }
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        Iterator<E> itDescendingIterator;
        synchronized (this.mutex) {
            itDescendingIterator = delegate().descendingIterator();
        }
        return itDescendingIterator;
    }

    @Override // java.util.Deque
    public E getFirst() {
        E first;
        synchronized (this.mutex) {
            first = delegate().getFirst();
        }
        return first;
    }

    @Override // java.util.Deque
    public E getLast() {
        E last;
        synchronized (this.mutex) {
            last = delegate().getLast();
        }
        return last;
    }

    @Override // java.util.Deque
    public boolean offerFirst(E e3) {
        boolean zOfferFirst;
        synchronized (this.mutex) {
            zOfferFirst = delegate().offerFirst(e3);
        }
        return zOfferFirst;
    }

    @Override // java.util.Deque
    public boolean offerLast(E e3) {
        boolean zOfferLast;
        synchronized (this.mutex) {
            zOfferLast = delegate().offerLast(e3);
        }
        return zOfferLast;
    }

    @Override // java.util.Deque
    public E peekFirst() {
        E ePeekFirst;
        synchronized (this.mutex) {
            ePeekFirst = delegate().peekFirst();
        }
        return ePeekFirst;
    }

    @Override // java.util.Deque
    public E peekLast() {
        E ePeekLast;
        synchronized (this.mutex) {
            ePeekLast = delegate().peekLast();
        }
        return ePeekLast;
    }

    @Override // java.util.Deque
    public E pollFirst() {
        E ePollFirst;
        synchronized (this.mutex) {
            ePollFirst = delegate().pollFirst();
        }
        return ePollFirst;
    }

    @Override // java.util.Deque
    public E pollLast() {
        E ePollLast;
        synchronized (this.mutex) {
            ePollLast = delegate().pollLast();
        }
        return ePollLast;
    }

    @Override // java.util.Deque
    public E pop() {
        E ePop;
        synchronized (this.mutex) {
            ePop = delegate().pop();
        }
        return ePop;
    }

    @Override // java.util.Deque
    public void push(E e3) {
        synchronized (this.mutex) {
            delegate().push(e3);
        }
    }

    @Override // java.util.Deque
    public E removeFirst() {
        E eRemoveFirst;
        synchronized (this.mutex) {
            eRemoveFirst = delegate().removeFirst();
        }
        return eRemoveFirst;
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object obj) {
        boolean zRemoveFirstOccurrence;
        synchronized (this.mutex) {
            zRemoveFirstOccurrence = delegate().removeFirstOccurrence(obj);
        }
        return zRemoveFirstOccurrence;
    }

    @Override // java.util.Deque
    public E removeLast() {
        E eRemoveLast;
        synchronized (this.mutex) {
            eRemoveLast = delegate().removeLast();
        }
        return eRemoveLast;
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object obj) {
        boolean zRemoveLastOccurrence;
        synchronized (this.mutex) {
            zRemoveLastOccurrence = delegate().removeLastOccurrence(obj);
        }
        return zRemoveLastOccurrence;
    }

    @Override // com.google.common.collect.Synchronized$SynchronizedQueue, com.google.common.collect.Synchronized$SynchronizedCollection, com.google.common.collect.Synchronized$SynchronizedObject
    public Deque<E> delegate() {
        return (Deque) super.delegate();
    }
}
