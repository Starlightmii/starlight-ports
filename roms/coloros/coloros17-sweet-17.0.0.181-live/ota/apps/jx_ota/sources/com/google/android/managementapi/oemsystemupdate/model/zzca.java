package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzca extends ReportSystemUpdateDownloadingRequest.Builder {
    private String zza;

    public zzca() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingRequest.Builder
    public final ReportSystemUpdateDownloadingRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzcc(str, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingRequest.Builder
    public final ReportSystemUpdateDownloadingRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    public zzca(ReportSystemUpdateDownloadingRequest reportSystemUpdateDownloadingRequest) {
        this.zza = reportSystemUpdateDownloadingRequest.getName();
    }
}
