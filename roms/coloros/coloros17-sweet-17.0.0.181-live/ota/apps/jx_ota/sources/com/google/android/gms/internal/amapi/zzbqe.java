package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqe implements zzbqi {
    final /* synthetic */ Object zza;
    final /* synthetic */ zzbrb zzb;

    public zzbqe(zzbrb zzbrbVar, Object obj) {
        this.zza = obj;
        Objects.requireNonNull(zzbrbVar);
        this.zzb = zzbrbVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbqi
    public final void zza(zzbqz zzbqzVar) {
        zzbqzVar.zza.zzm(this.zzb.zzd.zzc(this.zza));
        zzbqzVar.zza.zzc();
    }
}
