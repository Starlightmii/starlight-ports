package com.google.android.gms.internal.amapi;

import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnt {
    final Object zza;
    Collection zzb;
    zzbcf zzc;
    final /* synthetic */ zzbnv zzd;

    public /* synthetic */ zzbnt(zzbnv zzbnvVar, zzbnu zzbnuVar) {
        Objects.requireNonNull(zzbnvVar);
        this.zzd = zzbnvVar;
        this.zza = new Object();
        this.zzb = new HashSet();
    }

    public final void zza(zzbcf zzbcfVar) {
        synchronized (this.zza) {
            try {
                if (this.zzc != null) {
                    return;
                }
                this.zzc = zzbcfVar;
                boolean zIsEmpty = this.zzb.isEmpty();
                if (zIsEmpty) {
                    this.zzd.zzJ.zzr(zzbcfVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
