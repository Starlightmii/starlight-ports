package com.google.android.gms.internal.amapi;

import com.google.common.annotations.GoogleInternal;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzakm implements zzakn {
    public static final zzakm zza = new zzakj();

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LogSite{ class=");
        sb2.append(zzb());
        sb2.append(", method=");
        sb2.append(zzd());
        sb2.append(", line=");
        sb2.append(zza());
        if (zzc() != null) {
            sb2.append(", file=");
            sb2.append(zzc());
        }
        if (zze() != null) {
            sb2.append(", filePath=");
            sb2.append(zze());
        }
        sb2.append(" }");
        return sb2.toString();
    }

    public abstract int zza();

    public abstract String zzb();

    public abstract String zzc();

    public abstract String zzd();

    @GoogleInternal
    public String zze() {
        return null;
    }
}
