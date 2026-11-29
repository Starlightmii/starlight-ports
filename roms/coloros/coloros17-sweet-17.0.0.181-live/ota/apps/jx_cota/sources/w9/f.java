package w9;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10208b;

    public f(Object obj, Object obj2) {
        this.f10207a = obj;
        this.f10208b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return ka.i.a(this.f10207a, fVar.f10207a) && ka.i.a(this.f10208b, fVar.f10208b);
    }

    public final int hashCode() {
        Object obj = this.f10207a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f10208b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f10207a + ", " + this.f10208b + ')';
    }
}
