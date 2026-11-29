package com.google.common.collect;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6397b;

    public /* synthetic */ j1(Object obj, int i9) {
        this.f6396a = i9;
        this.f6397b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f6396a) {
            case 0:
                ((CompactHashMap) this.f6397b).clear();
                break;
            case 1:
                ((CompactHashMap) this.f6397b).clear();
                break;
            default:
                ((m0) this.f6397b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean zContains;
        switch (this.f6396a) {
            case 0:
                CompactHashMap compactHashMap = (CompactHashMap) this.f6397b;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iB = compactHashMap.b(entry.getKey());
                    if (iB != -1 && Objects.equals(CompactHashMap.access$800(compactHashMap, iB), entry.getValue())) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((CompactHashMap) this.f6397b).containsKey(obj);
            default:
                if (!(obj instanceof m8)) {
                    return false;
                }
                m8 m8Var = (m8) obj;
                Map map = (Map) u6.Y(((m0) this.f6397b).rowMap(), m8Var.getRowKey());
                if (map == null) {
                    return false;
                }
                Set setEntrySet = map.entrySet();
                AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(m8Var.getColumnKey(), m8Var.getValue());
                setEntrySet.getClass();
                try {
                    zContains = setEntrySet.contains(simpleImmutableEntry);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                return zContains;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f6396a) {
            case 0:
                return ((CompactHashMap) this.f6397b).entrySetIterator();
            case 1:
                return ((CompactHashMap) this.f6397b).keySetIterator();
            default:
                return ((m0) this.f6397b).cellIterator();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        boolean zRemove;
        switch (this.f6396a) {
            case 0:
                CompactHashMap compactHashMap = (CompactHashMap) this.f6397b;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!compactHashMap.needsAllocArrays()) {
                        int iA = compactHashMap.a();
                        int iT = u6.T(entry.getKey(), entry.getValue(), iA, CompactHashMap.access$1000(compactHashMap), compactHashMap.d(), compactHashMap.e(), compactHashMap.f());
                        if (iT != -1) {
                            compactHashMap.moveLastEntry(iT, iA);
                            CompactHashMap.access$1410(compactHashMap);
                            compactHashMap.incrementModCount();
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                CompactHashMap compactHashMap2 = (CompactHashMap) this.f6397b;
                Map mapDelegateOrNull2 = compactHashMap2.delegateOrNull();
                if (mapDelegateOrNull2 != null) {
                    return mapDelegateOrNull2.keySet().remove(obj);
                }
                return compactHashMap2.c(obj) != CompactHashMap.f6160g;
            default:
                if (!(obj instanceof m8)) {
                    return false;
                }
                m8 m8Var = (m8) obj;
                Map map = (Map) u6.Y(((m0) this.f6397b).rowMap(), m8Var.getRowKey());
                if (map == null) {
                    return false;
                }
                Set setEntrySet = map.entrySet();
                AbstractMap.SimpleImmutableEntry simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(m8Var.getColumnKey(), m8Var.getValue());
                setEntrySet.getClass();
                try {
                    zRemove = setEntrySet.remove(simpleImmutableEntry);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zRemove = false;
                }
                return zRemove;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f6396a) {
            case 0:
                return ((CompactHashMap) this.f6397b).size();
            case 1:
                return ((CompactHashMap) this.f6397b).size();
            default:
                return ((m0) this.f6397b).size();
        }
    }
}
