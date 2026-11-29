package vf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13471b;
    public final long c;

    public e(long j2, long j3) {
        this.f13470a = j2;
        if (j2 < j3) {
            long j4 = j3 % 1;
            long j10 = j2 % 1;
            long j11 = ((j4 < 0 ? j4 + 1 : j4) - (j10 < 0 ? j10 + 1 : j10)) % 1;
            j3 -= j11 < 0 ? j11 + 1 : j11;
        }
        this.f13471b = j3;
        this.c = 1L;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            if (!isEmpty() || !((e) obj).isEmpty()) {
                e eVar = (e) obj;
                if (this.f13470a == eVar.f13470a) {
                    if (this.f13471b == eVar.f13471b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j2 = this.f13470a;
        long j3 = ((long) 31) * (j2 ^ (j2 >>> 32));
        long j4 = this.f13471b;
        return (int) (j3 + (j4 ^ (j4 >>> 32)));
    }

    public final boolean isEmpty() {
        return this.f13470a > this.f13471b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d(this.f13470a, this.f13471b, this.c);
    }

    public final String toString() {
        return this.f13470a + ".." + this.f13471b;
    }
}
