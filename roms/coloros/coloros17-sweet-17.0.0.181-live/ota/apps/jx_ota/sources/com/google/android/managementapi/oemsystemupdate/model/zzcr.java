package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzcr extends SystemUpdate.SystemUpdateState {
    private final SystemUpdate.SystemUpdateState.ReasonCase zza;

    public /* synthetic */ zzcr(SystemUpdate.SystemUpdateState.ReasonCase reasonCase, zzcq zzcqVar) {
        this.zza = reasonCase;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SystemUpdate.SystemUpdateState) {
            return this.zza.equals(((SystemUpdate.SystemUpdateState) obj).getReason());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState
    public SystemUpdate.SystemUpdateState.ReasonCase getReason() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState
    public final SystemUpdate.SystemUpdateState.Builder toBuilder() {
        return new zzcp(this);
    }

    public final String toString() {
        return a.u("SystemUpdateState{reason=", this.zza.toString(), "}");
    }
}
