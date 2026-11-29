package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzams {
    private final zzaoc zza;
    private final String zzb;

    public zzams(zzaoc zzaocVar, String str) {
        zzaog.zza(zzaocVar, "parser");
        this.zza = zzaocVar;
        this.zzb = "Unable to start server %s";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzams) {
            zzams zzamsVar = (zzams) obj;
            if (this.zza.equals(zzamsVar.zza) && this.zzb.equals(zzamsVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ this.zzb.hashCode();
    }

    public final zzaoc zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
