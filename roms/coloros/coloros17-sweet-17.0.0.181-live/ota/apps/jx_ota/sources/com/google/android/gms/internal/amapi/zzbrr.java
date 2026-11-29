package com.google.android.gms.internal.amapi;

import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbrr extends zzbbs {
    private final zzazz zza;
    private final zzavg zzb;
    private final String zzc;

    public zzbrr(zzazz zzazzVar, zzavg zzavgVar, @Nullable String str) {
        this.zza = zzazzVar;
        this.zzb = zzavgVar;
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbrr)) {
            return false;
        }
        zzbrr zzbrrVar = (zzbrr) obj;
        return Objects.equals(this.zza, zzbrrVar.zza) && Objects.equals(this.zzb, zzbrrVar.zzb) && Objects.equals(this.zzc, zzbrrVar.zzc);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, this.zzc);
    }
}
