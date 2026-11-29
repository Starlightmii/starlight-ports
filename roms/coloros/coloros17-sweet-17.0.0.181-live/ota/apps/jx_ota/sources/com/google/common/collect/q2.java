package com.google.common.collect;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q2 extends s2 {
    @Override // com.google.common.collect.s2
    public final Object a(int i9) {
        return new o2(this.f6486a, i9, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        HashBiMap hashBiMap = this.f6486a;
        int iFindEntryByValue = hashBiMap.findEntryByValue(key);
        return iFindEntryByValue != -1 && Objects.equals(hashBiMap.keys[iFindEntryByValue], value);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iC0 = u6.c0(key);
        HashBiMap hashBiMap = this.f6486a;
        int iFindEntryByValue = hashBiMap.findEntryByValue(key, iC0);
        if (iFindEntryByValue == -1 || !Objects.equals(hashBiMap.keys[iFindEntryByValue], value)) {
            return false;
        }
        hashBiMap.removeEntryValueHashKnown(iFindEntryByValue, iC0);
        return true;
    }
}
