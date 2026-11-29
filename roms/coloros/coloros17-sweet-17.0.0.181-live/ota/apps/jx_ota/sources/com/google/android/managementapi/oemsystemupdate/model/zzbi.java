package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzbi extends ReportSystemUpdateDownloadPreventedRequest.Builder {
    private String zza;
    private SystemUpdate.SystemUpdateState.PreventionReason zzb;

    public zzbi() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest.Builder
    public final ReportSystemUpdateDownloadPreventedRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzbk(str, this.zzb, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest.Builder
    public final ReportSystemUpdateDownloadPreventedRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest.Builder
    public final ReportSystemUpdateDownloadPreventedRequest.Builder zza(SystemUpdate.SystemUpdateState.PreventionReason preventionReason) {
        this.zzb = preventionReason;
        return this;
    }

    public zzbi(ReportSystemUpdateDownloadPreventedRequest reportSystemUpdateDownloadPreventedRequest) {
        this.zza = reportSystemUpdateDownloadPreventedRequest.getName();
        this.zzb = reportSystemUpdateDownloadPreventedRequest.zza();
    }
}
