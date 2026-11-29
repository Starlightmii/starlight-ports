package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzcs extends SystemUpdate.SystemUpdateState.AbortReason.Builder {
    private SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType zza;
    private Integer zzb;
    private String zzc;

    public zzcs() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.AbortReason.Builder
    public final SystemUpdate.SystemUpdateState.AbortReason build() {
        Integer num;
        String str;
        SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType = this.zza;
        if (abortReasonType != null && (num = this.zzb) != null && (str = this.zzc) != null) {
            return new zzcu(abortReasonType, num, str, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" abortReasonType");
        }
        if (this.zzb == null) {
            sb2.append(" oemReasonCode");
        }
        if (this.zzc == null) {
            sb2.append(" oemReasonDescription");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.AbortReason.Builder
    public final SystemUpdate.SystemUpdateState.AbortReason.Builder setAbortReasonType(SystemUpdate.SystemUpdateState.AbortReason.AbortReasonType abortReasonType) {
        if (abortReasonType == null) {
            throw new NullPointerException("Null abortReasonType");
        }
        this.zza = abortReasonType;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.AbortReason.Builder
    public final SystemUpdate.SystemUpdateState.AbortReason.Builder setOemReasonCode(Integer num) {
        if (num == null) {
            throw new NullPointerException("Null oemReasonCode");
        }
        this.zzb = num;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.AbortReason.Builder
    public final SystemUpdate.SystemUpdateState.AbortReason.Builder setOemReasonDescription(String str) {
        if (str == null) {
            throw new NullPointerException("Null oemReasonDescription");
        }
        this.zzc = str;
        return this;
    }

    public zzcs(SystemUpdate.SystemUpdateState.AbortReason abortReason) {
        this.zza = abortReason.getAbortReasonType();
        this.zzb = abortReason.getOemReasonCode();
        this.zzc = abortReason.getOemReasonDescription();
    }
}
