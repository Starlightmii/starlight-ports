package com.google.gson.internal;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f7067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f7068b = null;
    public int c;
    public final /* synthetic */ LinkedTreeMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7069e;

    public e(LinkedTreeMap linkedTreeMap, int i9) {
        this.f7069e = i9;
        this.d = linkedTreeMap;
        this.f7067a = linkedTreeMap.header.d;
        this.c = linkedTreeMap.modCount;
    }

    public final Object a() {
        return c();
    }

    public final h c() {
        h hVar = this.f7067a;
        LinkedTreeMap linkedTreeMap = this.d;
        if (hVar == linkedTreeMap.header) {
            throw new NoSuchElementException();
        }
        if (linkedTreeMap.modCount != this.c) {
            throw new ConcurrentModificationException();
        }
        this.f7067a = hVar.d;
        this.f7068b = hVar;
        return hVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7067a != this.d.header;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f7069e) {
            case 1:
                return c().f7075f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        h hVar = this.f7068b;
        if (hVar == null) {
            throw new IllegalStateException();
        }
        LinkedTreeMap linkedTreeMap = this.d;
        linkedTreeMap.removeInternal(hVar, true);
        this.f7068b = null;
        this.c = linkedTreeMap.modCount;
    }
}
