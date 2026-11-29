package com.google.android.gms.internal.amapi;

import dc.a;
import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzbms implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ zzbnv zza;

    public zzbms(zzbnv zzbnvVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zza = zzbnvVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        zzbnv zzbnvVar = this.zza;
        zzbnv.zza.logp(Level.SEVERE, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", a.u("[", String.valueOf(zzbnvVar.zzc()), "] Uncaught exception in the SynchronizationContext. Panic!"), th);
        try {
            zzbnvVar.zzab(th);
        } catch (Throwable th2) {
            zzbnv.zza.logp(Level.SEVERE, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", a.u("[", String.valueOf(this.zza.zzc()), "] Uncaught exception while panicking"), th2);
        }
    }
}
