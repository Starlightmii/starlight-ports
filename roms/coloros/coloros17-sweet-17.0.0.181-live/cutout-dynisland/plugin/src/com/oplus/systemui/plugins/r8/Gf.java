package com.oplus.systemui.plugins.r8;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class Gf extends FutureTask {
    public Hf b;

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        try {
            if (isCancelled()) {
                this.b = null;
                return;
            }
            try {
                this.b.d((Ff) get());
            } catch (InterruptedException | ExecutionException e) {
                this.b.d(new Ff(e));
            }
            this.b = null;
        } catch (Throwable th) {
            this.b = null;
            throw th;
        }
    }
}
