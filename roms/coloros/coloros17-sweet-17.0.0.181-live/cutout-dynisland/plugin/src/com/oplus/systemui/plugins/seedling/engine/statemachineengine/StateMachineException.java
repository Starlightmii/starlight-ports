package com.oplus.systemui.plugins.seedling.engine.statemachineengine;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class StateMachineException extends RuntimeException {
    private final r arg;
    private final AbstractC0825d state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StateMachineException(r arg, AbstractC0825d state, String str, Throwable th) {
        super(str == null ? th != null ? th.getMessage() : null : str, th);
        Intrinsics.checkNotNullParameter(arg, "arg");
        Intrinsics.checkNotNullParameter(state, "state");
        this.arg = arg;
        this.state = state;
    }
}
