package com.google.gson.internal;

import com.oplus.systemui.plugins.r8.C0736ze;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator {
    public C0736ze b;
    public C0736ze c = null;
    public int d;
    public final /* synthetic */ LinkedTreeMap e;

    public d(LinkedTreeMap linkedTreeMap) {
        this.e = linkedTreeMap;
        this.b = linkedTreeMap.header.e;
        this.d = linkedTreeMap.modCount;
    }

    public final C0736ze a() {
        C0736ze c0736ze = this.b;
        LinkedTreeMap linkedTreeMap = this.e;
        if (c0736ze == linkedTreeMap.header) {
            throw new NoSuchElementException();
        }
        if (linkedTreeMap.modCount != this.d) {
            throw new ConcurrentModificationException();
        }
        this.b = c0736ze.e;
        this.c = c0736ze;
        return c0736ze;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != this.e.header;
    }

    @Override // java.util.Iterator
    public Object next() {
        return a();
    }

    @Override // java.util.Iterator
    public final void remove() {
        C0736ze c0736ze = this.c;
        if (c0736ze == null) {
            throw new IllegalStateException();
        }
        LinkedTreeMap linkedTreeMap = this.e;
        linkedTreeMap.c(c0736ze, true);
        this.c = null;
        this.d = linkedTreeMap.modCount;
    }
}
