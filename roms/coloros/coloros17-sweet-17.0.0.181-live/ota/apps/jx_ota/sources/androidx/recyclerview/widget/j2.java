package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.j f2140a = new k.j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k.e f2141b = new k.e();

    public final void a(w1 w1Var, z0 z0Var) {
        k.j jVar = this.f2140a;
        h2 h2VarA = (h2) jVar.getOrDefault(w1Var, null);
        if (h2VarA == null) {
            h2VarA = h2.a();
            jVar.put(w1Var, h2VarA);
        }
        h2VarA.c = z0Var;
        h2VarA.f2124a |= 8;
    }

    public final z0 b(w1 w1Var, int i9) {
        h2 h2Var;
        z0 z0Var;
        k.j jVar = this.f2140a;
        int iE = jVar.e(w1Var);
        if (iE >= 0 && (h2Var = (h2) jVar.j(iE)) != null) {
            int i10 = h2Var.f2124a;
            if ((i10 & i9) != 0) {
                int i11 = i10 & (~i9);
                h2Var.f2124a = i11;
                if (i9 == 4) {
                    z0Var = h2Var.f2125b;
                } else {
                    if (i9 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    z0Var = h2Var.c;
                }
                if ((i11 & 12) == 0) {
                    jVar.i(iE);
                    h2Var.f2124a = 0;
                    h2Var.f2125b = null;
                    h2Var.c = null;
                    h2.d.a(h2Var);
                }
                return z0Var;
            }
        }
        return null;
    }

    public final void c(w1 w1Var) {
        h2 h2Var = (h2) this.f2140a.getOrDefault(w1Var, null);
        if (h2Var == null) {
            return;
        }
        h2Var.f2124a &= -2;
    }

    public final void d(w1 w1Var) {
        k.e eVar = this.f2141b;
        for (int iF = eVar.f() - 1; iF >= 0; iF--) {
            if (w1Var == eVar.g(iF)) {
                Object[] objArr = eVar.c;
                Object obj = objArr[iF];
                Object obj2 = k.e.f10561e;
                if (obj == obj2) {
                    break;
                }
                objArr[iF] = obj2;
                eVar.f10562a = true;
                break;
            }
        }
        h2 h2Var = (h2) this.f2140a.remove(w1Var);
        if (h2Var != null) {
            h2Var.f2124a = 0;
            h2Var.f2125b = null;
            h2Var.c = null;
            h2.d.a(h2Var);
        }
    }
}
