package pa;

/* JADX INFO: loaded from: classes.dex */
public final class h extends f {
    public static final h d = new h(1, 0, 1);

    @Override // pa.f
    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        if (isEmpty() && ((h) obj).isEmpty()) {
            return true;
        }
        h hVar = (h) obj;
        if (this.f8305a == hVar.f8305a) {
            return this.f8306b == hVar.f8306b;
        }
        return false;
    }

    @Override // pa.f
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f8305a * 31) + this.f8306b;
    }

    @Override // pa.f
    public final boolean isEmpty() {
        return this.f8305a > this.f8306b;
    }

    @Override // pa.f
    public final String toString() {
        return this.f8305a + ".." + this.f8306b;
    }
}
