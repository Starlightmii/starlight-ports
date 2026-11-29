package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes.dex */
final class TrustedListenableFutureTask$TrustedFutureInterruptibleAsyncTask extends InterruptibleTask<d0> {
    private final f callable;
    final /* synthetic */ t0 this$0;

    public TrustedListenableFutureTask$TrustedFutureInterruptibleAsyncTask(t0 t0Var, f fVar) {
        this.this$0 = t0Var;
        fVar.getClass();
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public void afterRanInterruptiblyFailure(Throwable th) {
        this.this$0.setException(th);
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public final boolean isDone() {
        return this.this$0.isDone();
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public String toPendingString() {
        throw null;
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public void afterRanInterruptiblySuccess(d0 d0Var) {
        this.this$0.setFuture(d0Var);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.common.util.concurrent.InterruptibleTask
    public d0 runInterruptibly() throws Exception {
        throw null;
    }
}
