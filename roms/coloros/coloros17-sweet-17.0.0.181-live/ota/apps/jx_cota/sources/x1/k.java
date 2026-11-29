package x1;

import java.lang.reflect.Type;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class k implements f0, w1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigDecimal f10286a = BigDecimal.valueOf(-9007199254740991L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigDecimal f10287b = BigDecimal.valueOf(9007199254740991L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f10288c = new k();

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.P(o0.WriteNullNumberAsZero);
            return;
        }
        BigDecimal bigDecimal = (BigDecimal) obj;
        int iScale = bigDecimal.scale();
        String string = (!o0.a(i7, n0Var.f10318c, o0.WriteBigDecimalAsPlain) || iScale < -100 || iScale >= 100) ? bigDecimal.toString() : bigDecimal.toPlainString();
        if (iScale == 0 && string.length() >= 16 && o0.a(i7, n0Var.f10318c, o0.BrowserCompatible) && (bigDecimal.compareTo(f10286a) < 0 || bigDecimal.compareTo(f10287b) > 0)) {
            n0Var.Q(string);
            return;
        }
        n0Var.write(string);
        if (n0Var.o(o0.WriteClassName) && type != BigDecimal.class && bigDecimal.scale() == 0) {
            n0Var.write(46);
        }
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        try {
            v1.g gVar = bVar.f9718e;
            int i7 = gVar.f9751a;
            if (i7 == 2) {
                BigDecimal bigDecimalO = gVar.o();
                gVar.Q(16);
                return bigDecimalO;
            }
            if (i7 == 3) {
                BigDecimal bigDecimalO2 = gVar.o();
                gVar.Q(16);
                return bigDecimalO2;
            }
            Object objI = bVar.I(null);
            if (objI == null) {
                return null;
            }
            return b2.q.e(objI);
        } catch (Exception e10) {
            throw new s1.d(okio.a.g(obj, "parseDecimal error, field : "), e10);
        }
    }

    @Override // w1.r
    public final int d() {
        return 2;
    }
}
