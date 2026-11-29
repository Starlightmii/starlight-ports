package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzbok implements zzbad {
    private final List zza;
    private final zzbab zzb;

    public zzbok(List list, zzbab zzbabVar) {
        this.zza = ImmutableList.copyOf((Collection) list);
        this.zzb = zzbabVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbad
    public final void zza(zzazh zzazhVar, long j2, List list, List list2) {
        zzbac.zza(this, zzazhVar, 1L, list, list2);
        for (zzbae zzbaeVar : this.zza) {
            if (zzbaeVar.zza() <= zzazhVar.zza()) {
                this.zzb.zzd();
                zzbaeVar.zzd();
            }
            zzbaeVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbad
    public final void zzb(zzazi zzaziVar, long j2, List list, List list2) {
        zzbac.zzb(this, zzaziVar, j2, list, list2);
        for (zzbae zzbaeVar : this.zza) {
            if (zzbaeVar.zza() <= zzaziVar.zza()) {
                this.zzb.zzd();
                zzbaeVar.zzd();
            }
            zzbaeVar.zzc();
        }
    }
}
