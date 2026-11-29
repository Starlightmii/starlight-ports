package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzazv {
    private zzazw zza;
    private zzazw zzb;
    private zzazx zzc;
    private String zzd;
    private boolean zze;

    private zzazv() {
        throw null;
    }

    public final zzazv zza(String str) {
        this.zzd = str;
        return this;
    }

    public final zzazv zzb(zzazw zzazwVar) {
        this.zza = zzazwVar;
        return this;
    }

    public final zzazv zzc(zzazw zzazwVar) {
        this.zzb = zzazwVar;
        return this;
    }

    public final zzazv zzd(boolean z10) {
        this.zze = true;
        return this;
    }

    public final zzazv zze(zzazx zzazxVar) {
        this.zzc = zzazxVar;
        return this;
    }

    public final zzazz zzf() {
        return new zzazz(this.zzc, this.zzd, this.zza, this.zzb, null, false, false, this.zze, null);
    }

    public /* synthetic */ zzazv(zzazy zzazyVar) {
    }
}
