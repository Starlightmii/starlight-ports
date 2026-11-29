package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzde extends UpdateUpdateControlStateRequest.Builder {
    private UpdateControlState zza;

    public zzde() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.UpdateUpdateControlStateRequest.Builder
    public final UpdateUpdateControlStateRequest build() {
        return new zzdg(this.zza, null);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.UpdateUpdateControlStateRequest.Builder
    public final UpdateUpdateControlStateRequest.Builder zza(UpdateControlState updateControlState) {
        this.zza = updateControlState;
        return this;
    }

    public zzde(UpdateUpdateControlStateRequest updateUpdateControlStateRequest) {
        this.zza = updateUpdateControlStateRequest.zza();
    }
}
