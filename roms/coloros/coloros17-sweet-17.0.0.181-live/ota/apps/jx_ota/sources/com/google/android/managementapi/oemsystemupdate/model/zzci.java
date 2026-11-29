package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzci extends ReportSystemUpdateDownloadingWithOverrideRequest {
    private final String zza;
    private final SystemUpdate.SystemUpdateState.OverrideReason zzb;

    public /* synthetic */ zzci(String str, SystemUpdate.SystemUpdateState.OverrideReason overrideReason, zzch zzchVar) {
        this.zza = str;
        this.zzb = overrideReason;
    }

    public final boolean equals(Object obj) {
        SystemUpdate.SystemUpdateState.OverrideReason overrideReason;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateDownloadingWithOverrideRequest) {
            ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest = (ReportSystemUpdateDownloadingWithOverrideRequest) obj;
            if (this.zza.equals(reportSystemUpdateDownloadingWithOverrideRequest.getName()) && ((overrideReason = this.zzb) != null ? overrideReason.equals(reportSystemUpdateDownloadingWithOverrideRequest.zza()) : reportSystemUpdateDownloadingWithOverrideRequest.zza() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        SystemUpdate.SystemUpdateState.OverrideReason overrideReason = this.zzb;
        return (overrideReason == null ? 0 : overrideReason.hashCode()) ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest
    public final ReportSystemUpdateDownloadingWithOverrideRequest.Builder toBuilder() {
        return new zzcg(this);
    }

    public final String toString() {
        return a.i(new StringBuilder("ReportSystemUpdateDownloadingWithOverrideRequest{name="), this.zza, ", internalReason=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest
    public final SystemUpdate.SystemUpdateState.OverrideReason zza() {
        return this.zzb;
    }
}
