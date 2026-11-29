package y9;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Map.Entry, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f10828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10829b;

    public d(e eVar, int i7) {
        ka.i.e(eVar, "map");
        this.f10828a = eVar;
        this.f10829b = i7;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return ka.i.a(entry.getKey(), getKey()) && ka.i.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f10828a.f10831a[this.f10829b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f10828a.f10832b;
        ka.i.b(objArr);
        return objArr[this.f10829b];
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
        e eVar = this.f10828a;
        eVar.b();
        Object[] objArr = eVar.f10832b;
        if (objArr == null) {
            int length = eVar.f10831a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            eVar.f10832b = objArr;
        }
        int i7 = this.f10829b;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
