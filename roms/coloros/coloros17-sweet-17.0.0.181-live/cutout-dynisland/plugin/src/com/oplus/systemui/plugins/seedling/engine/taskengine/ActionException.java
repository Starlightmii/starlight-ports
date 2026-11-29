package com.oplus.systemui.plugins.seedling.engine.taskengine;

import com.oplus.systemui.plugins.seedling.engine.utils.ObjectException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class ActionException extends ObjectException {
    private final Object arg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionException(c action, Object obj, Throwable th) {
        super(action, th.getMessage(), th);
        Intrinsics.checkNotNullParameter(action, "action");
        this.arg = obj;
    }
}
