package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzbk extends ReportSystemUpdateDownloadPreventedRequest {
    private final String zza;
    private final SystemUpdate.SystemUpdateState.PreventionReason zzb;

    public /* synthetic */ zzbk(String str, SystemUpdate.SystemUpdateState.PreventionReason preventionReason, zzbj zzbjVar) {
        this.zza = str;
        this.zzb = preventionReason;
    }

    public final boolean equals(Object obj) {
        SystemUpdate.SystemUpdateState.PreventionReason preventionReason;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateDownloadPreventedRequest) {
            ReportSystemUpdateDownloadPreventedRequest reportSystemUpdateDownloadPreventedRequest = (ReportSystemUpdateDownloadPreventedRequest) obj;
            if (this.zza.equals(reportSystemUpdateDownloadPreventedRequest.getName()) && ((preventionReason = this.zzb) != null ? preventionReason.equals(reportSystemUpdateDownloadPreventedRequest.zza()) : reportSystemUpdateDownloadPreventedRequest.zza() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        SystemUpdate.SystemUpdateState.PreventionReason preventionReason = this.zzb;
        return (preventionReason == null ? 0 : preventionReason.hashCode()) ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest
    public final ReportSystemUpdateDownloadPreventedRequest.Builder toBuilder() {
        return new zzbi(this);
    }

    public final String toString() {
        return a.i(new StringBuilder("ReportSystemUpdateDownloadPreventedRequest{name="), this.zza, ", internalReason=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest
    public final SystemUpdate.SystemUpdateState.PreventionReason zza() {
        return this.zzb;
    }
}
