package vf;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    public static final c d = new c(1, 0, 1);

    @Override // vf.a
    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (this.f13464a == cVar.f13464a) {
                    if (this.f13465b == cVar.f13465b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // vf.a
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.f13465b + (this.f13464a * 31);
    }

    @Override // vf.a
    public final boolean isEmpty() {
        return this.f13464a > this.f13465b;
    }

    @Override // vf.a
    public final String toString() {
        return this.f13464a + ".." + this.f13465b;
    }
}
