package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f6743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.common.base.o f6744b;

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void afterDone() {
        maybePropagateCancellationTo(this.f6743a);
        this.f6743a = null;
        this.f6744b = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String pendingToString() {
        String str;
        d0 d0Var = this.f6743a;
        com.google.common.base.o oVar = this.f6744b;
        String strPendingToString = super.pendingToString();
        if (d0Var != null) {
            str = "inputFuture=[" + d0Var + "], ";
        } else {
            str = "";
        }
        if (oVar == null) {
            if (strPendingToString != null) {
                return androidx.view.e.l(str, strPendingToString);
            }
            return null;
        }
        return str + "function=[" + oVar + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = this.f6743a;
        com.google.common.base.o oVar = this.f6744b;
        if ((isCancelled() | (d0Var == null)) || (oVar == null)) {
            return;
        }
        this.f6743a = null;
        if (d0Var.isCancelled()) {
            setFuture(d0Var);
            return;
        }
        try {
            com.google.common.base.y.s(d0Var.isDone(), "Future was expected to be done: %s", d0Var);
            try {
                Object objApply = oVar.apply(w.c(d0Var));
                this.f6744b = null;
                set(objApply);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    setException(th);
                } finally {
                    this.f6744b = null;
                }
            }
        } catch (Error e3) {
            setException(e3);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e10) {
            setException(e10.getCause());
        } catch (Exception e11) {
            setException(e11);
        }
    }
}
