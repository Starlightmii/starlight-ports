package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzay extends ReportSystemUpdateAppliedWithOverrideRequest {
    private final String zza;
    private final SystemUpdate.SystemUpdateState.OverrideReason zzb;

    public /* synthetic */ zzay(String str, SystemUpdate.SystemUpdateState.OverrideReason overrideReason, zzax zzaxVar) {
        this.zza = str;
        this.zzb = overrideReason;
    }

    public final boolean equals(Object obj) {
        SystemUpdate.SystemUpdateState.OverrideReason overrideReason;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateAppliedWithOverrideRequest) {
            ReportSystemUpdateAppliedWithOverrideRequest reportSystemUpdateAppliedWithOverrideRequest = (ReportSystemUpdateAppliedWithOverrideRequest) obj;
            if (this.zza.equals(reportSystemUpdateAppliedWithOverrideRequest.getName()) && ((overrideReason = this.zzb) != null ? overrideReason.equals(reportSystemUpdateAppliedWithOverrideRequest.zza()) : reportSystemUpdateAppliedWithOverrideRequest.zza() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        SystemUpdate.SystemUpdateState.OverrideReason overrideReason = this.zzb;
        return (overrideReason == null ? 0 : overrideReason.hashCode()) ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest
    public final ReportSystemUpdateAppliedWithOverrideRequest.Builder toBuilder() {
        return new zzaw(this);
    }

    public final String toString() {
        return a.i(new StringBuilder("ReportSystemUpdateAppliedWithOverrideRequest{name="), this.zza, ", internalReason=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest
    public final SystemUpdate.SystemUpdateState.OverrideReason zza() {
        return this.zzb;
    }
}
