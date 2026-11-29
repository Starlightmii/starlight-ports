package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzapu implements zzasy {
    static {
        int i9 = zzaqy.zzb;
        int i10 = zzapw.zza;
    }

    @Override // com.google.android.gms.internal.amapi.zzasy
    public final /* bridge */ /* synthetic */ Object zza(zzaqo zzaqoVar, zzaqy zzaqyVar) throws zzasa {
        zzatr zzatrVar;
        zzasr zzasrVar = (zzasr) zzb(zzaqoVar, zzaqyVar);
        if (zzasrVar == null || zzasrVar.zzaO()) {
            return zzasrVar;
        }
        if (zzasrVar instanceof zzaps) {
            zzatrVar = new zzatr((zzaps) zzasrVar);
        } else {
            if (zzasrVar instanceof zzapt) {
                throw null;
            }
            zzatrVar = new zzatr(zzasrVar);
        }
        throw zzatrVar.zza();
    }
}
