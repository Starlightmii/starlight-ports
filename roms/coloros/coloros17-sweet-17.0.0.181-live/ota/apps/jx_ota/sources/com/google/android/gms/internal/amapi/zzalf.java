package com.google.android.gms.internal.amapi;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
final class zzalf implements zzakn {
    private final zzakn zza;
    private final Object zzb;

    private zzalf(zzakn zzaknVar, Object obj) {
        zzaog.zza(zzaknVar, "log site key");
        this.zza = zzaknVar;
        zzaog.zza(obj, "log site qualifier");
        this.zzb = obj;
    }

    public static zzakn zza(zzakn zzaknVar, Object obj) {
        return new zzalf(zzaknVar, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzalf)) {
            return false;
        }
        zzalf zzalfVar = (zzalf) obj;
        return this.zza.equals(zzalfVar.zza) && this.zzb.equals(zzalfVar.zzb);
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ this.zzb.hashCode();
    }

    public final String toString() {
        return e.m("SpecializedLogSiteKey{ delegate='", this.zza.toString(), "', qualifier='", this.zzb.toString(), "' }");
    }
}
