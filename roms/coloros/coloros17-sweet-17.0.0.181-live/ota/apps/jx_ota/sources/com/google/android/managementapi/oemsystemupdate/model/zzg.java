package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzg extends CreateSystemUpdateRequest.Builder {
    private SystemUpdate zza;

    public zzg() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.CreateSystemUpdateRequest.Builder
    public final CreateSystemUpdateRequest build() {
        return new zzi(this.zza, null);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.CreateSystemUpdateRequest.Builder
    public final CreateSystemUpdateRequest.Builder zza(SystemUpdate systemUpdate) {
        this.zza = systemUpdate;
        return this;
    }

    public zzg(CreateSystemUpdateRequest createSystemUpdateRequest) {
        this.zza = createSystemUpdateRequest.zza();
    }
}
