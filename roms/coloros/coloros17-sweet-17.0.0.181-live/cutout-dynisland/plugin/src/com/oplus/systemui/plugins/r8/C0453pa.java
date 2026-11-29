package com.oplus.systemui.plugins.r8;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0453pa extends AbstractC0705yb {
    public final /* synthetic */ C0667x1 a;

    public C0453pa(C0667x1 c0667x1) {
        this.a = c0667x1;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0705yb
    public final BigDecimal a(ArrayList arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        BigDecimal bigDecimalMultiply = new BigDecimal(Math.random()).multiply((arguments.isEmpty() || ((BigDecimal) L6.b0(arguments)).compareTo(BigDecimal.ZERO) == 0) ? BigDecimal.ONE : (BigDecimal) L6.b0(arguments));
        C0667x1 c0667x1 = this.a;
        BigDecimal scale = bigDecimalMultiply.setScale(((MathContext) ((C0222h2) c0667x1.c).b).getPrecision(), ((MathContext) ((C0222h2) c0667x1.c).b).getRoundingMode());
        Intrinsics.checkNotNullExpressionValue(scale, "setScale(...)");
        return scale;
    }
}
