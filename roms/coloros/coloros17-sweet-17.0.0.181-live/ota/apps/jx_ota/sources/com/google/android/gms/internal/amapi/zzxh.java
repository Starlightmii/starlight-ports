package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzxh extends zzxk {
    private final zzy zza;
    private final Throwable zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzxh(zzy error, Throwable th) {
        super(null);
        j.g(error, "error");
        this.zza = error;
        this.zzb = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzxh)) {
            return false;
        }
        zzxh zzxhVar = (zzxh) obj;
        return this.zza == zzxhVar.zza && j.b(this.zzb, zzxhVar.zzb);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        Throwable th = this.zzb;
        return iHashCode + (th == null ? 0 : th.hashCode());
    }

    public final String toString() {
        return "Failure(error=" + this.zza + ", throwable=" + this.zzb + ")";
    }

    public final zzy zza() {
        return this.zza;
    }
}
