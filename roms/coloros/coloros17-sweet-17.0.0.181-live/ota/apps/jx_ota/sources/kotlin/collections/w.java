package kotlin.collections;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10879b;

    public w(int i9, Object obj) {
        this.f10878a = i9;
        this.f10879b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f10878a == wVar.f10878a && kotlin.jvm.internal.j.b(this.f10879b, wVar.f10879b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f10878a) * 31;
        Object obj = this.f10879b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f10878a + ", value=" + this.f10879b + ')';
    }
}
