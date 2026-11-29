package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzajc {
    private final String zza;
    private final zzavh zzb;

    public zzajc(String name, zzavh bindableService) {
        j.g(name, "name");
        j.g(bindableService, "bindableService");
        this.zza = name;
        this.zzb = bindableService;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzajc)) {
            return false;
        }
        zzajc zzajcVar = (zzajc) obj;
        return j.b(this.zza, zzajcVar.zza) && j.b(this.zzb, zzajcVar.zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode() + (this.zza.hashCode() * 31);
    }

    public final String toString() {
        return "NamedBindableService(name=" + this.zza + ", bindableService=" + this.zzb + ")";
    }

    public final zzavh zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zza;
    }
}
