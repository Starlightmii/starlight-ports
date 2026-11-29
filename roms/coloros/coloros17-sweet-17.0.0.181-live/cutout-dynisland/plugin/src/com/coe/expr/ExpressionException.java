package com.coe.expr;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class ExpressionException extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressionException(String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
