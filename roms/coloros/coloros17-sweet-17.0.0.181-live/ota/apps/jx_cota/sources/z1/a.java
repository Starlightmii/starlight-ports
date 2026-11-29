package z1;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.money.Monetary;
import org.javamoney.moneta.Money;
import s1.e;
import v1.b;
import w1.r;
import x1.f0;
import x1.n0;
import x1.o0;
import x1.x;

/* JADX INFO: loaded from: classes.dex */
public final class a implements f0, r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10890a = new a();

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        Money money = (Money) obj;
        if (money == null) {
            xVar.o();
            return;
        }
        n0 n0Var = xVar.j;
        BigDecimal numberStripped = money.getNumberStripped();
        n0Var.write(123);
        n0Var.F("numberStripped");
        if (numberStripped == null) {
            n0Var.N();
        } else {
            int iScale = numberStripped.scale();
            n0Var.write((!n0Var.o(o0.WriteBigDecimalAsPlain) || iScale < -100 || iScale >= 100) ? numberStripped.toString() : numberStripped.toPlainString());
        }
        n0Var.H(',', "currency", money.getCurrency().getCurrencyCode());
        n0Var.write(125);
    }

    @Override // w1.r
    public final Object b(b bVar, Type type, Object obj) {
        String strN;
        e eVarO = bVar.O();
        Object obj2 = eVarO.get("currency");
        if (obj2 instanceof e) {
            strN = ((e) obj2).n("currencyCode");
        } else {
            strN = obj2 instanceof String ? (String) obj2 : null;
        }
        Object obj3 = eVarO.get("numberStripped");
        if ((obj3 instanceof BigDecimal) || (obj3 instanceof Integer) || (obj3 instanceof BigInteger)) {
            return Money.of((Number) obj3, Monetary.getCurrency(strN, new String[0]));
        }
        throw new UnsupportedOperationException();
    }

    @Override // w1.r
    public final int d() {
        return 0;
    }
}
