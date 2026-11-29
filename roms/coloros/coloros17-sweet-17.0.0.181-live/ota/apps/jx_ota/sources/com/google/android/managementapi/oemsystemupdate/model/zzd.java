package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzd extends zze {
    private final SystemUpdate.SystemUpdateState.PreventionReason zza;

    public zzd(SystemUpdate.SystemUpdateState.PreventionReason preventionReason) {
        super(null);
        this.zza = preventionReason;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SystemUpdate.SystemUpdateState.ReasonCase) {
            SystemUpdate.SystemUpdateState.ReasonCase reasonCase = (SystemUpdate.SystemUpdateState.ReasonCase) obj;
            if (SystemUpdate.SystemUpdateState.ReasonCase.Kind.PREVENTION_REASON == reasonCase.getKind() && this.zza.equals(reasonCase.preventionReason())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public final SystemUpdate.SystemUpdateState.ReasonCase.Kind getKind() {
        return SystemUpdate.SystemUpdateState.ReasonCase.Kind.PREVENTION_REASON;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.zze, com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public final SystemUpdate.SystemUpdateState.PreventionReason preventionReason() {
        return this.zza;
    }

    public final String toString() {
        return a.u("ReasonCase{preventionReason=", String.valueOf(this.zza), "}");
    }
}
