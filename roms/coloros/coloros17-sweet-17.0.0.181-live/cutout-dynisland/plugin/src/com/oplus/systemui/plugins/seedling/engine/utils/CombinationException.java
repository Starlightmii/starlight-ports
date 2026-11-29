package com.oplus.systemui.plugins.seedling.engine.utils;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class CombinationException extends RuntimeException {
    private final List<Throwable> exceptions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombinationException(String str, ArrayList exceptions) {
        super(str);
        Intrinsics.checkNotNullParameter(exceptions, "exceptions");
        this.exceptions = exceptions;
    }
}
