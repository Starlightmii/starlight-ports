package com.google.common.cache;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6118b = -1;
    public LocalCache$Segment c;
    public AtomicReferenceArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r0 f6119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l0 f6120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l0 f6121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m0 f6122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f6123i;

    public s(m0 m0Var, int i9) {
        this.f6123i = i9;
        this.f6122h = m0Var;
        this.f6117a = m0Var.c.length - 1;
        a();
    }

    public final void a() {
        this.f6120f = null;
        if (f() || g()) {
            return;
        }
        while (true) {
            int i9 = this.f6117a;
            if (i9 < 0) {
                return;
            }
            LocalCache$Segment[] localCache$SegmentArr = this.f6122h.c;
            this.f6117a = i9 - 1;
            LocalCache$Segment localCache$Segment = localCache$SegmentArr[i9];
            this.c = localCache$Segment;
            if (localCache$Segment.count != 0) {
                AtomicReferenceArray<r0> atomicReferenceArray = this.c.table;
                this.d = atomicReferenceArray;
                this.f6118b = atomicReferenceArray.length() - 1;
                if (g()) {
                    return;
                }
            }
        }
    }

    public final boolean c(r0 r0Var) {
        Object obj;
        LocalCache$Segment localCache$Segment;
        m0 m0Var = this.f6122h;
        try {
            long jA = m0Var.f6106u.a();
            Object key = r0Var.getKey();
            m0Var.getClass();
            Object obj2 = null;
            if (r0Var.getKey() != null && (obj = r0Var.getValueReference().get()) != null && !m0Var.e(r0Var, jA)) {
                obj2 = obj;
            }
            if (obj2 == null) {
                return false;
            }
            this.f6120f = new l0(m0Var, key, obj2);
            return true;
        } finally {
            this.c.postReadCleanup();
        }
    }

    public final Object d() {
        return e();
    }

    public final l0 e() {
        l0 l0Var = this.f6120f;
        if (l0Var == null) {
            throw new NoSuchElementException();
        }
        this.f6121g = l0Var;
        a();
        return this.f6121g;
    }

    public final boolean f() {
        r0 r0Var = this.f6119e;
        if (r0Var == null) {
            return false;
        }
        while (true) {
            this.f6119e = r0Var.getNext();
            r0 r0Var2 = this.f6119e;
            if (r0Var2 == null) {
                return false;
            }
            if (c(r0Var2)) {
                return true;
            }
            r0Var = this.f6119e;
        }
    }

    public final boolean g() {
        while (true) {
            int i9 = this.f6118b;
            if (i9 < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.d;
            this.f6118b = i9 - 1;
            r0 r0Var = (r0) atomicReferenceArray.get(i9);
            this.f6119e = r0Var;
            if (r0Var != null && (c(r0Var) || f())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6120f != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f6123i) {
            case 1:
                return e().f6092a;
            case 2:
                return e().f6093b;
            default:
                return d();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        com.google.common.base.y.q(this.f6121g != null);
        this.f6122h.remove(this.f6121g.f6092a);
        this.f6121g = null;
    }
}
