package com.google.android.gms.internal.amapi;

import java.util.concurrent.Future;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
final class zzbql {
    final Object zza;
    Future zzb;
    boolean zzc;

    public zzbql(Object obj) {
        this.zza = obj;
    }

    @CheckForNull
    public final Future zza() {
        this.zzc = true;
        return this.zzb;
    }

    public final void zzb(Future future) {
        boolean z10;
        synchronized (this.zza) {
            try {
                z10 = this.zzc;
                if (!z10) {
                    this.zzb = future;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            future.cancel(false);
        }
    }
}
