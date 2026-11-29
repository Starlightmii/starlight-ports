package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzbmz implements Executor {
    private final zzbom zza;
    private Executor zzb;

    public zzbmz(zzbom zzbomVar) {
        y.l(zzbomVar, "executorPool");
        this.zza = zzbomVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        zza().execute(runnable);
    }

    public final synchronized Executor zza() {
        try {
            if (this.zzb == null) {
                Executor executor = (Executor) this.zza.zza();
                Executor executor2 = this.zzb;
                if (executor == null) {
                    throw new NullPointerException(y.y("%s.getObject()", executor2));
                }
                this.zzb = executor;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zzb;
    }

    public final synchronized void zzb() {
        Executor executor = this.zzb;
        if (executor != null) {
            this.zza.zzb(executor);
            this.zzb = null;
        }
    }
}
