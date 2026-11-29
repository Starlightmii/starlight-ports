package com.oplus.systemui.plugins.r8;

import com.coe.expr.ExpressionException;
import com.oplus.seedling.sdk.seedling.SeedlingUIData;
import java.math.BigDecimal;
import java.math.MathContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0223h3 extends AbstractC0397na {
    public final /* synthetic */ int a;
    public final AbstractC0397na b;
    public final Jn c;
    public final AbstractC0397na d;

    public C0223h3(AbstractC0397na left, Jn operator, AbstractC0397na right, int i) {
        this.a = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(left, "left");
                Intrinsics.checkNotNullParameter(operator, "operator");
                Intrinsics.checkNotNullParameter(right, "right");
                this.b = left;
                this.c = operator;
                this.d = right;
                break;
            default:
                Intrinsics.checkNotNullParameter(left, "left");
                Intrinsics.checkNotNullParameter(operator, "operator");
                Intrinsics.checkNotNullParameter(right, "right");
                this.b = left;
                this.c = operator;
                this.d = right;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0397na
    public final BigDecimal a(C0222h2 visitor) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(this, "expr");
                BigDecimal bigDecimalD = visitor.d(this.b);
                BigDecimal bigDecimalD2 = visitor.d(this.d);
                Jn jn = this.c;
                int iOrdinal = jn.a.ordinal();
                MathContext mathContext = (MathContext) visitor.b;
                switch (iOrdinal) {
                    case 0:
                        BigDecimal bigDecimalAdd = bigDecimalD.add(bigDecimalD2);
                        Intrinsics.checkNotNullExpressionValue(bigDecimalAdd, "this.add(other)");
                        return bigDecimalAdd;
                    case 1:
                        BigDecimal bigDecimalSubtract = bigDecimalD.subtract(bigDecimalD2);
                        Intrinsics.checkNotNullExpressionValue(bigDecimalSubtract, "this.subtract(other)");
                        return bigDecimalSubtract;
                    case 2:
                        BigDecimal bigDecimalMultiply = bigDecimalD.multiply(bigDecimalD2);
                        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "this.multiply(other)");
                        return bigDecimalMultiply;
                    case 3:
                        BigDecimal bigDecimalDivide = bigDecimalD.divide(bigDecimalD2, mathContext);
                        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "divide(...)");
                        return bigDecimalDivide;
                    case 4:
                        BigDecimal bigDecimalRemainder = bigDecimalD.remainder(bigDecimalD2, mathContext);
                        Intrinsics.checkNotNullExpressionValue(bigDecimalRemainder, "remainder(...)");
                        return bigDecimalRemainder;
                    case 5:
                        return visitor.m(bigDecimalD, bigDecimalD2);
                    case 6:
                    case 7:
                    default:
                        throw new ExpressionException("Invalid binary operator '" + jn.b + '\'');
                    case 8:
                        return C0222h2.p(Intrinsics.areEqual(bigDecimalD, bigDecimalD2));
                    case 9:
                        return C0222h2.p(!Intrinsics.areEqual(bigDecimalD, bigDecimalD2));
                    case 10:
                        return C0222h2.p(bigDecimalD.compareTo(bigDecimalD2) > 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_SHORT /* 11 */:
                        return C0222h2.p(bigDecimalD.compareTo(bigDecimalD2) >= 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_LONG /* 12 */:
                        return C0222h2.p(bigDecimalD.compareTo(bigDecimalD2) < 0);
                    case SeedlingUIData.REMIND_LEVEL_STRONG_ALWAYS /* 13 */:
                        return C0222h2.p(bigDecimalD.compareTo(bigDecimalD2) <= 0);
                }
            default:
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(this, "expr");
                Jn jn2 = this.c;
                int iOrdinal2 = jn2.a.ordinal();
                AbstractC0397na abstractC0397na = this.b;
                AbstractC0397na abstractC0397na2 = this.d;
                if (iOrdinal2 == 14) {
                    BigDecimal bigDecimalD3 = visitor.d(abstractC0397na);
                    BigDecimal bigDecimal = BigDecimal.ZERO;
                    if (Intrinsics.areEqual(bigDecimalD3, bigDecimal)) {
                        return C0222h2.p(!Intrinsics.areEqual(visitor.d(abstractC0397na2), bigDecimal));
                    }
                    BigDecimal ONE = BigDecimal.ONE;
                    Intrinsics.checkNotNullExpressionValue(ONE, "ONE");
                    return ONE;
                }
                if (iOrdinal2 != 15) {
                    throw new ExpressionException("Invalid logical operator '" + jn2.b + '\'');
                }
                BigDecimal bigDecimalD4 = visitor.d(abstractC0397na);
                BigDecimal ZERO = BigDecimal.ZERO;
                if (!Intrinsics.areEqual(bigDecimalD4, ZERO)) {
                    return C0222h2.p(!Intrinsics.areEqual(visitor.d(abstractC0397na2), ZERO));
                }
                Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
                return ZERO;
        }
    }
}
