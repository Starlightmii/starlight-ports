package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbje extends zzbjz {
    final /* synthetic */ zzbjh zza;
    private final zzayu zzb;
    private final zzawu zzc;
    private final zzavz[] zzd;
    private volatile zzbcf zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zzbje(zzbjh zzbjhVar, zzayu zzayuVar, zzavz[] zzavzVarArr, zzbjg zzbjgVar) {
        super("connecting_and_lb");
        Objects.requireNonNull(zzbjhVar);
        this.zza = zzbjhVar;
        this.zzc = zzawu.zzo();
        this.zzb = zzayuVar;
        this.zzd = zzavzVarArr;
    }

    public static /* bridge */ /* synthetic */ Runnable zzp(zzbje zzbjeVar, zzbib zzbibVar, String str) {
        zzawu zzawuVarZza = zzbjeVar.zzc.zza();
        try {
            zzayu zzayuVar = zzbjeVar.zzb;
            zzbhy zzbhyVarZze = zzbibVar.zze(zzayuVar.zzc(), zzayuVar.zzb(), zzayuVar.zza(), zzbjeVar.zzd);
            return zzbjeVar.zzt(zzbhyVarZze);
        } finally {
            zzbjeVar.zzc.zzh(zzawuVarZza);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbjz, com.google.android.gms.internal.amapi.zzbhy
    public final void zza(zzbli zzbliVar) {
        if (this.zzb.zza().zzo()) {
            zzbliVar.zza("wait_for_ready");
            zzbcf zzbcfVar = this.zze;
            if (zzbcfVar != null && !zzbcfVar.zzm()) {
                zzbliVar.zzb("Last Pick Failure", zzbcfVar);
            }
        }
        super.zza(zzbliVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbjz, com.google.android.gms.internal.amapi.zzbhy
    public final void zzb(zzbcf zzbcfVar) {
        super.zzb(zzbcfVar);
        zzbjh zzbjhVar = this.zza;
        synchronized (zzbjhVar.zzb) {
            try {
                if (zzbjhVar.zzg != null) {
                    boolean zRemove = zzbjhVar.zzi.remove(this);
                    if (!zzbjhVar.zzm() && zRemove) {
                        zzbjhVar.zzd.zzc(zzbjhVar.zzf);
                        if (zzbjhVar.zzj.zzb != null) {
                            zzbjhVar.zzd.zzc(zzbjhVar.zzg);
                            zzbjhVar.zzg = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.zza.zzd.zzb();
    }

    @Override // com.google.android.gms.internal.amapi.zzbjz
    public final void zzr(zzbcf zzbcfVar) {
        int i9 = 0;
        while (true) {
            zzavz[] zzavzVarArr = this.zzd;
            if (i9 >= zzavzVarArr.length) {
                return;
            }
            zzavz zzavzVar = zzavzVarArr[i9];
            i9++;
        }
    }
}
