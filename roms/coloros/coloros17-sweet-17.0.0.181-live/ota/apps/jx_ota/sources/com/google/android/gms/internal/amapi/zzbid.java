package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class zzbid {
    private String zza = "unknown-authority";
    private zzavg zzb = zzavg.zza;

    @Nullable
    private String zzc;

    @Nullable
    private zzaxn zzd;

    public zzbid() {
        new zzbic(this);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbid)) {
            return false;
        }
        zzbid zzbidVar = (zzbid) obj;
        return this.zza.equals(zzbidVar.zza) && this.zzb.equals(zzbidVar.zzb) && Objects.equals(this.zzd, zzbidVar.zzd);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb, null, this.zzd);
    }

    public final zzavg zza() {
        return this.zzb;
    }

    public final zzbid zzb(String str) {
        y.l(str, "authority");
        this.zza = str;
        return this;
    }

    public final zzbid zzc(zzavg zzavgVar) {
        y.l(zzavgVar, "eagAttributes");
        this.zzb = zzavgVar;
        return this;
    }

    public final zzbid zzd(@Nullable zzaxn zzaxnVar) {
        this.zzd = zzaxnVar;
        return this;
    }

    public final zzbid zze(@Nullable String str) {
        this.zzc = null;
        return this;
    }

    public final String zzf() {
        return this.zza;
    }
}
