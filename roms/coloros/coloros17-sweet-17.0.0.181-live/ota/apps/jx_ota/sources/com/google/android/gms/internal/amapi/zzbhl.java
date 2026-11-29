package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class zzbhl implements zzbie {
    private final zzbie zza;

    public zzbhl(zzbie zzbieVar, zzavi zzaviVar, Executor executor) {
        y.l(zzbieVar, "delegate");
        this.zza = zzbieVar;
        y.l(executor, "appExecutor");
    }

    @Override // com.google.android.gms.internal.amapi.zzbie, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.zza.close();
    }

    @Override // com.google.android.gms.internal.amapi.zzbie
    public final zzbig zza(SocketAddress socketAddress, zzbid zzbidVar, zzavp zzavpVar) {
        return new zzbhk(this, this.zza.zza(socketAddress, zzbidVar, zzavpVar), zzbidVar.zzf());
    }

    @Override // com.google.android.gms.internal.amapi.zzbie
    public final ScheduledExecutorService zzb() {
        return this.zza.zzb();
    }
}
