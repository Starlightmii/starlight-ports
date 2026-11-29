package kotlin;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10914a;

    public /* synthetic */ j(long j2) {
        this.f10914a = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j2 = ((j) obj).f10914a;
        long j3 = this.f10914a ^ Long.MIN_VALUE;
        long j4 = j2 ^ Long.MIN_VALUE;
        if (j3 < j4) {
            return -1;
        }
        return j3 == j4 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f10914a == ((j) obj).f10914a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f10914a);
    }

    public final String toString() {
        long j2 = this.f10914a;
        if (j2 >= 0) {
            hg.k.d(10);
            String string = Long.toString(j2, 10);
            kotlin.jvm.internal.j.f(string, "toString(...)");
            return string;
        }
        long j3 = 10;
        long j4 = ((j2 >>> 1) / j3) << 1;
        long j10 = j2 - (j4 * j3);
        if (j10 >= j3) {
            j10 -= j3;
            j4++;
        }
        hg.k.d(10);
        String string2 = Long.toString(j4, 10);
        kotlin.jvm.internal.j.f(string2, "toString(...)");
        hg.k.d(10);
        String string3 = Long.toString(j10, 10);
        kotlin.jvm.internal.j.f(string3, "toString(...)");
        return string2.concat(string3);
    }
}
