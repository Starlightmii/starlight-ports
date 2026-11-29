package com.oplus.systemui.plugins.r8;

import com.coe.expr.internal.TokenType;
import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Jn {
    public final TokenType a;
    public final String b;
    public final BigDecimal c;

    public Jn(TokenType type, String lexeme, BigDecimal bigDecimal) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(lexeme, "lexeme");
        this.a = type;
        this.b = lexeme;
        this.c = bigDecimal;
    }

    public final String toString() {
        return this.a + ' ' + this.b + ' ' + this.c;
    }
}
