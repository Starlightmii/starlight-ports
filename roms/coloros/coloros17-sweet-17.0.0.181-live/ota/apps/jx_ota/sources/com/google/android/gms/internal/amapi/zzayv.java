package com.google.android.gms.internal.amapi;

import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzayv {
    private List zza;
    private zzavg zzb = zzavg.zza;

    @Nullable
    private Object zzc;

    public final zzayv zza(List list) {
        this.zza = list;
        return this;
    }

    public final zzayv zzb(zzavg zzavgVar) {
        this.zzb = zzavgVar;
        return this;
    }

    public final zzayv zzc(@Nullable Object obj) {
        this.zzc = obj;
        return this;
    }

    public final zzayw zzd() {
        return new zzayw(this.zza, this.zzb, this.zzc, null);
    }
}
