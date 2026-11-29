package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzbkn extends zzbol {
    private boolean zzb;
    private final zzbcf zzc;
    private final zzbhz zzd;
    private final zzavz[] zze;

    public zzbkn(zzbcf zzbcfVar, zzbhz zzbhzVar, zzavz[] zzavzVarArr) {
        y.f("error must not be OK", !zzbcfVar.zzm());
        this.zzc = zzbcfVar;
        this.zzd = zzbhzVar;
        this.zze = zzavzVarArr;
    }

    @Override // com.google.android.gms.internal.amapi.zzbol, com.google.android.gms.internal.amapi.zzbhy
    public final void zza(zzbli zzbliVar) {
        zzbliVar.zzb("error", this.zzc);
        zzbliVar.zzb("progress", this.zzd);
    }

    @Override // com.google.android.gms.internal.amapi.zzbol, com.google.android.gms.internal.amapi.zzbhy
    public final void zzl(zzbia zzbiaVar) {
        y.p("already started", !this.zzb);
        this.zzb = true;
        int i9 = 0;
        while (true) {
            zzavz[] zzavzVarArr = this.zze;
            if (i9 >= zzavzVarArr.length) {
                zzbiaVar.zzd(this.zzc, this.zzd, new zzazu());
                return;
            } else {
                zzavz zzavzVar = zzavzVarArr[i9];
                i9++;
            }
        }
    }
}
