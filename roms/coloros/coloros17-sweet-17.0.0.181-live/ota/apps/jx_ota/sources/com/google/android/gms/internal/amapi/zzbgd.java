package com.google.android.gms.internal.amapi;

import android.os.Parcel;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class zzbgd extends zzbgg {
    private final zzazz zza;
    private final zzazu zzb;
    private final zzbtb zzc;

    public zzbgd(zzber zzberVar, int i9, zzazz zzazzVar, zzazu zzazuVar, zzbtb zzbtbVar) {
        super(zzberVar, i9, zzbtbVar, null);
        this.zza = zzazzVar;
        this.zzb = zzazuVar;
        this.zzc = zzbtbVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbgg
    public final int zza(Parcel parcel) throws zzbcg, IOException {
        zzazz zzazzVar = this.zza;
        parcel.writeString(zzazzVar.zzh());
        zzbfv.zzb(parcel, this.zzb);
        this.zzc.zzf();
        return zzazzVar.zzb().zzb() ? 16 : 0;
    }

    @Override // com.google.android.gms.internal.amapi.zzbgg
    public final int zzb(Parcel parcel) throws IOException {
        return 0;
    }

    public final void zzc(zzawz zzawzVar) {
        zzazu zzazuVar = this.zzb;
        zzazp zzazpVar = zzblf.zzb;
        zzazuVar.zzd(zzazpVar);
        zzazuVar.zzf(zzazpVar, Long.valueOf(zzawzVar.zzb(TimeUnit.NANOSECONDS)));
    }
}
