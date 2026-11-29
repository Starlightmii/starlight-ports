package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l.l f1922a = new l.l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l.e f1923b = new l.e();

    public final void a(s1 s1Var, v0 v0Var) {
        l.l lVar = this.f1922a;
        d2 d2VarA = (d2) lVar.getOrDefault(s1Var, null);
        if (d2VarA == null) {
            d2VarA = d2.a();
            lVar.put(s1Var, d2VarA);
        }
        d2VarA.f1893c = v0Var;
        d2VarA.f1891a |= 8;
    }

    public final v0 b(s1 s1Var, int i7) {
        d2 d2Var;
        v0 v0Var;
        l.l lVar = this.f1922a;
        int iE = lVar.e(s1Var);
        if (iE >= 0 && (d2Var = (d2) lVar.l(iE)) != null) {
            int i10 = d2Var.f1891a;
            if ((i10 & i7) != 0) {
                int i11 = i10 & (~i7);
                d2Var.f1891a = i11;
                if (i7 == 4) {
                    v0Var = d2Var.f1892b;
                } else {
                    if (i7 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    v0Var = d2Var.f1893c;
                }
                if ((i11 & 12) == 0) {
                    lVar.j(iE);
                    d2Var.f1891a = 0;
                    d2Var.f1892b = null;
                    d2Var.f1893c = null;
                    d2.d.c(d2Var);
                }
                return v0Var;
            }
        }
        return null;
    }

    public final void c(s1 s1Var) {
        d2 d2Var = (d2) this.f1922a.getOrDefault(s1Var, null);
        if (d2Var == null) {
            return;
        }
        d2Var.f1891a &= -2;
    }

    public final void d(s1 s1Var) {
        l.e eVar = this.f1923b;
        for (int iF = eVar.f() - 1; iF >= 0; iF--) {
            if (s1Var == eVar.g(iF)) {
                Object[] objArr = eVar.f6849c;
                Object obj = objArr[iF];
                Object obj2 = l.e.f6846e;
                if (obj == obj2) {
                    break;
                }
                objArr[iF] = obj2;
                eVar.f6847a = true;
                break;
            }
        }
        d2 d2Var = (d2) this.f1922a.remove(s1Var);
        if (d2Var != null) {
            d2Var.f1891a = 0;
            d2Var.f1892b = null;
            d2Var.f1893c = null;
            d2.d.c(d2Var);
        }
    }
}
