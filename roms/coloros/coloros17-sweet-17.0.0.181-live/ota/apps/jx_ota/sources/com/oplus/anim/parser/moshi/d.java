package com.oplus.anim.parser.moshi;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f7342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f7343b = null;
    public int c;
    public final /* synthetic */ LinkedHashTreeMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7344e;

    public d(LinkedHashTreeMap linkedHashTreeMap, int i9) {
        this.f7344e = i9;
        this.d = linkedHashTreeMap;
        this.f7342a = linkedHashTreeMap.header.d;
        this.c = linkedHashTreeMap.modCount;
    }

    public final Object a() {
        return c();
    }

    public final g c() {
        g gVar = this.f7342a;
        LinkedHashTreeMap linkedHashTreeMap = this.d;
        if (gVar == linkedHashTreeMap.header) {
            throw new NoSuchElementException();
        }
        if (linkedHashTreeMap.modCount != this.c) {
            throw new ConcurrentModificationException();
        }
        this.f7342a = gVar.d;
        this.f7343b = gVar;
        return gVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7342a != this.d.header;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f7344e) {
            case 1:
                return c().f7350f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        g gVar = this.f7343b;
        if (gVar == null) {
            throw new IllegalStateException();
        }
        LinkedHashTreeMap linkedHashTreeMap = this.d;
        linkedHashTreeMap.removeInternal(gVar, true);
        this.f7343b = null;
        this.c = linkedHashTreeMap.modCount;
    }
}
