package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o2 extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractMap f6440b;
    public final Object c;
    public int d;

    public o2(CompactHashMap compactHashMap, int i9) {
        this.f6439a = 2;
        this.f6440b = compactHashMap;
        this.c = CompactHashMap.access$100(compactHashMap, i9);
        this.d = i9;
    }

    public void a() {
        int i9 = this.d;
        Object obj = this.c;
        HashBiMap hashBiMap = (HashBiMap) this.f6440b;
        if (i9 == -1 || i9 > hashBiMap.size || !Objects.equals(hashBiMap.keys[i9], obj)) {
            this.d = hashBiMap.findEntryByKey(obj);
        }
    }

    public void b() {
        int i9 = this.d;
        Object obj = this.c;
        HashBiMap hashBiMap = (HashBiMap) this.f6440b;
        if (i9 == -1 || i9 > hashBiMap.size || !Objects.equals(obj, hashBiMap.values[i9])) {
            this.d = hashBiMap.findEntryByValue(obj);
        }
    }

    public void c() {
        int i9 = this.d;
        Object obj = this.c;
        CompactHashMap compactHashMap = (CompactHashMap) this.f6440b;
        if (i9 == -1 || i9 >= compactHashMap.size() || !Objects.equals(obj, CompactHashMap.access$100(compactHashMap, this.d))) {
            this.d = compactHashMap.b(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f6439a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.f6439a) {
            case 0:
                a();
                int i9 = this.d;
                if (i9 == -1) {
                    return null;
                }
                return ((HashBiMap) this.f6440b).values[i9];
            case 1:
                b();
                int i10 = this.d;
                if (i10 == -1) {
                    return null;
                }
                return ((HashBiMap) this.f6440b).keys[i10];
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.f6440b;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.get(this.c);
                }
                c();
                int i11 = this.d;
                if (i11 == -1) {
                    return null;
                }
                return CompactHashMap.access$800(compactHashMap, i11);
        }
    }

    @Override // com.google.common.collect.y, java.util.Map.Entry
    public final Object setValue(Object obj) {
        switch (this.f6439a) {
            case 0:
                a();
                int i9 = this.d;
                HashBiMap hashBiMap = (HashBiMap) this.f6440b;
                if (i9 == -1) {
                    hashBiMap.put(this.c, obj);
                    return null;
                }
                Object obj2 = hashBiMap.values[i9];
                if (Objects.equals(obj2, obj)) {
                    return obj;
                }
                hashBiMap.j(obj, this.d, false);
                return obj2;
            case 1:
                b();
                int i10 = this.d;
                HashBiMap hashBiMap2 = (HashBiMap) this.f6440b;
                if (i10 == -1) {
                    hashBiMap2.putInverse(this.c, obj, false);
                    return null;
                }
                Object obj3 = hashBiMap2.keys[i10];
                if (Objects.equals(obj3, obj)) {
                    return obj;
                }
                hashBiMap2.i(obj, this.d, false);
                return obj3;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) this.f6440b;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                Object obj4 = this.c;
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.put(obj4, obj);
                }
                c();
                int i11 = this.d;
                if (i11 == -1) {
                    compactHashMap.put(obj4, obj);
                    return null;
                }
                Object objAccess$800 = CompactHashMap.access$800(compactHashMap, i11);
                CompactHashMap.access$1500(compactHashMap, this.d, obj);
                return objAccess$800;
        }
    }

    public o2(HashBiMap hashBiMap, int i9, int i10) {
        this.f6439a = i10;
        switch (i10) {
            case 1:
                this.f6440b = hashBiMap;
                this.c = hashBiMap.values[i9];
                this.d = i9;
                break;
            default:
                this.f6440b = hashBiMap;
                this.c = hashBiMap.keys[i9];
                this.d = i9;
                break;
        }
    }
}
