package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzbly extends zzbku {
    private final zzbig zza;
    private final zzbhn zzb;

    public /* synthetic */ zzbly(zzbig zzbigVar, zzbhn zzbhnVar, zzbmg zzbmgVar) {
        this.zza = zzbigVar;
        this.zzb = zzbhnVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbku
    public final zzbig zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzbku, com.google.android.gms.internal.amapi.zzbib
    public final zzbhy zze(zzazz zzazzVar, zzazu zzazuVar, zzavm zzavmVar, zzavz[] zzavzVarArr) {
        return new zzblx(this, this.zza.zze(zzazzVar, zzazuVar, zzavmVar, zzavzVarArr));
    }
}
