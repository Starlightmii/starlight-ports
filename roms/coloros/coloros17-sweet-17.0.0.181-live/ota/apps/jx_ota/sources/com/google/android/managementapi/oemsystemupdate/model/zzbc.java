package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzbc extends ReportSystemUpdateApplyPreventedRequest.Builder {
    private String zza;
    private SystemUpdate.SystemUpdateState.PreventionReason zzb;

    public zzbc() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest.Builder
    public final ReportSystemUpdateApplyPreventedRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzbe(str, this.zzb, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest.Builder
    public final ReportSystemUpdateApplyPreventedRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest.Builder
    public final ReportSystemUpdateApplyPreventedRequest.Builder zza(SystemUpdate.SystemUpdateState.PreventionReason preventionReason) {
        this.zzb = preventionReason;
        return this;
    }

    public zzbc(ReportSystemUpdateApplyPreventedRequest reportSystemUpdateApplyPreventedRequest) {
        this.zza = reportSystemUpdateApplyPreventedRequest.getName();
        this.zzb = reportSystemUpdateApplyPreventedRequest.zza();
    }
}
