package com.oplus.systemui.plugins.seedling.engine.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectException extends RuntimeException {
    private final Object obj;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectException(Object obj, String str, Throwable th) {
        super((str == null || str.length() == 0) ? th.getMessage() : str, th);
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.obj = obj;
    }

    public final Object a() {
        return this.obj;
    }
}
