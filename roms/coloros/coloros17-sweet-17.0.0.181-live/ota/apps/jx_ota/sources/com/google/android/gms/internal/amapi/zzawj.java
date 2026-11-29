package com.google.android.gms.internal.amapi;

import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzawj {
    private final zzawi zza;
    private final zzbcf zzb;

    private zzawj(zzawi zzawiVar, zzbcf zzbcfVar) {
        y.l(zzawiVar, "state is null");
        this.zza = zzawiVar;
        y.l(zzbcfVar, "status is null");
        this.zzb = zzbcfVar;
    }

    public static zzawj zzb(zzawi zzawiVar) {
        y.f("state is TRANSIENT_ERROR. Use forError() instead", zzawiVar != zzawi.TRANSIENT_FAILURE);
        return new zzawj(zzawiVar, zzbcf.zza);
    }

    public static zzawj zzc(zzbcf zzbcfVar) {
        y.f("The error status must not be OK", !zzbcfVar.zzm());
        return new zzawj(zzawi.TRANSIENT_FAILURE, zzbcfVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzawj)) {
            return false;
        }
        zzawj zzawjVar = (zzawj) obj;
        return this.zza.equals(zzawjVar.zza) && this.zzb.equals(zzawjVar.zzb);
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ this.zzb.hashCode();
    }

    public final String toString() {
        zzbcf zzbcfVar = this.zzb;
        if (zzbcfVar.zzm()) {
            return this.zza.toString();
        }
        return String.valueOf(this.zza) + "(" + String.valueOf(zzbcfVar) + ")";
    }

    public final zzawi zza() {
        return this.zza;
    }

    public final zzbcf zzd() {
        return this.zzb;
    }
}
