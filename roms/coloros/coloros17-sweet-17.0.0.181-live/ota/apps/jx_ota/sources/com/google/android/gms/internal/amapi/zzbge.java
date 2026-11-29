package com.google.android.gms.internal.amapi;

import android.os.Parcel;
import com.google.common.base.y;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbge extends zzbgg {

    @Nullable
    private zzazu zza;

    @Nullable
    private zzbcf zzb;

    @Nullable
    private zzazu zzc;

    public zzbge(zzber zzberVar, int i9, zzbtb zzbtbVar) {
        super(zzberVar, i9, zzbtbVar, null);
    }

    @Override // com.google.android.gms.internal.amapi.zzbgg
    public final int zza(Parcel parcel) throws zzbcg, IOException {
        zzbfv.zzb(parcel, this.zza);
        return 0;
    }

    @Override // com.google.android.gms.internal.amapi.zzbgg
    public final int zzb(Parcel parcel) throws zzbcg, IOException {
        int iZza = zzbha.zza(parcel, this.zzb);
        zzbfv.zzb(parcel, this.zzc);
        zzk();
        return iZza;
    }

    public final void zzc(zzbcf zzbcfVar, zzazu zzazuVar) throws zzbcg {
        if (this.zzb != null) {
            return;
        }
        y.q(this.zzc == null);
        this.zzb = zzbcfVar;
        this.zzc = zzazuVar;
        zzh();
        zzi();
        zzj();
    }

    public final void zzd(zzazu zzazuVar) throws zzbcg {
        this.zza = zzazuVar;
        zzh();
        zzj();
    }

    public final void zze(@Nullable zzazu zzazuVar, @Nullable InputStream inputStream, zzbcf zzbcfVar, zzazu zzazuVar2) throws zzbcg {
        if (this.zzb != null) {
            return;
        }
        if (zzazuVar != null) {
            this.zza = zzazuVar;
        }
        zzh();
        if (inputStream != null) {
            zzg(inputStream);
        }
        y.q(this.zzc == null);
        this.zzb = zzbcfVar;
        this.zzc = zzazuVar2;
        zzi();
        zzj();
    }
}
