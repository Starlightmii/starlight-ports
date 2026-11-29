package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbro implements zzawn {
    final /* synthetic */ zzbrp zza;

    public zzbro(zzbrp zzbrpVar) {
        Objects.requireNonNull(zzbrpVar);
        this.zza = zzbrpVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzawn
    public final void zza(zzawu zzawuVar) {
        if (zzawuVar.zzc() != null) {
            this.zza.zza.zzi = true;
        }
    }
}
