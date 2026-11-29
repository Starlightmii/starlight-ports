package com.oplus.anim;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class m extends FutureTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f7307a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Callable callable) {
        super(callable);
        this.f7307a = nVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        n nVar = this.f7307a;
        if (isCancelled()) {
            return;
        }
        try {
            nVar.c((l) get());
        } catch (InterruptedException | ExecutionException e3) {
            nVar.c(new l(e3));
        }
    }
}
