package com.google.android.gms.internal.amapi;

import android.content.Context;
import com.google.common.base.y;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbdb extends zzaxg {
    private final zzbob zza;
    private final zzbee zzb;

    private zzbdb(@Nullable zzbcv zzbcvVar, @Nullable String str, Context context, zzbdc zzbdcVar) {
        zzbee zzbeeVar = new zzbee();
        zzbeeVar.zze(context);
        zzbeeVar.zzb(zzbdcVar);
        this.zzb = zzbeeVar;
        if (zzbcvVar != null) {
            this.zza = new zzbob(zzbcvVar, zzbcvVar.zze(), null, null, zzbeeVar, null);
        } else {
            this.zza = new zzbob(null, null, null, zzbeeVar, null);
        }
        zzf(60L, TimeUnit.SECONDS);
    }

    public static zzbdb zze(zzbcv zzbcvVar, Context context) {
        y.l(zzbcvVar, "directAddress");
        return new zzbdb(zzbcvVar, null, context, zzbdc.zza());
    }

    @Override // com.google.android.gms.internal.amapi.zzaxf, com.google.android.gms.internal.amapi.zzazl
    public final zzazj zza() {
        zzbee zzbeeVar = this.zzb;
        zzbob zzbobVar = this.zza;
        zzbeeVar.zzc(zzbobVar.zzh());
        zzbobVar.zzg(zzbcw.zza, zzbeeVar.zza());
        return zzbobVar.zza();
    }

    @Override // com.google.android.gms.internal.amapi.zzaxg, com.google.android.gms.internal.amapi.zzaxf
    public final zzazl zzb() {
        return this.zza;
    }

    public final zzbdb zzf(long j2, TimeUnit timeUnit) {
        this.zza.zzf(j2, timeUnit);
        return this;
    }

    public final zzbdb zzg(zzbdn zzbdnVar) {
        this.zzb.zzd(zzbdnVar);
        return this;
    }
}
