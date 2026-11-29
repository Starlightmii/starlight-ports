package com.oplus.systemui.plugins.r8;

import java.lang.reflect.InvocationTargetException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class En extends C0602uk implements Runnable {
    public final long f;

    public En(long j, Continuation continuation) {
        super(continuation, continuation.getContext());
        this.f = j;
    }

    @Override // com.oplus.systemui.plugins.r8.C0261id
    public final String G() {
        return super.G() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        G8.b(this.d);
        m(new TimeoutCancellationException("Timed out waiting for " + this.f + " ms", this));
    }
}
