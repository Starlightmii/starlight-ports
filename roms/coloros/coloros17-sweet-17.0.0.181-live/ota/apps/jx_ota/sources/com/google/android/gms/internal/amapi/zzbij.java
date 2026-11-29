package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
abstract class zzbij implements Runnable {
    private final zzawu zza;

    public zzbij(zzawu zzawuVar) {
        this.zza = zzawuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzawu zzawuVarZza = this.zza.zza();
        try {
            zza();
        } finally {
            this.zza.zzh(zzawuVarZza);
        }
    }

    public abstract void zza();
}
