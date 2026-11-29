package com.google.android.gms.internal.amapi;

import android.content.Context;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzbee {
    Context zza;
    zzbom zzb;
    zzbdc zzc = zzbdc.zza();
    final zzbom zzd = zzbsz.zzc(zzblf.zzl);
    zzbdn zze = zzbdm.zzc();
    final zzbda zzf = zzbda.zza;
    final zzbdh zzg = zzbdh.zza;
    final zzbfy zzh = zzbgc.zzb;

    public final Context zza() {
        return this.zza;
    }

    public final zzbee zzb(zzbdc zzbdcVar) {
        y.l(zzbdcVar, "channelCredentials");
        this.zzc = zzbdcVar;
        return this;
    }

    public final zzbee zzc(zzbom zzbomVar) {
        y.l(zzbomVar, "offloadExecutorPool");
        this.zzb = zzbomVar;
        return this;
    }

    public final zzbee zzd(zzbdn zzbdnVar) {
        y.l(zzbdnVar, "securityPolicy");
        this.zze = zzbdnVar;
        return this;
    }

    public final zzbee zze(Context context) {
        context.getClass();
        this.zza = context;
        return this;
    }

    public final /* synthetic */ zzbie zzf() {
        return new zzbeg(this, null);
    }
}
