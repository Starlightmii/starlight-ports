package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzcp extends SystemUpdate.SystemUpdateState.Builder {
    private SystemUpdate.SystemUpdateState.ReasonCase zza;

    public zzcp() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.Builder
    public final SystemUpdate.SystemUpdateState build() {
        SystemUpdate.SystemUpdateState.ReasonCase reasonCase = this.zza;
        if (reasonCase != null) {
            return new zzcr(reasonCase, null);
        }
        throw new IllegalStateException("Missing required properties: reason");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.Builder
    public final SystemUpdate.SystemUpdateState.Builder zza(SystemUpdate.SystemUpdateState.ReasonCase reasonCase) {
        this.zza = reasonCase;
        return this;
    }

    public zzcp(SystemUpdate.SystemUpdateState systemUpdateState) {
        this.zza = systemUpdateState.getReason();
    }
}
