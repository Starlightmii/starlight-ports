package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractIterator$State f6012a = AbstractIterator$State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6013b;

    public abstract Object a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractIterator$State abstractIterator$State = this.f6012a;
        AbstractIterator$State abstractIterator$State2 = AbstractIterator$State.FAILED;
        y.q(abstractIterator$State != abstractIterator$State2);
        int iOrdinal = this.f6012a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 2) {
            return false;
        }
        this.f6012a = abstractIterator$State2;
        this.f6013b = a();
        if (this.f6012a == AbstractIterator$State.DONE) {
            return false;
        }
        this.f6012a = AbstractIterator$State.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f6012a = AbstractIterator$State.NOT_READY;
        Object obj = this.f6013b;
        this.f6013b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
