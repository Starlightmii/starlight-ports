package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbrs implements Runnable {
    private final zzawm zza;
    private final Throwable zzb;

    public zzbrs(zzawm zzawmVar, Throwable th) {
        this.zza = zzawmVar;
        this.zzb = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzj(this.zzb);
    }
}
