package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzcg extends ReportSystemUpdateDownloadingWithOverrideRequest.Builder {
    private String zza;
    private SystemUpdate.SystemUpdateState.OverrideReason zzb;

    public zzcg() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest.Builder
    public final ReportSystemUpdateDownloadingWithOverrideRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzci(str, this.zzb, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest.Builder
    public final ReportSystemUpdateDownloadingWithOverrideRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest.Builder
    public final ReportSystemUpdateDownloadingWithOverrideRequest.Builder zza(SystemUpdate.SystemUpdateState.OverrideReason overrideReason) {
        this.zzb = overrideReason;
        return this;
    }

    public zzcg(ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest) {
        this.zza = reportSystemUpdateDownloadingWithOverrideRequest.getName();
        this.zzb = reportSystemUpdateDownloadingWithOverrideRequest.zza();
    }
}
