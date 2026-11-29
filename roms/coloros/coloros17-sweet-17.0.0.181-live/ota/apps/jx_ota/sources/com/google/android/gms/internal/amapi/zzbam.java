package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Collections;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbam {
    private zzbch zza = zzbch.zzc(Collections.emptyList());
    private zzavg zzb = zzavg.zza;

    @Nullable
    private zzbaj zzc;

    public final zzbam zza(zzbch zzbchVar) {
        y.l(zzbchVar, "StatusOr addresses cannot be null.");
        this.zza = zzbchVar;
        return this;
    }

    public final zzbam zzb(zzavg zzavgVar) {
        this.zzb = zzavgVar;
        return this;
    }

    public final zzbam zzc(@Nullable zzbaj zzbajVar) {
        this.zzc = zzbajVar;
        return this;
    }

    public final zzban zzd() {
        return new zzban(this.zza, this.zzb, this.zzc);
    }
}
