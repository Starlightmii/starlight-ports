package i;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f6289c;
    public c d;

    public c(Object obj, Object obj2) {
        this.f6287a = obj;
        this.f6288b = obj2;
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
        return this.f6287a.equals(cVar.f6287a) && this.f6288b.equals(cVar.f6288b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6287a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6288b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f6288b.hashCode() ^ this.f6287a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f6287a + "=" + this.f6288b;
    }
}
