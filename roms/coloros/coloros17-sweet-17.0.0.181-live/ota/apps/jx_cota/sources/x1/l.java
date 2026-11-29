package x1;

import java.lang.reflect.Type;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class l implements f0, w1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f10301a = BigInteger.valueOf(-9007199254740991L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f10302b = BigInteger.valueOf(9007199254740991L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f10303c = new l();

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.P(o0.WriteNullNumberAsZero);
            return;
        }
        BigInteger bigInteger = (BigInteger) obj;
        String string = bigInteger.toString();
        if (string.length() < 16 || !o0.a(i7, n0Var.f10318c, o0.BrowserCompatible) || (bigInteger.compareTo(f10301a) >= 0 && bigInteger.compareTo(f10302b) <= 0)) {
            n0Var.write(string);
        } else {
            n0Var.Q(string);
        }
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        v1.g gVar = bVar.f9718e;
        if (gVar.f9751a != 2) {
            Object objI = bVar.I(null);
            if (objI == null) {
                return null;
            }
            return b2.q.f(objI);
        }
        String strT = gVar.T();
        gVar.Q(16);
        if (strT.length() <= 65535) {
            return new BigInteger(strT);
        }
        throw new s1.d("decimal overflow");
    }

    @Override // w1.r
    public final int d() {
        return 2;
    }
}
