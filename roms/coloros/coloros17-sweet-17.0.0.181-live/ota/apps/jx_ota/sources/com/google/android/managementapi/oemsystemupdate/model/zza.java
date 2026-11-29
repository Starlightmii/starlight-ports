package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zza extends zze {
    private final SystemUpdate.SystemUpdateState.AbortReason zza;

    public zza(SystemUpdate.SystemUpdateState.AbortReason abortReason) {
        super(null);
        this.zza = abortReason;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.zze, com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public final SystemUpdate.SystemUpdateState.AbortReason abortReason() {
        return this.zza;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SystemUpdate.SystemUpdateState.ReasonCase) {
            SystemUpdate.SystemUpdateState.ReasonCase reasonCase = (SystemUpdate.SystemUpdateState.ReasonCase) obj;
            if (SystemUpdate.SystemUpdateState.ReasonCase.Kind.ABORT_REASON == reasonCase.getKind() && this.zza.equals(reasonCase.abortReason())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public final SystemUpdate.SystemUpdateState.ReasonCase.Kind getKind() {
        return SystemUpdate.SystemUpdateState.ReasonCase.Kind.ABORT_REASON;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return a.u("ReasonCase{abortReason=", String.valueOf(this.zza), "}");
    }
}
