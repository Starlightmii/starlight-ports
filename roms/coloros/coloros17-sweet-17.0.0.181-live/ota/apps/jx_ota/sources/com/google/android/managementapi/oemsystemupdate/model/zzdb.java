package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzdb extends UpdateControlState.Builder {
    private UpdateControlState.ControlState zza;

    public zzdb() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.UpdateControlState.Builder
    public final UpdateControlState build() {
        UpdateControlState.ControlState controlState = this.zza;
        if (controlState != null) {
            return new zzdd(controlState, null);
        }
        throw new IllegalStateException("Missing required properties: controlState");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.UpdateControlState.Builder
    public final UpdateControlState.Builder setControlState(UpdateControlState.ControlState controlState) {
        if (controlState == null) {
            throw new NullPointerException("Null controlState");
        }
        this.zza = controlState;
        return this;
    }

    public zzdb(UpdateControlState updateControlState) {
        this.zza = updateControlState.getControlState();
    }
}
