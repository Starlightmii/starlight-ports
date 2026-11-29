package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzbti implements zzbtl {
    private final zzbcs zza;

    public zzbti(zzbcs zzbcsVar, zzbtk zzbtkVar) {
        zzbcsVar.getClass();
        this.zza = zzbcsVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbti) {
            return this.zza.equals(((zzbti) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString();
    }

    @Override // com.google.android.gms.internal.amapi.zzbtl
    public final zzbaq zza(zzbak zzbakVar, zzbai zzbaiVar) {
        return zzbakVar.zza(this.zza, zzbaiVar);
    }
}
