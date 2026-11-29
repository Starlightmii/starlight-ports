package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzc extends zze {
    private final SystemUpdate.SystemUpdateState.OverrideReason zza;

    public zzc(SystemUpdate.SystemUpdateState.OverrideReason overrideReason) {
        super(null);
        this.zza = overrideReason;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SystemUpdate.SystemUpdateState.ReasonCase) {
            SystemUpdate.SystemUpdateState.ReasonCase reasonCase = (SystemUpdate.SystemUpdateState.ReasonCase) obj;
            if (SystemUpdate.SystemUpdateState.ReasonCase.Kind.OVERRIDE_REASON == reasonCase.getKind() && this.zza.equals(reasonCase.overrideReason())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public final SystemUpdate.SystemUpdateState.ReasonCase.Kind getKind() {
        return SystemUpdate.SystemUpdateState.ReasonCase.Kind.OVERRIDE_REASON;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.zze, com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public final SystemUpdate.SystemUpdateState.OverrideReason overrideReason() {
        return this.zza;
    }

    public final String toString() {
        return a.u("ReasonCase{overrideReason=", String.valueOf(this.zza), "}");
    }
}
