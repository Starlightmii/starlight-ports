package defpackage;

import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class f9 extends AbstractMap implements Serializable {
    public static final k7 i = new k7(1);
    public final boolean b;
    public e9 c;
    public final e9 f;
    public d9 g;
    public d9 h;
    public int d = 0;
    public int e = 0;
    public final Comparator a = i;

    public f9(boolean z) {
        this.b = z;
        e9 e9Var = new e9();
        e9Var.f = null;
        e9Var.g = z;
        e9Var.e = e9Var;
        e9Var.d = e9Var;
        VarHandle.storeStoreFence();
        this.f = e9Var;
    }

    public final e9 a(Object obj, boolean z) {
        int iCompareTo;
        e9 e9Var;
        e9 e9Var2 = this.c;
        k7 k7Var = i;
        Comparator comparator = this.a;
        if (e9Var2 != null) {
            Comparable comparable = comparator == k7Var ? (Comparable) obj : null;
            while (true) {
                Object obj2 = e9Var2.f;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return e9Var2;
                }
                e9 e9Var3 = iCompareTo < 0 ? e9Var2.b : e9Var2.c;
                if (e9Var3 == null) {
                    break;
                }
                e9Var2 = e9Var3;
            }
        } else {
            iCompareTo = 0;
        }
        e9 e9Var4 = e9Var2;
        if (!z) {
            return null;
        }
        e9 e9Var5 = this.f;
        if (e9Var4 != null) {
            e9Var = new e9(this.b, e9Var4, obj, e9Var5, e9Var5.e);
            if (iCompareTo < 0) {
                e9Var4.b = e9Var;
            } else {
                e9Var4.c = e9Var;
            }
            b(e9Var4, true);
        } else {
            if (comparator == k7Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            e9Var = new e9(this.b, e9Var4, obj, e9Var5, e9Var5.e);
            this.c = e9Var;
        }
        this.d++;
        this.e++;
        return e9Var;
    }

    public final void b(e9 e9Var, boolean z) {
        while (e9Var != null) {
            e9 e9Var2 = e9Var.b;
            e9 e9Var3 = e9Var.c;
            int i2 = e9Var2 != null ? e9Var2.i : 0;
            int i3 = e9Var3 != null ? e9Var3.i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                e9 e9Var4 = e9Var3.b;
                e9 e9Var5 = e9Var3.c;
                int i5 = (e9Var4 != null ? e9Var4.i : 0) - (e9Var5 != null ? e9Var5.i : 0);
                if (i5 == -1 || (i5 == 0 && !z)) {
                    e(e9Var);
                } else {
                    f(e9Var3);
                    e(e9Var);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                e9 e9Var6 = e9Var2.b;
                e9 e9Var7 = e9Var2.c;
                int i6 = (e9Var6 != null ? e9Var6.i : 0) - (e9Var7 != null ? e9Var7.i : 0);
                if (i6 == 1 || (i6 == 0 && !z)) {
                    f(e9Var);
                } else {
                    e(e9Var2);
                    f(e9Var);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                e9Var.i = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                e9Var.i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            e9Var = e9Var.a;
        }
    }

    public final void c(e9 e9Var, boolean z) {
        e9 e9Var2;
        e9 e9Var3;
        int i2;
        if (z) {
            e9 e9Var4 = e9Var.e;
            e9Var4.d = e9Var.d;
            e9Var.d.e = e9Var4;
        }
        e9 e9Var5 = e9Var.b;
        e9 e9Var6 = e9Var.c;
        e9 e9Var7 = e9Var.a;
        int i3 = 0;
        if (e9Var5 == null || e9Var6 == null) {
            if (e9Var5 != null) {
                d(e9Var, e9Var5);
                e9Var.b = null;
            } else if (e9Var6 != null) {
                d(e9Var, e9Var6);
                e9Var.c = null;
            } else {
                d(e9Var, null);
            }
            b(e9Var7, false);
            this.d--;
            this.e++;
            return;
        }
        if (e9Var5.i > e9Var6.i) {
            e9 e9Var8 = e9Var5.c;
            while (true) {
                e9 e9Var9 = e9Var8;
                e9Var3 = e9Var5;
                e9Var5 = e9Var9;
                if (e9Var5 == null) {
                    break;
                } else {
                    e9Var8 = e9Var5.c;
                }
            }
        } else {
            e9 e9Var10 = e9Var6.b;
            while (true) {
                e9Var2 = e9Var6;
                e9Var6 = e9Var10;
                if (e9Var6 == null) {
                    break;
                } else {
                    e9Var10 = e9Var6.b;
                }
            }
            e9Var3 = e9Var2;
        }
        c(e9Var3, false);
        e9 e9Var11 = e9Var.b;
        if (e9Var11 != null) {
            i2 = e9Var11.i;
            e9Var3.b = e9Var11;
            e9Var11.a = e9Var3;
            e9Var.b = null;
        } else {
            i2 = 0;
        }
        e9 e9Var12 = e9Var.c;
        if (e9Var12 != null) {
            i3 = e9Var12.i;
            e9Var3.c = e9Var12;
            e9Var12.a = e9Var3;
            e9Var.c = null;
        }
        e9Var3.i = Math.max(i2, i3) + 1;
        d(e9Var, e9Var3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.c = null;
        this.d = 0;
        this.e++;
        e9 e9Var = this.f;
        e9Var.e = e9Var;
        e9Var.d = e9Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        e9 e9VarA = null;
        if (obj != null) {
            try {
                e9VarA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return e9VarA != null;
    }

    public final void d(e9 e9Var, e9 e9Var2) {
        e9 e9Var3 = e9Var.a;
        e9Var.a = null;
        if (e9Var2 != null) {
            e9Var2.a = e9Var3;
        }
        if (e9Var3 == null) {
            this.c = e9Var2;
        } else if (e9Var3.b == e9Var) {
            e9Var3.b = e9Var2;
        } else {
            e9Var3.c = e9Var2;
        }
    }

    public final void e(e9 e9Var) {
        e9 e9Var2 = e9Var.b;
        e9 e9Var3 = e9Var.c;
        e9 e9Var4 = e9Var3.b;
        e9 e9Var5 = e9Var3.c;
        e9Var.c = e9Var4;
        if (e9Var4 != null) {
            e9Var4.a = e9Var;
        }
        d(e9Var, e9Var3);
        e9Var3.b = e9Var;
        e9Var.a = e9Var3;
        int iMax = Math.max(e9Var2 != null ? e9Var2.i : 0, e9Var4 != null ? e9Var4.i : 0) + 1;
        e9Var.i = iMax;
        e9Var3.i = Math.max(iMax, e9Var5 != null ? e9Var5.i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        d9 d9Var = this.g;
        if (d9Var != null) {
            return d9Var;
        }
        d9 d9Var2 = new d9(this, 0);
        this.g = d9Var2;
        return d9Var2;
    }

    public final void f(e9 e9Var) {
        e9 e9Var2 = e9Var.b;
        e9 e9Var3 = e9Var.c;
        e9 e9Var4 = e9Var2.b;
        e9 e9Var5 = e9Var2.c;
        e9Var.b = e9Var5;
        if (e9Var5 != null) {
            e9Var5.a = e9Var;
        }
        d(e9Var, e9Var2);
        e9Var2.c = e9Var;
        e9Var.a = e9Var2;
        int iMax = Math.max(e9Var3 != null ? e9Var3.i : 0, e9Var5 != null ? e9Var5.i : 0) + 1;
        e9Var.i = iMax;
        e9Var2.i = Math.max(iMax, e9Var4 != null ? e9Var4.i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        e9 e9VarA;
        if (obj != null) {
            try {
                e9VarA = a(obj, false);
            } catch (ClassCastException unused) {
                e9VarA = null;
            }
        } else {
            e9VarA = null;
        }
        if (e9VarA != null) {
            return e9VarA.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        d9 d9Var = this.h;
        if (d9Var != null) {
            return d9Var;
        }
        d9 d9Var2 = new d9(this, 1);
        this.h = d9Var2;
        return d9Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            k3.t("key == null");
            return null;
        }
        if (obj2 == null && !this.b) {
            k3.t("value == null");
            return null;
        }
        e9 e9VarA = a(obj, true);
        Object obj3 = e9VarA.h;
        e9VarA.h = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        e9 e9VarA;
        if (obj != null) {
            try {
                e9VarA = a(obj, false);
            } catch (ClassCastException unused) {
                e9VarA = null;
            }
        } else {
            e9VarA = null;
        }
        if (e9VarA != null) {
            c(e9VarA, true);
        }
        if (e9VarA != null) {
            return e9VarA.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.d;
    }
}
