package com.google.android.gms.internal.amapi;

import android.os.Parcel;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbfd extends zzbfi {
    private final boolean zzg;

    @Nullable
    private zzbcf zzh;

    @Nullable
    private zzazu zzi;

    public zzbfd(zzber zzberVar, zzavg zzavgVar, int i9, boolean z10) {
        super(zzberVar, zzavgVar, i9, null);
        this.zzg = z10;
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final void zza(zzbcf zzbcfVar) {
        ((zzbia) this.zzf).zzd(zzbcfVar, zzbhz.PROCESSED, new zzazu());
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final void zzb() {
        this.zze.zze(this.zzi);
        this.zze.zzp(this.zzh);
        zzm(zzbff.CLOSED);
        ((zzbia) this.zzf).zzd(this.zzh, zzbhz.PROCESSED, this.zzi);
        this.zza.zzs(this);
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final void zzc(int i9, Parcel parcel) throws zzbcg {
        zzazu zzazuVarZza = zzbfv.zza(parcel, this.zzb);
        this.zze.zzd(zzazuVarZza);
        ((zzbia) this.zzf).zze(zzazuVarZza);
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final void zzd(int i9, Parcel parcel) throws zzbcg {
        this.zzh = zzbha.zzb(i9, parcel);
        this.zzi = zzbfv.zza(parcel, this.zzb);
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final boolean zze() {
        return this.zzg;
    }
}
