package pa;

/* JADX INFO: loaded from: classes.dex */
public class f implements Iterable, la.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8307c;

    public f(int i7, int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i11 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f8305a = i7;
        this.f8306b = e.s(i7, i10, i11);
        this.f8307c = i11;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final g iterator() {
        return new g(this.f8305a, this.f8306b, this.f8307c);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return this.f8305a == fVar.f8305a && this.f8306b == fVar.f8306b && this.f8307c == fVar.f8307c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f8305a * 31) + this.f8306b) * 31) + this.f8307c;
    }

    public boolean isEmpty() {
        int i7 = this.f8307c;
        int i10 = this.f8306b;
        int i11 = this.f8305a;
        if (i7 > 0) {
            return i11 > i10;
        }
        return i11 < i10;
    }

    public String toString() {
        StringBuilder sb;
        int i7 = this.f8306b;
        int i10 = this.f8305a;
        int i11 = this.f8307c;
        if (i11 > 0) {
            sb = new StringBuilder();
            sb.append(i10);
            sb.append("..");
            sb.append(i7);
            sb.append(" step ");
        } else {
            sb = new StringBuilder();
            sb.append(i10);
            sb.append(" downTo ");
            sb.append(i7);
            sb.append(" step ");
            i11 = -i11;
        }
        sb.append(i11);
        return sb.toString();
    }
}
