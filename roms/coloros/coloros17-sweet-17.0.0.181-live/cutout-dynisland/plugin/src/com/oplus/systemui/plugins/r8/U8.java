package com.oplus.systemui.plugins.r8;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public final class U8 implements V8 {
    public final ScheduledFuture b;

    public U8(ScheduledFuture scheduledFuture) {
        this.b = scheduledFuture;
    }

    @Override // com.oplus.systemui.plugins.r8.V8
    public final void dispose() {
        this.b.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.b + ']';
    }
}
