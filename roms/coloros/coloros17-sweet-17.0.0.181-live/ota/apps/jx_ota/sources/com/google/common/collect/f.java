package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractIterator$State f6332a = AbstractIterator$State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6333b;

    public abstract Object a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractIterator$State abstractIterator$State = this.f6332a;
        AbstractIterator$State abstractIterator$State2 = AbstractIterator$State.FAILED;
        com.google.common.base.y.q(abstractIterator$State != abstractIterator$State2);
        int iOrdinal = this.f6332a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 2) {
            return false;
        }
        this.f6332a = abstractIterator$State2;
        this.f6333b = a();
        if (this.f6332a == AbstractIterator$State.DONE) {
            return false;
        }
        this.f6332a = AbstractIterator$State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f6332a = AbstractIterator$State.NOT_READY;
        Object obj = this.f6333b;
        this.f6333b = null;
        return obj;
    }
}
