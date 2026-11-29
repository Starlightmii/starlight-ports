package com.google.android.gms.internal.amapi;

import com.google.common.util.concurrent.d0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzbcx extends zzbdn {
    @Override // com.google.android.gms.internal.amapi.zzbdn
    @Deprecated
    public final zzbcf zza(int i9) {
        try {
            return (zzbcf) zzb(i9).get();
        } catch (InterruptedException e3) {
            Thread.currentThread().interrupt();
            return zzbcf.zzb.zzg(e3);
        } catch (CancellationException e10) {
            return zzbcf.zzb.zzg(e10);
        } catch (ExecutionException e11) {
            return zzbcf.zzf(e11);
        }
    }

    public abstract d0 zzb(int i9);
}
