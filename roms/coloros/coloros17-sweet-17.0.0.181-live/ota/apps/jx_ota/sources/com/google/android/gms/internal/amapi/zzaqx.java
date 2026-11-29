package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
final class zzaqx {
    private final Object zza;
    private final int zzb;

    public zzaqx(Object obj, int i9) {
        this.zza = obj;
        this.zzb = i9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaqx)) {
            return false;
        }
        zzaqx zzaqxVar = (zzaqx) obj;
        return this.zza == zzaqxVar.zza && this.zzb == zzaqxVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
