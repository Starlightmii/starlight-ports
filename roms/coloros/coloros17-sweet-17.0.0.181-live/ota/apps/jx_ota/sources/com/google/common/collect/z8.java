package com.google.common.collect;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class z8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6568b;
    public int c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z8 f6570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z8 f6571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public z8 f6572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public z8 f6573i;

    public z8(Object obj, int i9) {
        com.google.common.base.y.g(i9 > 0);
        this.f6567a = obj;
        this.f6568b = i9;
        this.d = i9;
        this.c = 1;
        this.f6569e = 1;
        this.f6570f = null;
        this.f6571g = null;
    }

    public final z8 a(Comparator comparator, Object obj, int i9, int[] iArr) {
        int iCompare = comparator.compare(obj, this.f6567a);
        if (iCompare < 0) {
            z8 z8Var = this.f6570f;
            if (z8Var == null) {
                iArr[0] = 0;
                b(i9, obj);
                return this;
            }
            int i10 = z8Var.f6569e;
            z8 z8VarA = z8Var.a(comparator, obj, i9, iArr);
            this.f6570f = z8VarA;
            if (iArr[0] == 0) {
                this.c++;
            }
            this.d += (long) i9;
            return z8VarA.f6569e == i10 ? this : h();
        }
        if (iCompare <= 0) {
            int i11 = this.f6568b;
            iArr[0] = i11;
            long j2 = i9;
            com.google.common.base.y.g(((long) i11) + j2 <= 2147483647L);
            this.f6568b += i9;
            this.d += j2;
            return this;
        }
        z8 z8Var2 = this.f6571g;
        if (z8Var2 == null) {
            iArr[0] = 0;
            c(i9, obj);
            return this;
        }
        int i12 = z8Var2.f6569e;
        z8 z8VarA2 = z8Var2.a(comparator, obj, i9, iArr);
        this.f6571g = z8VarA2;
        if (iArr[0] == 0) {
            this.c++;
        }
        this.d += (long) i9;
        return z8VarA2.f6569e == i12 ? this : h();
    }

    public final void b(int i9, Object obj) {
        this.f6570f = new z8(obj, i9);
        z8 z8Var = this.f6572h;
        Objects.requireNonNull(z8Var);
        TreeMultiset.access$1800(z8Var, this.f6570f, this);
        this.f6569e = Math.max(2, this.f6569e);
        this.c++;
        this.d += (long) i9;
    }

    public final void c(int i9, Object obj) {
        z8 z8Var = new z8(obj, i9);
        this.f6571g = z8Var;
        z8 z8Var2 = this.f6573i;
        Objects.requireNonNull(z8Var2);
        TreeMultiset.access$1800(this, z8Var, z8Var2);
        this.f6569e = Math.max(2, this.f6569e);
        this.c++;
        this.d += (long) i9;
    }

    public final z8 d(Object obj, Comparator comparator) {
        int iCompare = comparator.compare(obj, this.f6567a);
        if (iCompare < 0) {
            z8 z8Var = this.f6570f;
            return z8Var == null ? this : (z8) com.google.common.base.y.w(z8Var.d(obj, comparator), this);
        }
        if (iCompare == 0) {
            return this;
        }
        z8 z8Var2 = this.f6571g;
        if (z8Var2 == null) {
            return null;
        }
        return z8Var2.d(obj, comparator);
    }

    public final int e(Object obj, Comparator comparator) {
        int iCompare = comparator.compare(obj, this.f6567a);
        if (iCompare < 0) {
            z8 z8Var = this.f6570f;
            if (z8Var == null) {
                return 0;
            }
            return z8Var.e(obj, comparator);
        }
        if (iCompare <= 0) {
            return this.f6568b;
        }
        z8 z8Var2 = this.f6571g;
        if (z8Var2 == null) {
            return 0;
        }
        return z8Var2.e(obj, comparator);
    }

    public final z8 f() {
        int i9 = this.f6568b;
        this.f6568b = 0;
        z8 z8Var = this.f6572h;
        Objects.requireNonNull(z8Var);
        z8 z8Var2 = this.f6573i;
        Objects.requireNonNull(z8Var2);
        TreeMultiset.access$1900(z8Var, z8Var2);
        z8 z8Var3 = this.f6570f;
        if (z8Var3 == null) {
            return this.f6571g;
        }
        z8 z8Var4 = this.f6571g;
        if (z8Var4 == null) {
            return z8Var3;
        }
        if (z8Var3.f6569e >= z8Var4.f6569e) {
            z8 z8Var5 = this.f6572h;
            Objects.requireNonNull(z8Var5);
            z8Var5.f6570f = this.f6570f.l(z8Var5);
            z8Var5.f6571g = this.f6571g;
            z8Var5.c = this.c - 1;
            z8Var5.d = this.d - ((long) i9);
            return z8Var5.h();
        }
        z8 z8Var6 = this.f6573i;
        Objects.requireNonNull(z8Var6);
        z8Var6.f6571g = this.f6571g.m(z8Var6);
        z8Var6.f6570f = this.f6570f;
        z8Var6.c = this.c - 1;
        z8Var6.d = this.d - ((long) i9);
        return z8Var6.h();
    }

    public final z8 g(Object obj, Comparator comparator) {
        int iCompare = comparator.compare(obj, this.f6567a);
        if (iCompare > 0) {
            z8 z8Var = this.f6571g;
            return z8Var == null ? this : (z8) com.google.common.base.y.w(z8Var.g(obj, comparator), this);
        }
        if (iCompare == 0) {
            return this;
        }
        z8 z8Var2 = this.f6570f;
        if (z8Var2 == null) {
            return null;
        }
        return z8Var2.g(obj, comparator);
    }

    public final z8 h() {
        z8 z8Var = this.f6570f;
        int i9 = z8Var == null ? 0 : z8Var.f6569e;
        z8 z8Var2 = this.f6571g;
        int i10 = i9 - (z8Var2 == null ? 0 : z8Var2.f6569e);
        if (i10 == -2) {
            Objects.requireNonNull(z8Var2);
            z8 z8Var3 = this.f6571g;
            z8 z8Var4 = z8Var3.f6570f;
            int i11 = z8Var4 == null ? 0 : z8Var4.f6569e;
            z8 z8Var5 = z8Var3.f6571g;
            if (i11 - (z8Var5 != null ? z8Var5.f6569e : 0) > 0) {
                this.f6571g = z8Var3.o();
            }
            return n();
        }
        if (i10 != 2) {
            j();
            return this;
        }
        Objects.requireNonNull(z8Var);
        z8 z8Var6 = this.f6570f;
        z8 z8Var7 = z8Var6.f6570f;
        int i12 = z8Var7 == null ? 0 : z8Var7.f6569e;
        z8 z8Var8 = z8Var6.f6571g;
        if (i12 - (z8Var8 != null ? z8Var8.f6569e : 0) < 0) {
            this.f6570f = z8Var6.n();
        }
        return o();
    }

    public final void i() {
        this.c = TreeMultiset.distinctElements(this.f6571g) + TreeMultiset.distinctElements(this.f6570f) + 1;
        long j2 = this.f6568b;
        z8 z8Var = this.f6570f;
        long j3 = (z8Var == null ? 0L : z8Var.d) + j2;
        z8 z8Var2 = this.f6571g;
        this.d = (z8Var2 != null ? z8Var2.d : 0L) + j3;
        j();
    }

    public final void j() {
        z8 z8Var = this.f6570f;
        int i9 = z8Var == null ? 0 : z8Var.f6569e;
        z8 z8Var2 = this.f6571g;
        this.f6569e = Math.max(i9, z8Var2 != null ? z8Var2.f6569e : 0) + 1;
    }

    public final z8 k(Comparator comparator, Object obj, int i9, int[] iArr) {
        int iCompare = comparator.compare(obj, this.f6567a);
        if (iCompare < 0) {
            z8 z8Var = this.f6570f;
            if (z8Var == null) {
                iArr[0] = 0;
                return this;
            }
            this.f6570f = z8Var.k(comparator, obj, i9, iArr);
            int i10 = iArr[0];
            if (i10 > 0) {
                if (i9 >= i10) {
                    this.c--;
                    this.d -= (long) i10;
                } else {
                    this.d -= (long) i9;
                }
            }
            return i10 == 0 ? this : h();
        }
        if (iCompare <= 0) {
            int i11 = this.f6568b;
            iArr[0] = i11;
            if (i9 >= i11) {
                return f();
            }
            this.f6568b = i11 - i9;
            this.d -= (long) i9;
            return this;
        }
        z8 z8Var2 = this.f6571g;
        if (z8Var2 == null) {
            iArr[0] = 0;
            return this;
        }
        this.f6571g = z8Var2.k(comparator, obj, i9, iArr);
        int i12 = iArr[0];
        if (i12 > 0) {
            if (i9 >= i12) {
                this.c--;
                this.d -= (long) i12;
            } else {
                this.d -= (long) i9;
            }
        }
        return h();
    }

    public final z8 l(z8 z8Var) {
        z8 z8Var2 = this.f6571g;
        if (z8Var2 == null) {
            return this.f6570f;
        }
        this.f6571g = z8Var2.l(z8Var);
        this.c--;
        this.d -= (long) z8Var.f6568b;
        return h();
    }

    public final z8 m(z8 z8Var) {
        z8 z8Var2 = this.f6570f;
        if (z8Var2 == null) {
            return this.f6571g;
        }
        this.f6570f = z8Var2.m(z8Var);
        this.c--;
        this.d -= (long) z8Var.f6568b;
        return h();
    }

    public final z8 n() {
        com.google.common.base.y.q(this.f6571g != null);
        z8 z8Var = this.f6571g;
        this.f6571g = z8Var.f6570f;
        z8Var.f6570f = this;
        z8Var.d = this.d;
        z8Var.c = this.c;
        i();
        z8Var.j();
        return z8Var;
    }

    public final z8 o() {
        com.google.common.base.y.q(this.f6570f != null);
        z8 z8Var = this.f6570f;
        this.f6570f = z8Var.f6571g;
        z8Var.f6571g = this;
        z8Var.d = this.d;
        z8Var.c = this.c;
        i();
        z8Var.j();
        return z8Var;
    }

    public final z8 p(Comparator comparator, Object obj, int i9, int i10, int[] iArr) {
        int iCompare = comparator.compare(obj, this.f6567a);
        if (iCompare < 0) {
            z8 z8Var = this.f6570f;
            if (z8Var == null) {
                iArr[0] = 0;
                if (i9 == 0 && i10 > 0) {
                    b(i10, obj);
                }
                return this;
            }
            this.f6570f = z8Var.p(comparator, obj, i9, i10, iArr);
            int i11 = iArr[0];
            if (i11 == i9) {
                if (i10 == 0 && i11 != 0) {
                    this.c--;
                } else if (i10 > 0 && i11 == 0) {
                    this.c++;
                }
                this.d += (long) (i10 - i11);
            }
            return h();
        }
        if (iCompare <= 0) {
            int i12 = this.f6568b;
            iArr[0] = i12;
            if (i9 == i12) {
                if (i10 == 0) {
                    return f();
                }
                this.d += (long) (i10 - i12);
                this.f6568b = i10;
            }
            return this;
        }
        z8 z8Var2 = this.f6571g;
        if (z8Var2 == null) {
            iArr[0] = 0;
            if (i9 == 0 && i10 > 0) {
                c(i10, obj);
            }
            return this;
        }
        this.f6571g = z8Var2.p(comparator, obj, i9, i10, iArr);
        int i13 = iArr[0];
        if (i13 == i9) {
            if (i10 == 0 && i13 != 0) {
                this.c--;
            } else if (i10 > 0 && i13 == 0) {
                this.c++;
            }
            this.d += (long) (i10 - i13);
        }
        return h();
    }

    public final z8 q(Comparator comparator, Object obj, int i9, int[] iArr) {
        int iCompare = comparator.compare(obj, this.f6567a);
        if (iCompare < 0) {
            z8 z8Var = this.f6570f;
            if (z8Var == null) {
                iArr[0] = 0;
                if (i9 > 0) {
                    b(i9, obj);
                }
                return this;
            }
            this.f6570f = z8Var.q(comparator, obj, i9, iArr);
            if (i9 == 0 && iArr[0] != 0) {
                this.c--;
            } else if (i9 > 0 && iArr[0] == 0) {
                this.c++;
            }
            this.d += (long) (i9 - iArr[0]);
            return h();
        }
        if (iCompare <= 0) {
            int i10 = this.f6568b;
            iArr[0] = i10;
            if (i9 == 0) {
                return f();
            }
            this.d += (long) (i9 - i10);
            this.f6568b = i9;
            return this;
        }
        z8 z8Var2 = this.f6571g;
        if (z8Var2 == null) {
            iArr[0] = 0;
            if (i9 > 0) {
                c(i9, obj);
            }
            return this;
        }
        this.f6571g = z8Var2.q(comparator, obj, i9, iArr);
        if (i9 == 0 && iArr[0] != 0) {
            this.c--;
        } else if (i9 > 0 && iArr[0] == 0) {
            this.c++;
        }
        this.d += (long) (i9 - iArr[0]);
        return h();
    }

    public final String toString() {
        return new Multisets$ImmutableEntry(this.f6567a, this.f6568b).toString();
    }

    public z8() {
        this.f6567a = null;
        this.f6568b = 1;
    }
}
