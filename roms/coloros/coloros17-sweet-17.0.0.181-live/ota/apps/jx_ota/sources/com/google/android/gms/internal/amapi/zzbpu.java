package com.google.android.gms.internal.amapi;

import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
final class zzbpu implements Runnable {
    final /* synthetic */ Collection zza;
    final /* synthetic */ zzbqz zzb;
    final /* synthetic */ boolean zzc;
    final /* synthetic */ Future zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ Future zzf;
    final /* synthetic */ zzbrb zzg;

    public zzbpu(zzbrb zzbrbVar, Collection collection, zzbqz zzbqzVar, boolean z10, Future future, boolean z11, Future future2) {
        this.zza = collection;
        this.zzb = zzbqzVar;
        this.zzc = z10;
        this.zzd = future;
        this.zze = z11;
        this.zzf = future2;
        Objects.requireNonNull(zzbrbVar);
        this.zzg = zzbrbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (zzbqz zzbqzVar : this.zza) {
            if (zzbqzVar != this.zzb) {
                zzbqzVar.zza.zzb(zzbrb.zza);
            }
        }
        if (this.zzc) {
            Future future = this.zzd;
            if (future != null) {
                future.cancel(false);
            }
            if (!this.zze) {
                zzbrb zzbrbVar = this.zzg;
                if (zzbrbVar.zzw.decrementAndGet() == Integer.MIN_VALUE) {
                    zzbco zzbcoVar = (zzbco) zzbrbVar.zzh;
                    zzbcoVar.zzc(new zzbpt(this));
                    zzbcoVar.zzb();
                }
            }
        }
        Future future2 = this.zzf;
        if (future2 != null) {
            future2.cancel(false);
        }
        this.zzg.zzq();
    }
}
