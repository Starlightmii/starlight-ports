package x1;

import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public final class r implements f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f10354b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DecimalFormat f10355a;

    static {
        r rVar = new r();
        rVar.f10355a = null;
        f10354b = rVar;
    }

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.P(o0.WriteNullNumberAsZero);
            return;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
            n0Var.N();
            return;
        }
        DecimalFormat decimalFormat = this.f10355a;
        if (decimalFormat == null) {
            n0Var.E(dDoubleValue, true);
        } else {
            n0Var.write(decimalFormat.format(dDoubleValue));
        }
    }
}
