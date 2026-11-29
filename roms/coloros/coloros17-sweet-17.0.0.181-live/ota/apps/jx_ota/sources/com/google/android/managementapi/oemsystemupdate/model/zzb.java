package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzb extends zze {
    static final zzb zza = new zzb();

    private zzb() {
        super(null);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public final SystemUpdate.SystemUpdateState.ReasonCase.Kind getKind() {
        return SystemUpdate.SystemUpdateState.ReasonCase.Kind.NONE;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "ReasonCase{none}";
    }
}
