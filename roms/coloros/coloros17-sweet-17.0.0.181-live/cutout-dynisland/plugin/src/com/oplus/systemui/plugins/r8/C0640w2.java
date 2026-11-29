package com.oplus.systemui.plugins.r8;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0640w2 implements Collection {
    public final /* synthetic */ C0668x2 b;

    public C0640w2(C0668x2 c0668x2) {
        this.b = c0668x2;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.b.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0556t2(this.b, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C0668x2 c0668x2 = this.b;
        int iA = c0668x2.a(obj);
        if (iA < 0) {
            return false;
        }
        c0668x2.g(iA);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C0668x2 c0668x2 = this.b;
        int i = c0668x2.d;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(c0668x2.i(i2))) {
                c0668x2.g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0668x2 c0668x2 = this.b;
        int i = c0668x2.d;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(c0668x2.i(i2))) {
                c0668x2.g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.b.d;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C0668x2 c0668x2 = this.b;
        int i = c0668x2.d;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0668x2.i(i2);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C0668x2 c0668x2 = this.b;
        int i = c0668x2.d;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c0668x2.i(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
