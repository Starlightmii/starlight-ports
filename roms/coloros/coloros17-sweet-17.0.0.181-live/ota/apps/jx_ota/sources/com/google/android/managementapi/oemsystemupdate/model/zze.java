package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
abstract class zze extends SystemUpdate.SystemUpdateState.ReasonCase {
    public /* synthetic */ zze(zzf zzfVar) {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public SystemUpdate.SystemUpdateState.AbortReason abortReason() {
        throw new UnsupportedOperationException(getKind().toString());
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public SystemUpdate.SystemUpdateState.OverrideReason overrideReason() {
        throw new UnsupportedOperationException(getKind().toString());
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.ReasonCase
    public SystemUpdate.SystemUpdateState.PreventionReason preventionReason() {
        throw new UnsupportedOperationException(getKind().toString());
    }
}
