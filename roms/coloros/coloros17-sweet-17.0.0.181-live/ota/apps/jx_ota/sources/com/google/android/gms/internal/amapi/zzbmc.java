package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbmc implements Runnable {
    final /* synthetic */ zzbka zza;
    final /* synthetic */ zzbcf zzb;
    final /* synthetic */ zzbme zzc;

    public zzbmc(zzbme zzbmeVar, zzbka zzbkaVar, zzbcf zzbcfVar) {
        this.zza = zzbkaVar;
        this.zzb = zzbcfVar;
        Objects.requireNonNull(zzbmeVar);
        this.zzc = zzbmeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbme zzbmeVar = this.zzc;
        zzbmh zzbmhVar = zzbmeVar.zzc;
        if (zzbmhVar.zzw.zza() == zzawi.SHUTDOWN) {
            return;
        }
        zzbig zzbigVar = zzbmeVar.zza;
        if (zzbmhVar.zzv == zzbigVar) {
            zzbmhVar.zzv = null;
            zzbmhVar.zzm.zzd();
            zzbmh.zzD(zzbmhVar, zzawi.IDLE);
            zzbmhVar.zzz.zzc(zzbmhVar.zzA, zzbme.zzc(zzbmeVar, zzbmhVar.zzm.zza(), zzbaq.zza), zzbme.zzc(zzbmeVar, zzbmhVar.zzm.zza(), zzaxd.zzb), this.zza.zza(), zzbme.zzb(zzbmeVar, (zzbbf) zzbmhVar.zzm.zza().zzc(zzbkx.zza)));
            return;
        }
        if (zzbmhVar.zzu == zzbigVar) {
            zzbmhVar.zzz.zza(zzbmhVar.zzA, zzbme.zzc(zzbmeVar, zzbmhVar.zzm.zza(), zzbaq.zza), zzbme.zzc(zzbmeVar, zzbmhVar.zzm.zza(), zzaxd.zzb));
            y.s(zzbmhVar.zzw.zza() == zzawi.CONNECTING, "Expected state is CONNECTING, actual state is %s", zzbmhVar.zzw.zza());
            zzbmhVar.zzm.zzc();
            if (zzbmhVar.zzm.zzg()) {
                zzbmh.zzH(zzbmhVar);
                return;
            }
            zzbmhVar.zzu = null;
            zzbmhVar.zzm.zzd();
            zzbmh.zzG(zzbmhVar, this.zzb);
        }
    }
}
