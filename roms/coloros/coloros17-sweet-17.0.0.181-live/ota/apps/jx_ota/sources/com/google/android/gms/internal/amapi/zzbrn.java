package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbrn implements Executor, Runnable {
    private static final Logger zza = Logger.getLogger(zzbrn.class.getName());
    private static final zzbrj zzb;
    private final Executor zzc;
    private final Queue zzd = new ConcurrentLinkedQueue();
    private volatile int zze = 0;

    static {
        zzbrj zzbrlVar;
        zzbrm zzbrmVar = null;
        try {
            zzbrlVar = new zzbrk(AtomicIntegerFieldUpdater.newUpdater(zzbrn.class, "zze"), zzbrmVar);
        } catch (Throwable th) {
            zza.logp(Level.SEVERE, "io.grpc.internal.SerializingExecutor", "getAtomicHelper", "FieldUpdaterAtomicHelper failed", th);
            zzbrlVar = new zzbrl(zzbrmVar);
        }
        zzb = zzbrlVar;
    }

    public zzbrn(Executor executor) {
        y.l(executor, "'executor' must not be null.");
        this.zzc = executor;
    }

    private final void zzc(@Nullable Runnable runnable) {
        if (zzb.zzb(this, 0, -1)) {
            try {
                this.zzc.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.zzd.remove(runnable);
                }
                zzb.zza(this, 0);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        y.l(runnable, "'r' must not be null.");
        this.zzd.add(runnable);
        zzc(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            try {
                Runnable runnable = (Runnable) this.zzd.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e3) {
                    zza.logp(Level.SEVERE, "io.grpc.internal.SerializingExecutor", "run", "Exception while executing runnable " + runnable.toString(), (Throwable) e3);
                }
            } catch (Throwable th) {
                zzb.zza(this, 0);
                throw th;
            }
        }
        zzb.zza(this, 0);
        if (this.zzd.isEmpty()) {
            return;
        }
        zzc(null);
    }
}
