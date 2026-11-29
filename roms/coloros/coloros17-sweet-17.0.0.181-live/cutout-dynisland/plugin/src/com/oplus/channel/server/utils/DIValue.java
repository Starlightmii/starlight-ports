package com.oplus.channel.server.utils;

import com.oplus.systemui.plugins.r8.Pd;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class DIValue<T> {
    private final T data;

    public DIValue(T t) {
        this.data = t;
    }

    public final T getValue(T t, Pd property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return this.data;
    }
}
