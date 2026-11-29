package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzbe extends ReportSystemUpdateApplyPreventedRequest {
    private final String zza;
    private final SystemUpdate.SystemUpdateState.PreventionReason zzb;

    public /* synthetic */ zzbe(String str, SystemUpdate.SystemUpdateState.PreventionReason preventionReason, zzbd zzbdVar) {
        this.zza = str;
        this.zzb = preventionReason;
    }

    public final boolean equals(Object obj) {
        SystemUpdate.SystemUpdateState.PreventionReason preventionReason;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateApplyPreventedRequest) {
            ReportSystemUpdateApplyPreventedRequest reportSystemUpdateApplyPreventedRequest = (ReportSystemUpdateApplyPreventedRequest) obj;
            if (this.zza.equals(reportSystemUpdateApplyPreventedRequest.getName()) && ((preventionReason = this.zzb) != null ? preventionReason.equals(reportSystemUpdateApplyPreventedRequest.zza()) : reportSystemUpdateApplyPreventedRequest.zza() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        SystemUpdate.SystemUpdateState.PreventionReason preventionReason = this.zzb;
        return (preventionReason == null ? 0 : preventionReason.hashCode()) ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest
    public final ReportSystemUpdateApplyPreventedRequest.Builder toBuilder() {
        return new zzbc(this);
    }

    public final String toString() {
        return a.i(new StringBuilder("ReportSystemUpdateApplyPreventedRequest{name="), this.zza, ", internalReason=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest
    public final SystemUpdate.SystemUpdateState.PreventionReason zza() {
        return this.zzb;
    }
}
