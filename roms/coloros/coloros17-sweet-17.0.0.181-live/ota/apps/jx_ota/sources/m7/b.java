package m7;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f11538b;

    public b(String str, Map map) {
        this.f11537a = str;
        this.f11538b = map;
    }

    public static b a(String str) {
        return new b(str, Collections.emptyMap());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f11537a.equals(bVar.f11537a) && this.f11538b.equals(bVar.f11538b);
    }

    public final int hashCode() {
        return this.f11538b.hashCode() + (this.f11537a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f11537a + ", properties=" + this.f11538b.values() + "}";
    }
}
