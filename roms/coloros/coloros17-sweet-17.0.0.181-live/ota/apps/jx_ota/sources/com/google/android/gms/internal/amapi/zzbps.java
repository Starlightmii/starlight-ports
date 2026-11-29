package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbps implements Thread.UncaughtExceptionHandler {
    public zzbps(zzbrb zzbrbVar) {
        Objects.requireNonNull(zzbrbVar);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        throw new zzbci(zzbcf.zzf(th).zzh("Uncaught exception in the SynchronizationContext. Re-thrown."), null);
    }
}
