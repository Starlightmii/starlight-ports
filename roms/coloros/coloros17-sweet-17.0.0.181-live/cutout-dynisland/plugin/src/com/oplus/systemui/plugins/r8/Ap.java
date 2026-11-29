package com.oplus.systemui.plugins.r8;

import com.coe.expr.ExpressionException;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class Ap extends AbstractC0397na {
    public final Jn a;

    public Ap(Jn name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0397na
    public final BigDecimal a(C0222h2 visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(this, "expr");
        String str = this.a.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) visitor.c;
        String lowerCase = str.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase()");
        BigDecimal bigDecimal = (BigDecimal) linkedHashMap.get(lowerCase);
        if (bigDecimal != null) {
            return bigDecimal;
        }
        throw new ExpressionException("Undefined variable '" + str + '\'');
    }
}
