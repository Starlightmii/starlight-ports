package vf;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13465b;
    public final int c;

    public a(int i9, int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i11 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f13464a = i9;
        this.f13465b = u4.d.G(i9, i10, i11);
        this.c = i11;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f13464a != aVar.f13464a || this.f13465b != aVar.f13465b || this.c != aVar.c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.c + (((this.f13464a * 31) + this.f13465b) * 31);
    }

    public boolean isEmpty() {
        int i9 = this.c;
        int i10 = this.f13465b;
        int i11 = this.f13464a;
        if (i9 > 0) {
            if (i11 <= i10) {
                return false;
            }
        } else if (i11 >= i10) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b(this.f13464a, this.f13465b, this.c);
    }

    public String toString() {
        StringBuilder sb2;
        int i9 = this.f13465b;
        int i10 = this.f13464a;
        int i11 = this.c;
        if (i11 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append("..");
            sb2.append(i9);
            sb2.append(" step ");
        } else {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(" downTo ");
            sb2.append(i9);
            sb2.append(" step ");
            i11 = -i11;
        }
        sb2.append(i11);
        return sb2.toString();
    }
}
