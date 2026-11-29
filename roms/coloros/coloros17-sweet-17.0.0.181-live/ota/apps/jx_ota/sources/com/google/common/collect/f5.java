package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public abstract class f5 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6340b = -1;
    public MapMakerInternalMap.Segment c;
    public AtomicReferenceArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g5 f6341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MapMakerInternalMap.WriteThroughEntry f6342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MapMakerInternalMap.WriteThroughEntry f6343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MapMakerInternalMap f6344h;

    public f5(MapMakerInternalMap mapMakerInternalMap) {
        this.f6344h = mapMakerInternalMap;
        this.f6339a = mapMakerInternalMap.segments.length - 1;
        a();
    }

    public final void a() {
        this.f6342f = null;
        if (e() || f()) {
            return;
        }
        while (true) {
            int i9 = this.f6339a;
            if (i9 < 0) {
                return;
            }
            MapMakerInternalMap.Segment[] segmentArr = this.f6344h.segments;
            this.f6339a = i9 - 1;
            MapMakerInternalMap.Segment segment = segmentArr[i9];
            this.c = segment;
            if (segment.count != 0) {
                AtomicReferenceArray<E> atomicReferenceArray = this.c.table;
                this.d = atomicReferenceArray;
                this.f6340b = atomicReferenceArray.length() - 1;
                if (f()) {
                    return;
                }
            }
        }
    }

    public final boolean c(g5 g5Var) {
        MapMakerInternalMap.Segment segment;
        MapMakerInternalMap mapMakerInternalMap = this.f6344h;
        try {
            Object key = g5Var.getKey();
            Object liveValue = mapMakerInternalMap.getLiveValue(g5Var);
            if (liveValue == null) {
                return false;
            }
            this.f6342f = new MapMakerInternalMap.WriteThroughEntry(key, liveValue);
            return true;
        } finally {
            this.c.postReadCleanup();
        }
    }

    public final MapMakerInternalMap.WriteThroughEntry d() {
        MapMakerInternalMap.WriteThroughEntry writeThroughEntry = this.f6342f;
        if (writeThroughEntry == null) {
            throw new NoSuchElementException();
        }
        this.f6343g = writeThroughEntry;
        a();
        return this.f6343g;
    }

    public final boolean e() {
        g5 g5Var = this.f6341e;
        if (g5Var == null) {
            return false;
        }
        while (true) {
            this.f6341e = g5Var.getNext();
            g5 g5Var2 = this.f6341e;
            if (g5Var2 == null) {
                return false;
            }
            if (c(g5Var2)) {
                return true;
            }
            g5Var = this.f6341e;
        }
    }

    public final boolean f() {
        while (true) {
            int i9 = this.f6340b;
            if (i9 < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.d;
            this.f6340b = i9 - 1;
            g5 g5Var = (g5) atomicReferenceArray.get(i9);
            this.f6341e = g5Var;
            if (g5Var != null && (c(g5Var) || e())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6342f != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        return d();
    }

    @Override // java.util.Iterator
    public final void remove() {
        u6.r(this.f6343g != null);
        this.f6344h.remove(this.f6343g.getKey());
        this.f6343g = null;
    }
}
