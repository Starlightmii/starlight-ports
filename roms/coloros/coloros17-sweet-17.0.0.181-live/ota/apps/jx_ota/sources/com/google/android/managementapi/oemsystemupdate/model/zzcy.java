package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzcy extends SystemUpdate.SystemUpdateState.PreventionReason.Builder {
    private SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType zza;
    private Integer zzb;
    private String zzc;

    public zzcy() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.PreventionReason.Builder
    public final SystemUpdate.SystemUpdateState.PreventionReason build() {
        Integer num;
        String str;
        SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType = this.zza;
        if (preventionReasonType != null && (num = this.zzb) != null && (str = this.zzc) != null) {
            return new zzda(preventionReasonType, num, str, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" preventionReasonType");
        }
        if (this.zzb == null) {
            sb2.append(" oemReasonCode");
        }
        if (this.zzc == null) {
            sb2.append(" oemReasonDescription");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.PreventionReason.Builder
    public final SystemUpdate.SystemUpdateState.PreventionReason.Builder setOemReasonCode(Integer num) {
        if (num == null) {
            throw new NullPointerException("Null oemReasonCode");
        }
        this.zzb = num;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.PreventionReason.Builder
    public final SystemUpdate.SystemUpdateState.PreventionReason.Builder setOemReasonDescription(String str) {
        if (str == null) {
            throw new NullPointerException("Null oemReasonDescription");
        }
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.PreventionReason.Builder
    public final SystemUpdate.SystemUpdateState.PreventionReason.Builder setPreventionReasonType(SystemUpdate.SystemUpdateState.PreventionReason.PreventionReasonType preventionReasonType) {
        if (preventionReasonType == null) {
            throw new NullPointerException("Null preventionReasonType");
        }
        this.zza = preventionReasonType;
        return this;
    }

    public zzcy(SystemUpdate.SystemUpdateState.PreventionReason preventionReason) {
        this.zza = preventionReason.getPreventionReasonType();
        this.zzb = preventionReason.getOemReasonCode();
        this.zzc = preventionReason.getOemReasonDescription();
    }
}
