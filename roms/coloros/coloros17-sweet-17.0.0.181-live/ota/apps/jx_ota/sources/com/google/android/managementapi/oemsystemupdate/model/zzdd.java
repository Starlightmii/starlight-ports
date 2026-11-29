package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzdd extends UpdateControlState {
    private final UpdateControlState.ControlState zza;

    public /* synthetic */ zzdd(UpdateControlState.ControlState controlState, zzdc zzdcVar) {
        this.zza = controlState;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof UpdateControlState) {
            return this.zza.equals(((UpdateControlState) obj).getControlState());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.UpdateControlState
    public UpdateControlState.ControlState getControlState() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.UpdateControlState
    public final UpdateControlState.Builder toBuilder() {
        return new zzdb(this);
    }

    public final String toString() {
        return a.u("UpdateControlState{controlState=", this.zza.toString(), "}");
    }
}
