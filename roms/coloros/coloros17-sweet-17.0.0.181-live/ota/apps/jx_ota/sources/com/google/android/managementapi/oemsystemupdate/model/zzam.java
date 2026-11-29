package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzam extends ReportSystemUpdateAbortedRequest {
    private final String zza;
    private final SystemUpdate.SystemUpdateState.AbortReason zzb;

    public /* synthetic */ zzam(String str, SystemUpdate.SystemUpdateState.AbortReason abortReason, zzal zzalVar) {
        this.zza = str;
        this.zzb = abortReason;
    }

    public final boolean equals(Object obj) {
        SystemUpdate.SystemUpdateState.AbortReason abortReason;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReportSystemUpdateAbortedRequest) {
            ReportSystemUpdateAbortedRequest reportSystemUpdateAbortedRequest = (ReportSystemUpdateAbortedRequest) obj;
            if (this.zza.equals(reportSystemUpdateAbortedRequest.getName()) && ((abortReason = this.zzb) != null ? abortReason.equals(reportSystemUpdateAbortedRequest.zza()) : reportSystemUpdateAbortedRequest.zza() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest
    public String getName() {
        return this.zza;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        SystemUpdate.SystemUpdateState.AbortReason abortReason = this.zzb;
        return (abortReason == null ? 0 : abortReason.hashCode()) ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest
    public final ReportSystemUpdateAbortedRequest.Builder toBuilder() {
        return new zzak(this);
    }

    public final String toString() {
        return a.i(new StringBuilder("ReportSystemUpdateAbortedRequest{name="), this.zza, ", internalReason=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest
    public final SystemUpdate.SystemUpdateState.AbortReason zza() {
        return this.zzb;
    }
}
