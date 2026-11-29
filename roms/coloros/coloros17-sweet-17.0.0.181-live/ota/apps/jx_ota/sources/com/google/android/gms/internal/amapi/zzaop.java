package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzaop extends zzaoy {
    private String zza;
    private zzapb zzb;

    @Override // com.google.android.gms.internal.amapi.zzaoy
    public final zzaoy zza(zzapb zzapbVar) {
        this.zzb = zzapbVar;
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzaoy
    public final zzaoy zzb(String str) {
        this.zza = str;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.amapi.zzaoy
    public final zzapc zzc() {
        String str = this.zza;
        if (str == null) {
            throw new IllegalStateException("Missing required properties: service");
        }
        return new zzaor(str, null, this.zzb, 0 == true ? 1 : 0);
    }
}
