package com.google.android.gms.internal.amapi;

import java.net.URI;

/* JADX INFO: loaded from: classes.dex */
public final class zzbtj implements zzbtl {
    private final URI zza;

    public zzbtj(URI uri, zzbtk zzbtkVar) {
        uri.getClass();
        this.zza = uri;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbtj) {
            return this.zza.equals(((zzbtj) obj).zza);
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
        return zzbakVar.zzb(this.zza, zzbaiVar);
    }
}
