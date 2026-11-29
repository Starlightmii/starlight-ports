package com.oplus.systemui.plugins.r8;

import com.coe.expr.ExpressionException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class G2 extends AbstractC0397na {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public G2(Jn operator, AbstractC0397na right, int i) {
        this.a = i;
        switch (i) {
            case 1:
                Intrinsics.checkNotNullParameter(operator, "operator");
                Intrinsics.checkNotNullParameter(right, "right");
                this.b = operator;
                this.c = right;
                break;
            default:
                Intrinsics.checkNotNullParameter(operator, "name");
                Intrinsics.checkNotNullParameter(right, "value");
                this.b = operator;
                this.c = right;
                break;
        }
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0397na
    public final BigDecimal a(C0222h2 visitor) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(this, "expr");
                BigDecimal bigDecimalD = visitor.d((AbstractC0397na) this.c);
                String str = ((Jn) this.b).b;
                LinkedHashMap linkedHashMap = (LinkedHashMap) visitor.c;
                Pair pair = new Pair(str, bigDecimalD);
                linkedHashMap.put(pair.c(), pair.d());
                return bigDecimalD;
            case 1:
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(this, "expr");
                BigDecimal bigDecimalD2 = visitor.d((AbstractC0397na) this.c);
                int iOrdinal = ((Jn) this.b).a.ordinal();
                if (iOrdinal == 1) {
                    BigDecimal bigDecimalNegate = bigDecimalD2.negate();
                    Intrinsics.checkNotNull(bigDecimalNegate);
                    return bigDecimalNegate;
                }
                if (iOrdinal == 6) {
                    return visitor.m(bigDecimalD2, new BigDecimal(0.5d));
                }
                Intrinsics.checkNotNullParameter("Invalid unary operator", "message");
                throw new ExpressionException("Invalid unary operator");
            default:
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(this, "expr");
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) visitor.a;
                String str2 = (String) this.b;
                String lowerCase = str2.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
                AbstractC0705yb abstractC0705yb = (AbstractC0705yb) linkedHashMap2.get(lowerCase);
                if (abstractC0705yb == null) {
                    throw new ExpressionException("Undefined function '" + str2 + '\'');
                }
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = new ArrayList(I6.W(arrayList));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    arrayList2.add(visitor.d((AbstractC0397na) obj));
                }
                return abstractC0705yb.a(arrayList2);
        }
    }

    public G2(String name, ArrayList arguments) {
        this.a = 2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.b = name;
        this.c = arguments;
    }
}
