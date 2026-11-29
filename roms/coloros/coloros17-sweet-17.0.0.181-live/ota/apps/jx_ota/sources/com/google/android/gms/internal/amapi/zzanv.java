package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzanv extends zzanw {
    private final zzanu zza;

    private zzanv(zzall zzallVar, int i9, zzanu zzanuVar) {
        super(zzallVar, i9);
        this.zza = zzanuVar;
        StringBuilder sb2 = new StringBuilder("%");
        zzallVar.zzh(sb2);
        sb2.append(true != zzallVar.zzk() ? 't' : 'T');
        sb2.append(zzanuVar.zza());
    }

    public static zzanw zza(zzanu zzanuVar, zzall zzallVar, int i9) {
        return new zzanv(zzallVar, i9, zzanuVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzanw
    public final void zzb(zzanx zzanxVar, Object obj) {
        zzanxVar.zze(obj, this.zza, zzd());
    }
}
