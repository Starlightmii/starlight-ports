package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzaw extends ReportSystemUpdateAppliedWithOverrideRequest.Builder {
    private String zza;
    private SystemUpdate.SystemUpdateState.OverrideReason zzb;

    public zzaw() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest.Builder
    public final ReportSystemUpdateAppliedWithOverrideRequest build() {
        String str = this.zza;
        if (str != null) {
            return new zzay(str, this.zzb, null);
        }
        throw new IllegalStateException("Missing required properties: name");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest.Builder
    public final ReportSystemUpdateAppliedWithOverrideRequest.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest.Builder
    public final ReportSystemUpdateAppliedWithOverrideRequest.Builder zza(SystemUpdate.SystemUpdateState.OverrideReason overrideReason) {
        this.zzb = overrideReason;
        return this;
    }

    public zzaw(ReportSystemUpdateAppliedWithOverrideRequest reportSystemUpdateAppliedWithOverrideRequest) {
        this.zza = reportSystemUpdateAppliedWithOverrideRequest.getName();
        this.zzb = reportSystemUpdateAppliedWithOverrideRequest.zza();
    }
}
