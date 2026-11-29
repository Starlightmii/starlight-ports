package com.google.common.collect;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p2 extends s2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6453b;
    public final /* synthetic */ HashBiMap c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p2(HashBiMap hashBiMap, int i9) {
        super(hashBiMap);
        this.f6453b = i9;
        this.c = hashBiMap;
    }

    @Override // com.google.common.collect.s2
    public final Object a(int i9) {
        switch (this.f6453b) {
            case 0:
                return new o2(this.c, i9, 0);
            case 1:
                return this.c.keys[i9];
            default:
                return this.c.values[i9];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f6453b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                HashBiMap hashBiMap = this.c;
                int iFindEntryByKey = hashBiMap.findEntryByKey(key);
                return iFindEntryByKey != -1 && Objects.equals(value, hashBiMap.values[iFindEntryByKey]);
            case 1:
                return this.c.containsKey(obj);
            default:
                return this.c.containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f6453b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int iC0 = u6.c0(key);
                    HashBiMap hashBiMap = this.c;
                    int iFindEntryByKey = hashBiMap.findEntryByKey(key, iC0);
                    if (iFindEntryByKey != -1 && Objects.equals(value, hashBiMap.values[iFindEntryByKey])) {
                        hashBiMap.removeEntryKeyHashKnown(iFindEntryByKey, iC0);
                        return true;
                    }
                }
                return false;
            case 1:
                int iC1 = u6.c0(obj);
                HashBiMap hashBiMap2 = this.c;
                int iFindEntryByKey2 = hashBiMap2.findEntryByKey(obj, iC1);
                if (iFindEntryByKey2 == -1) {
                    return false;
                }
                hashBiMap2.removeEntryKeyHashKnown(iFindEntryByKey2, iC1);
                return true;
            default:
                int iC2 = u6.c0(obj);
                HashBiMap hashBiMap3 = this.c;
                int iFindEntryByValue = hashBiMap3.findEntryByValue(obj, iC2);
                if (iFindEntryByValue == -1) {
                    return false;
                }
                hashBiMap3.removeEntryValueHashKnown(iFindEntryByValue, iC2);
                return true;
        }
    }
}
