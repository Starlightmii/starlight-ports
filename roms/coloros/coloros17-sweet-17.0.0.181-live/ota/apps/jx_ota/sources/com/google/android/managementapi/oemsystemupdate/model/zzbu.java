package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzbu extends ReportSystemUpdateDownloadedWithOverrideRequest.Builder {
    private String zza;
    private SystemUpdate.SystemUpdateState.OverrideReason zzb;

    public zzbu() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest.Builder
    public final ReportSystemUpdateDownloadedWithOverrideRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzbw(str, this.zzb, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest.Builder
    public final ReportSystemUpdateDownloadedWithOverrideRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest.Builder
    public final ReportSystemUpdateDownloadedWithOverrideRequest.Builder zza(SystemUpdate.SystemUpdateState.OverrideReason overrideReason) {
        this.zzb = overrideReason;
        return this;
    }

    public zzbu(ReportSystemUpdateDownloadedWithOverrideRequest reportSystemUpdateDownloadedWithOverrideRequest) {
        this.zza = reportSystemUpdateDownloadedWithOverrideRequest.getName();
        this.zzb = reportSystemUpdateDownloadedWithOverrideRequest.zza();
    }
}
