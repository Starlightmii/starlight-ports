package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzaq extends ReportSystemUpdateAppliedRequest.Builder {
    private String zza;

    public zzaq() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedRequest.Builder
    public final ReportSystemUpdateAppliedRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzas(str, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedRequest.Builder
    public final ReportSystemUpdateAppliedRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    public zzaq(ReportSystemUpdateAppliedRequest reportSystemUpdateAppliedRequest) {
        this.zza = reportSystemUpdateAppliedRequest.getName();
    }
}
