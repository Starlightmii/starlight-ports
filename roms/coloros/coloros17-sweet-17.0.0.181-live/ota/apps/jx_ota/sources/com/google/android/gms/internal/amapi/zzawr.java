package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
final class zzawr {
    static final zzaws zza;

    static {
        zzaws zzbcpVar;
        AtomicReference atomicReference = new AtomicReference();
        try {
            zzbcpVar = (zzaws) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(zzaws.class).getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e3) {
            atomicReference.set(e3);
            zzbcpVar = new zzbcp();
        } catch (Exception e10) {
            throw new RuntimeException("Storage override failed to initialize", e10);
        }
        zza = zzbcpVar;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            zzawu.zza.logp(Level.FINE, "io.grpc.Context$LazyStorage", "<clinit>", "Storage override doesn't exist. Using default", th);
        }
    }
}
