package com.google.android.gms.internal.amapi;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
final class zzbfe extends zzbfi {
    private final zzben zzg;

    public zzbfe(zzben zzbenVar, zzavg zzavgVar, int i9) {
        super(zzbenVar, zzavgVar, i9, null);
        this.zzg = zzbenVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final void zza(zzbcf zzbcfVar) {
        ((zzbso) this.zzf).zzb(zzbcfVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final void zzb() {
        ((zzbso) this.zzf).zzc();
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final void zzc(int i9, Parcel parcel) throws zzbcg {
        zzben zzbenVar = this.zzg;
        zzavg zzavgVar = this.zzb;
        String string = parcel.readString();
        zzazu zzazuVarZza = zzbfv.zza(parcel, zzavgVar);
        zzbge zzbgeVar = new zzbge(zzbenVar, this.zzc, zzbenVar.zzd(string, zzazuVarZza));
        zzbcf zzbcfVarZza = zzbenVar.zza((i9 & 16) != 0 ? new zzbgx(this, zzbgeVar, zzavgVar) : new zzbfx(this, zzbgeVar, zzavgVar), string, zzazuVarZza);
        if (!zzbcfVarZza.zzm()) {
            zzh(zzbcfVarZza);
            return;
        }
        ((zzbso) this.zzf).getClass();
        if (this.zza.zzE()) {
            ((zzbso) this.zzf).zzg();
        }
    }

    @Override // com.google.android.gms.internal.amapi.zzbfi
    public final void zzd(int i9, Parcel parcel) {
    }

    public final void zzf(zzbcf zzbcfVar) {
        if (zzp()) {
            return;
        }
        zzm(zzbff.CLOSED);
        this.zze.zzp(zzbcfVar);
        ((zzbso) this.zzf).zzb(zzbcf.zza);
    }
}
