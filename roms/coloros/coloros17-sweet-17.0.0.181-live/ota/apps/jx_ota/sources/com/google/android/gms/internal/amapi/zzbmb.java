package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbmb implements Runnable {
    final /* synthetic */ zzbme zza;

    public zzbmb(zzbme zzbmeVar) {
        Objects.requireNonNull(zzbmeVar);
        this.zza = zzbmeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbme zzbmeVar = this.zza;
        zzbmh zzbmhVar = zzbmeVar.zzc;
        zzbmhVar.zzB = null;
        if (zzbmhVar.zzx != null) {
            y.p("Unexpected non-null activeTransport", zzbmhVar.zzv == null);
            zzbmeVar.zza.zzr(zzbmhVar.zzx);
            return;
        }
        zzbig zzbigVar = zzbmeVar.zza;
        if (zzbmhVar.zzu == zzbigVar) {
            zzbmhVar.zzv = zzbigVar;
            zzbmhVar.zzu = null;
            zzbmhVar.zzy = zzbmhVar.zzm.zza();
            zzbmh.zzD(zzbmhVar, zzawi.READY);
            zzbmhVar.zzz.zzb(zzbmhVar.zzA, zzbme.zzc(zzbmeVar, zzbmhVar.zzm.zza(), zzbaq.zza), zzbme.zzc(zzbmeVar, zzbmhVar.zzm.zza(), zzaxd.zzb), zzbme.zzb(zzbmeVar, (zzbbf) zzbmhVar.zzm.zza().zzc(zzbkx.zza)));
        }
    }
}
