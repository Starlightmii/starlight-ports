package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzbw extends ReportSystemUpdateDownloadedWithOverrideRequest {
    private final String zza;
    private final SystemUpdate.SystemUpdateState.OverrideReason zzb;

    public /* synthetic */ zzbw(String str, SystemUpdate.SystemUpdateState.OverrideReason overrideReason, zzbv zzbvVar) {
        this.zza = str;
        this.zzb = overrideReason;
    }

    public final boolean equals(Object obj) {
        SystemUpdate.SystemUpdateState.OverrideReason overrideReason;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateDownloadedWithOverrideRequest) {
            ReportSystemUpdateDownloadedWithOverrideRequest reportSystemUpdateDownloadedWithOverrideRequest = (ReportSystemUpdateDownloadedWithOverrideRequest) obj;
            if (this.zza.equals(reportSystemUpdateDownloadedWithOverrideRequest.getName()) && ((overrideReason = this.zzb) != null ? overrideReason.equals(reportSystemUpdateDownloadedWithOverrideRequest.zza()) : reportSystemUpdateDownloadedWithOverrideRequest.zza() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        SystemUpdate.SystemUpdateState.OverrideReason overrideReason = this.zzb;
        return (overrideReason == null ? 0 : overrideReason.hashCode()) ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest
    public final ReportSystemUpdateDownloadedWithOverrideRequest.Builder toBuilder() {
        return new zzbu(this);
    }

    public final String toString() {
        return a.i(new StringBuilder("ReportSystemUpdateDownloadedWithOverrideRequest{name="), this.zza, ", internalReason=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest
    public final SystemUpdate.SystemUpdateState.OverrideReason zza() {
        return this.zzb;
    }
}
