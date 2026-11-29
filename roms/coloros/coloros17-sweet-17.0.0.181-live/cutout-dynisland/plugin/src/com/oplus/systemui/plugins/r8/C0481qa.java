package com.oplus.systemui.plugins.r8;

import com.coe.expr.ExpressionException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.qa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0481qa extends AbstractC0705yb {
    public final /* synthetic */ int a;

    public /* synthetic */ C0481qa(int i) {
        this.a = i;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0705yb
    public final BigDecimal a(ArrayList arguments) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() != 1) {
                    Intrinsics.checkNotNullParameter("ceil requires one argument", "message");
                    throw new ExpressionException("ceil requires one argument");
                }
                BigDecimal scale = ((BigDecimal) L6.b0(arguments)).setScale(0, RoundingMode.CEILING);
                Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
                return scale;
            default:
                Intrinsics.checkNotNullParameter(arguments, "arguments");
                if (arguments.size() == 1) {
                    return new BigDecimal(Math.cbrt(((BigDecimal) L6.b0(arguments)).doubleValue()));
                }
                Intrinsics.checkNotNullParameter("cbrt requires one argument", "message");
                throw new ExpressionException("cbrt requires one argument");
        }
    }
}
