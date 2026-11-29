package com.google.android.gms.internal.amapi;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class zzbpf extends zzayy {
    final /* synthetic */ zzbph zza;
    private final AtomicBoolean zzb;

    public /* synthetic */ zzbpf(zzbph zzbphVar, zzbpg zzbpgVar) {
        Objects.requireNonNull(zzbphVar);
        this.zza = zzbphVar;
        this.zzb = new AtomicBoolean(false);
    }

    @Override // com.google.android.gms.internal.amapi.zzayy
    public final zzayt zza(zzayu zzayuVar) {
        if (this.zzb.compareAndSet(false, true)) {
            final zzbph zzbphVar = this.zza;
            zzbco zzbcoVarZzb = zzbphVar.zzf.zzb();
            Objects.requireNonNull(zzbphVar);
            zzbcoVarZzb.zzc(new Runnable() { // from class: com.google.android.gms.internal.amapi.zzbpe
                @Override // java.lang.Runnable
                public final void run() {
                    zzbphVar.zzc();
                }
            });
            zzbcoVarZzb.zzb();
        }
        return zzayt.zzc();
    }
}
