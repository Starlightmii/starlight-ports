package com.google.gson.internal;

import com.oplus.systemui.plugins.r8.C0708ye;
import com.oplus.systemui.plugins.r8.C0736ze;
import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AbstractSet {
    public final /* synthetic */ LinkedTreeMap b;

    public c(LinkedTreeMap linkedTreeMap) {
        this.b = linkedTreeMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.b.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0708ye(this.b, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        LinkedTreeMap linkedTreeMap = this.b;
        C0736ze c0736zeA = null;
        if (obj != null) {
            try {
                c0736zeA = linkedTreeMap.a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        if (c0736zeA != null) {
            linkedTreeMap.c(c0736zeA, true);
        }
        return c0736zeA != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.b.size;
    }
}
