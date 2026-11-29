package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzl extends GetSystemUpdateRequest {
    private final String zza;
    private final SystemUpdateView zzb;

    public /* synthetic */ zzl(String str, SystemUpdateView systemUpdateView, zzk zzkVar) {
        this.zza = str;
        this.zzb = systemUpdateView;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GetSystemUpdateRequest) {
            GetSystemUpdateRequest getSystemUpdateRequest = (GetSystemUpdateRequest) obj;
            if (this.zza.equals(getSystemUpdateRequest.getName()) && this.zzb.equals(getSystemUpdateRequest.getView())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest
    public String getName() {
        return this.zza;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest
    public SystemUpdateView getView() {
        return this.zzb;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzb.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest
    public final GetSystemUpdateRequest.Builder toBuilder() {
        return new zzj(this);
    }

    public final String toString() {
        return a.i(new StringBuilder("GetSystemUpdateRequest{name="), this.zza, ", view=", this.zzb.toString(), "}");
    }
}
