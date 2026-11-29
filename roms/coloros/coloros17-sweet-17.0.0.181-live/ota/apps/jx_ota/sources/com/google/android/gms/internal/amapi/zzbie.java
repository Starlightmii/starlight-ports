package com.google.android.gms.internal.amapi;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public interface zzbie extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    zzbig zza(SocketAddress socketAddress, zzbid zzbidVar, zzavp zzavpVar);

    ScheduledExecutorService zzb();
}
