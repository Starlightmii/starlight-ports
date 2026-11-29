package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbqp implements zzbqi {
    final /* synthetic */ zzbrb zza;

    public zzbqp(zzbrb zzbrbVar) {
        Objects.requireNonNull(zzbrbVar);
        this.zza = zzbrbVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbqi
    public final void zza(zzbqz zzbqzVar) {
        zzbqzVar.zza.zzl(new zzbqy(this.zza, zzbqzVar));
    }
}
