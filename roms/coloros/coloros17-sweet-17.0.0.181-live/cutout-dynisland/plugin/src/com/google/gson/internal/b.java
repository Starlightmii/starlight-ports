package com.google.gson.internal;

import com.oplus.systemui.plugins.r8.C0708ye;
import com.oplus.systemui.plugins.r8.C0736ze;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractSet {
    public final /* synthetic */ LinkedTreeMap b;

    public b(LinkedTreeMap linkedTreeMap) {
        this.b = linkedTreeMap;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.b.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        C0736ze c0736zeA;
        if (obj instanceof Map.Entry) {
            LinkedTreeMap linkedTreeMap = this.b;
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            C0736ze c0736ze = null;
            if (key != null) {
                try {
                    c0736zeA = linkedTreeMap.a(key, false);
                } catch (ClassCastException unused) {
                    c0736zeA = null;
                }
            } else {
                c0736zeA = null;
            }
            if (c0736zeA != null && Objects.equals(c0736zeA.i, entry.getValue())) {
                c0736ze = c0736zeA;
            }
            if (c0736ze != null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0708ye(this.b, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C0736ze c0736zeA;
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            LinkedTreeMap linkedTreeMap = this.b;
            Object key = entry.getKey();
            C0736ze c0736ze = null;
            if (key != null) {
                try {
                    c0736zeA = linkedTreeMap.a(key, false);
                } catch (ClassCastException unused) {
                    c0736zeA = null;
                }
            } else {
                c0736zeA = null;
            }
            if (c0736zeA != null && Objects.equals(c0736zeA.i, entry.getValue())) {
                c0736ze = c0736zeA;
            }
            if (c0736ze != null) {
                linkedTreeMap.c(c0736ze, true);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.b.size;
    }
}
