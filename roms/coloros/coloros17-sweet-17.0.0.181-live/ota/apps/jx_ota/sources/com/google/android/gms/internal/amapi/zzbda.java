package com.google.android.gms.internal.amapi;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzbda {
    public static final zzbda zza;
    private final int zzb;

    static {
        zzbcy zzbcyVar = new zzbcy(0, null);
        zzbcyVar.zza(true);
        zza = zzbcyVar.zzb();
    }

    public /* synthetic */ zzbda(int i9, zzbcz zzbczVar) {
        this.zzb = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && zzbda.class == obj.getClass() && this.zzb == ((zzbda) obj).zzb;
    }

    public final int hashCode() {
        return this.zzb;
    }

    public final String toString() {
        return a.u("BindServiceFlags{", Integer.toHexString(this.zzb), "}");
    }

    public final int zza() {
        return this.zzb;
    }
}
