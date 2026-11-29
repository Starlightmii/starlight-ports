package com.google.android.gms.internal.amapi;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
final class zzbcp extends zzaws {
    private static final Logger zzb = Logger.getLogger(zzbcp.class.getName());
    static final ThreadLocal zza = new ThreadLocal();

    @Override // com.google.android.gms.internal.amapi.zzaws
    public final zzawu zza() {
        zzawu zzawuVar = (zzawu) zza.get();
        return zzawuVar == null ? zzawu.zzb : zzawuVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzaws
    public final zzawu zzb(zzawu zzawuVar) {
        zzawu zzawuVarZza = zza();
        zza.set(zzawuVar);
        return zzawuVarZza;
    }

    @Override // com.google.android.gms.internal.amapi.zzaws
    public final void zzc(zzawu zzawuVar, zzawu zzawuVar2) {
        if (zza() != zzawuVar) {
            zzb.logp(Level.SEVERE, "io.grpc.ThreadLocalContextStorage", "detach", "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (zzawuVar2 != zzawu.zzb) {
            zza.set(zzawuVar2);
        } else {
            zza.set(null);
        }
    }
}
