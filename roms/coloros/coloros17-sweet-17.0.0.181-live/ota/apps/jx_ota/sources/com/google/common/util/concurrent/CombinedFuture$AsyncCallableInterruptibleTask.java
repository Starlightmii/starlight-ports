package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class CombinedFuture$AsyncCallableInterruptibleTask extends CombinedFuture$CombinedFutureInterruptibleTask<d0> {
    private final f callable;
    final /* synthetic */ l this$0;

    public CombinedFuture$AsyncCallableInterruptibleTask(l lVar, f fVar, Executor executor) {
        super(lVar, executor);
        fVar.getClass();
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public String toPendingString() {
        throw null;
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public d0 runInterruptibly() throws Exception {
        throw null;
    }

    @Override // com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask
    public void setValue(d0 d0Var) {
        throw null;
    }
}
