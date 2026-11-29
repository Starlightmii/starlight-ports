package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzdg extends UpdateUpdateControlStateRequest {
    private final UpdateControlState zza;

    public /* synthetic */ zzdg(UpdateControlState updateControlState, zzdf zzdfVar) {
        this.zza = updateControlState;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateUpdateControlStateRequest)) {
            return false;
        }
        UpdateUpdateControlStateRequest updateUpdateControlStateRequest = (UpdateUpdateControlStateRequest) obj;
        UpdateControlState updateControlState = this.zza;
        if (updateControlState == null) {
            return updateUpdateControlStateRequest.zza() == null;
        }
        return updateControlState.equals(updateUpdateControlStateRequest.zza());
    }

    public final int hashCode() {
        UpdateControlState updateControlState = this.zza;
        return (updateControlState == null ? 0 : updateControlState.hashCode()) ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.UpdateUpdateControlStateRequest
    public final UpdateUpdateControlStateRequest.Builder toBuilder() {
        return new zzde(this);
    }

    public final String toString() {
        return a.u("UpdateUpdateControlStateRequest{internalUpdateControlState=", String.valueOf(this.zza), "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.UpdateUpdateControlStateRequest
    public final UpdateControlState zza() {
        return this.zza;
    }
}
