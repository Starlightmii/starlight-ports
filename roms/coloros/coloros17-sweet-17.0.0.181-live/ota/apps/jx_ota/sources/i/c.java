package i;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9735b;
    public c c;
    public c d;

    public c(Object obj, Object obj2) {
        this.f9734a = obj;
        this.f9735b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9734a.equals(cVar.f9734a) && this.f9735b.equals(cVar.f9735b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f9734a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f9735b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f9735b.hashCode() ^ this.f9734a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f9734a + "=" + this.f9735b;
    }
}
