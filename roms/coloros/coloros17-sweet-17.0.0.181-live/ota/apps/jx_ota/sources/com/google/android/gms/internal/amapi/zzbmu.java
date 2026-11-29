package com.google.android.gms.internal.amapi;

import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbmu extends zzbrb {
    final /* synthetic */ zzazz zza;
    final /* synthetic */ zzavm zzb;
    final /* synthetic */ zzawu zzc;
    final /* synthetic */ zzbmv zzd;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzbmu(zzbmv zzbmvVar, zzazz zzazzVar, zzazu zzazuVar, zzavm zzavmVar, zzbrc zzbrcVar, zzblg zzblgVar, zzawu zzawuVar) {
        this.zza = zzazzVar;
        this.zzb = zzavmVar;
        this.zzc = zzawuVar;
        Objects.requireNonNull(zzbmvVar);
        this.zzd = zzbmvVar;
        zzbnv zzbnvVar = zzbmvVar.zzb;
        super(zzazzVar, zzazuVar, zzbnvVar.zzZ, zzbnvVar.zzaa, zzbnvVar.zzab, zzbnv.zzN(zzbnvVar, zzavmVar), zzbmvVar.zzb.zzp.zzb(), zzbrcVar, zzblgVar, zzbmvVar.zza);
    }

    @Override // com.google.android.gms.internal.amapi.zzbrb
    public final zzbcf zzo() {
        zzbnt zzbntVar = this.zzd.zzb.zzK;
        synchronized (zzbntVar.zza) {
            try {
                zzbcf zzbcfVar = zzbntVar.zzc;
                if (zzbcfVar != null) {
                    return zzbcfVar;
                }
                zzbntVar.zzb.add(this);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbrb
    public final zzbhy zzp(zzazu zzazuVar, zzavw zzavwVar, int i9, boolean z10, boolean z11) {
        zzavm zzavmVarZzf = this.zzb.zzf(zzavwVar);
        zzavz[] zzavzVarArrZzf = zzblf.zzf(zzavmVarZzf, zzazuVar, i9, z10, z11);
        zzawu zzawuVarZza = this.zzc.zza();
        try {
            return this.zzd.zzb.zzJ.zze(this.zza, zzazuVar, zzavmVarZzf, zzavzVarArrZzf);
        } finally {
            this.zzc.zzh(zzawuVarZza);
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbrb
    public final void zzq() {
        zzbcf zzbcfVar;
        zzbnt zzbntVar = this.zzd.zzb.zzK;
        synchronized (zzbntVar.zza) {
            try {
                zzbntVar.zzb.remove(this);
                if (zzbntVar.zzb.isEmpty()) {
                    zzbcfVar = zzbntVar.zzc;
                    zzbntVar.zzb = new HashSet();
                } else {
                    zzbcfVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbcfVar != null) {
            zzbntVar.zzd.zzJ.zzr(zzbcfVar);
        }
    }
}
