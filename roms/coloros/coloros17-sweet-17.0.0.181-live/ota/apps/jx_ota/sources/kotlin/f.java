package kotlin;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f10889a;

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return kotlin.jvm.internal.j.i(this.f10889a & 255, ((f) obj).f10889a & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f10889a == ((f) obj).f10889a;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f10889a);
    }

    public final String toString() {
        return String.valueOf(this.f10889a & 255);
    }
}
