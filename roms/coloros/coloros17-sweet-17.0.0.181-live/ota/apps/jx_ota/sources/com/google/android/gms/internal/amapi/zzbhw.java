package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbhw implements zzbia {
    final /* synthetic */ zzbhx zza;
    private final zzavq zzb;
    private zzbcf zzc;

    public zzbhw(zzbhx zzbhxVar, zzavq zzavqVar) {
        Objects.requireNonNull(zzbhxVar);
        this.zza = zzbhxVar;
        y.l(zzavqVar, "observer");
        this.zzb = zzavqVar;
    }

    public static /* bridge */ /* synthetic */ void zzc(zzbhw zzbhwVar, zzbcf zzbcfVar) {
        zzbhwVar.zzc = zzbcfVar;
        zzbhwVar.zza.zzk.zzb(zzbcfVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbia
    public final void zzd(zzbcf zzbcfVar, zzbhz zzbhzVar, zzazu zzazuVar) {
        int i9 = zzbwa.zza;
        zzbhx zzbhxVar = this.zza;
        zzawz zzawzVarZzs = zzbhxVar.zzs();
        if (zzbcfVar.zzb() == zzbcb.CANCELLED && zzawzVarZzs != null && zzawzVarZzs.zzi()) {
            zzbcfVar = zzbhxVar.zzh.zzc();
            zzazuVar = new zzazu();
        }
        zzbhxVar.zzd.execute(new zzbhu(this, zzbwa.zza(), zzbcfVar, zzazuVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbia
    public final void zze(zzazu zzazuVar) {
        int i9 = zzbwa.zza;
        this.zza.zzd.execute(new zzbhs(this, zzbwa.zza(), zzazuVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzf(zzbtd zzbtdVar) {
        int i9 = zzbwa.zza;
        this.zza.zzd.execute(new zzbht(this, zzbwa.zza(), zzbtdVar));
    }

    @Override // com.google.android.gms.internal.amapi.zzbte
    public final void zzg() {
        zzbhx zzbhxVar = this.zza;
        if (zzbhxVar.zzc.zzb().zza()) {
            return;
        }
        zzbhxVar.zzd.execute(new zzbhv(this, zzbwa.zza()));
    }
}
