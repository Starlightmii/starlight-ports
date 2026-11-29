package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzi extends CreateSystemUpdateRequest {
    private final SystemUpdate zza;

    public /* synthetic */ zzi(SystemUpdate systemUpdate, zzh zzhVar) {
        this.zza = systemUpdate;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreateSystemUpdateRequest)) {
            return false;
        }
        CreateSystemUpdateRequest createSystemUpdateRequest = (CreateSystemUpdateRequest) obj;
        SystemUpdate systemUpdate = this.zza;
        if (systemUpdate == null) {
            return createSystemUpdateRequest.zza() == null;
        }
        return systemUpdate.equals(createSystemUpdateRequest.zza());
    }

    public final int hashCode() {
        SystemUpdate systemUpdate = this.zza;
        return (systemUpdate == null ? 0 : systemUpdate.hashCode()) ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.CreateSystemUpdateRequest
    public final CreateSystemUpdateRequest.Builder toBuilder() {
        return new zzg(this);
    }

    public final String toString() {
        return a.u("CreateSystemUpdateRequest{internalSystemUpdate=", String.valueOf(this.zza), "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.CreateSystemUpdateRequest
    public final SystemUpdate zza() {
        return this.zza;
    }
}
