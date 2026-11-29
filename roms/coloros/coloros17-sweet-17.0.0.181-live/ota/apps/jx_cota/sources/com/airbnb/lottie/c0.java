package com.airbnb.lottie;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends FutureTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2789b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, Callable callable, int i7) {
        super(callable);
        this.f2788a = i7;
        this.f2789b = obj;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        switch (this.f2788a) {
            case 0:
                d0 d0Var = (d0) this.f2789b;
                if (!isCancelled()) {
                    try {
                        d0Var.c((b0) get());
                    } catch (InterruptedException | ExecutionException e10) {
                        d0Var.c(new b0(e10));
                        return;
                    }
                    break;
                }
                break;
            default:
                com.oplus.anim.m mVar = (com.oplus.anim.m) this.f2789b;
                if (!isCancelled()) {
                    try {
                        mVar.c((com.oplus.anim.l) get());
                    } catch (InterruptedException | ExecutionException e11) {
                        mVar.c(new com.oplus.anim.l(e11));
                    }
                    break;
                }
                break;
        }
    }
}
