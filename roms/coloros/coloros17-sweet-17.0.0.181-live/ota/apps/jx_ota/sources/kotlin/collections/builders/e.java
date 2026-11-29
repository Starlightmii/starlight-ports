package kotlin.collections.builders;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f10862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10863b;

    public e(MapBuilder map, int i9) {
        kotlin.jvm.internal.j.g(map, "map");
        this.f10862a = map;
        this.f10863b = i9;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (kotlin.jvm.internal.j.b(entry.getKey(), getKey()) && kotlin.jvm.internal.j.b(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10862a.keysArray[this.f10863b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f10862a.valuesArray;
        kotlin.jvm.internal.j.d(objArr);
        return objArr[this.f10863b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        MapBuilder mapBuilder = this.f10862a;
        mapBuilder.checkIsMutable$kotlin_stdlib();
        Object[] objArrAccess$allocateValuesArray = MapBuilder.access$allocateValuesArray(mapBuilder);
        int i9 = this.f10863b;
        Object obj2 = objArrAccess$allocateValuesArray[i9];
        objArrAccess$allocateValuesArray[i9] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
