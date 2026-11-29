package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbei {

    @Nullable
    zzbcv zza;

    @Nullable
    List zzb;

    @Nullable
    zzbom zzc;
    final zzbom zzd = zzbsz.zzc(zzblf.zzl);
    zzbdq zze = zzbdm.zzd();
    final zzbdh zzf = zzbdh.zza;

    public final zzbei zza(zzbom zzbomVar) {
        this.zzc = zzbomVar;
        return this;
    }

    public final zzbei zzb(zzbcv zzbcvVar) {
        this.zza = zzbcvVar;
        return this;
    }

    public final zzbei zzc(zzbdq zzbdqVar) {
        y.l(zzbdqVar, "serverSecurityPolicy");
        this.zze = zzbdqVar;
        return this;
    }

    public final zzbei zzd(List list) {
        this.zzb = list;
        return this;
    }

    public final zzbel zze() {
        return new zzbel(this, null);
    }
}
