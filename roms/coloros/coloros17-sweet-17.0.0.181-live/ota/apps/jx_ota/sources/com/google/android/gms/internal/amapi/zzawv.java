package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class zzawv {
    public static zzbcf zza(zzawu zzawuVar) {
        y.l(zzawuVar, "context must not be null");
        if (!zzawuVar.zzk()) {
            return null;
        }
        Throwable thZzc = zzawuVar.zzc();
        if (thZzc == null) {
            return zzbcf.zzb.zzh("io.grpc.Context was cancelled without error");
        }
        if (thZzc instanceof TimeoutException) {
            return zzbcf.zzd.zzh(thZzc.getMessage()).zzg(thZzc);
        }
        zzbcf zzbcfVarZzf = zzbcf.zzf(thZzc);
        return (zzbcb.UNKNOWN.equals(zzbcfVarZzf.zzb()) && zzbcfVarZzf.zzk() == thZzc) ? zzbcf.zzb.zzh("Context cancelled").zzg(thZzc) : zzbcfVarZzf.zzg(thZzc);
    }
}
