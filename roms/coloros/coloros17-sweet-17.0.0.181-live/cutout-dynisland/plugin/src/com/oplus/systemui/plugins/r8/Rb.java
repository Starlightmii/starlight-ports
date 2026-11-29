package com.oplus.systemui.plugins.r8;

import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Rb extends AbstractC0397na {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public Rb(AbstractC0397na expression) {
        Intrinsics.checkNotNullParameter(expression, "expression");
        this.b = expression;
    }

    @Override // com.oplus.systemui.plugins.r8.AbstractC0397na
    public final BigDecimal a(C0222h2 visitor) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(this, "expr");
                return visitor.d((AbstractC0397na) this.b);
            default:
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(this, "expr");
                return (BigDecimal) this.b;
        }
    }

    public Rb(BigDecimal value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.b = value;
    }
}
