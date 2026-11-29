package kotlin;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10892a;

    public /* synthetic */ h(int i9) {
        this.f10892a = i9;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return kotlin.jvm.internal.j.i(this.f10892a ^ Integer.MIN_VALUE, ((h) obj).f10892a ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f10892a == ((h) obj).f10892a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f10892a);
    }

    public final String toString() {
        return String.valueOf(((long) this.f10892a) & 4294967295L);
    }
}
