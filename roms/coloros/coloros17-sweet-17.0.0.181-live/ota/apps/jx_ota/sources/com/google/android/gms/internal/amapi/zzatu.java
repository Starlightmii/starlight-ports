package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzatu extends zzats {
    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzarm zzarmVar = (zzarm) obj;
        zzatt zzattVar = zzarmVar.zzc;
        if (zzattVar != zzatt.zzc()) {
            return zzattVar;
        }
        zzatt zzattVarZzf = zzatt.zzf();
        zzarmVar.zzc = zzattVarZzf;
        return zzattVarZzf;
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* synthetic */ Object zzb() {
        return zzatt.zzf();
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* synthetic */ Object zzc(Object obj) {
        zzatt zzattVar = (zzatt) obj;
        zzattVar.zzh();
        return zzattVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* bridge */ /* synthetic */ void zzd(Object obj, int i9, int i10) {
        ((zzatt) obj).zzj((i9 << 3) | 5, Integer.valueOf(i10));
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* bridge */ /* synthetic */ void zze(Object obj, int i9, long j2) {
        ((zzatt) obj).zzj((i9 << 3) | 1, Long.valueOf(j2));
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* bridge */ /* synthetic */ void zzf(Object obj, int i9, Object obj2) {
        ((zzatt) obj).zzj((i9 << 3) | 3, (zzatt) obj2);
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* bridge */ /* synthetic */ void zzg(Object obj, int i9, zzaqj zzaqjVar) {
        ((zzatt) obj).zzj((i9 << 3) | 2, zzaqjVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i9, long j2) {
        ((zzatt) obj).zzj(i9 << 3, Long.valueOf(j2));
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final void zzi(Object obj) {
        ((zzarm) obj).zzc.zzh();
    }

    @Override // com.google.android.gms.internal.amapi.zzats
    public final /* synthetic */ void zzj(Object obj, Object obj2) {
        ((zzarm) obj).zzc = (zzatt) obj2;
    }
}
