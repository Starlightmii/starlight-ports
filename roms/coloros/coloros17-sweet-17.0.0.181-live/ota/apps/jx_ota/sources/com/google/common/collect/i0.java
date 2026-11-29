package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 extends h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6383a;

    public i0(Object obj) {
        this.f6383a = obj;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6383a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f6383a;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f6383a = a(obj);
        return obj;
    }
}
