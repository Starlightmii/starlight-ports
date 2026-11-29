package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzbo extends ReportSystemUpdateDownloadedRequest.Builder {
    private String zza;

    public zzbo() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest.Builder
    public final ReportSystemUpdateDownloadedRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzbq(str, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest.Builder
    public final ReportSystemUpdateDownloadedRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    public zzbo(ReportSystemUpdateDownloadedRequest reportSystemUpdateDownloadedRequest) {
        this.zza = reportSystemUpdateDownloadedRequest.getName();
    }
}
