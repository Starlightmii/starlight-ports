package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzak extends ReportSystemUpdateAbortedRequest.Builder {
    private String zza;
    private SystemUpdate.SystemUpdateState.AbortReason zzb;

    public zzak() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest.Builder
    public final ReportSystemUpdateAbortedRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzam(str, this.zzb, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest.Builder
    public final ReportSystemUpdateAbortedRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest.Builder
    public final ReportSystemUpdateAbortedRequest.Builder zza(SystemUpdate.SystemUpdateState.AbortReason abortReason) {
        this.zzb = abortReason;
        return this;
    }

    public zzak(ReportSystemUpdateAbortedRequest reportSystemUpdateAbortedRequest) {
        this.zza = reportSystemUpdateAbortedRequest.getName();
        this.zzb = reportSystemUpdateAbortedRequest.zza();
    }
}
