package com.google.android.gms.internal.amapi;

import java.util.IdentityHashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbsv implements Runnable {
    final /* synthetic */ zzbsw zza;
    final /* synthetic */ zzbsx zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ zzbsy zzd;

    public zzbsv(zzbsy zzbsyVar, zzbsw zzbswVar, zzbsx zzbsxVar, Object obj) {
        this.zza = zzbswVar;
        this.zzb = zzbsxVar;
        this.zzc = obj;
        Objects.requireNonNull(zzbsyVar);
        this.zzd = zzbsyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbsy zzbsyVar = this.zzd;
        synchronized (zzbsyVar) {
            try {
                if (this.zza.zzb == 0) {
                    IdentityHashMap identityHashMap = zzbsyVar.zzb;
                    zzbsx zzbsxVar = this.zzb;
                    identityHashMap.remove(zzbsxVar);
                    if (zzbsyVar.zzb.isEmpty()) {
                        zzbsyVar.zzc.shutdown();
                        zzbsyVar.zzc = null;
                    }
                    zzbsxVar.zzb(this.zzc);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
