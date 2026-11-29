package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import dc.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzayq extends zzayy {
    private final zzayt zza;

    public zzayq(zzayt zzaytVar) {
        y.l(zzaytVar, "result");
        this.zza = zzaytVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzayq) {
            return this.zza.equals(((zzayq) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return a.u("FixedResultPicker(", String.valueOf(this.zza), ")");
    }

    @Override // com.google.android.gms.internal.amapi.zzayy
    public final zzayt zza(zzayu zzayuVar) {
        return this.zza;
    }
}
