package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzcv extends SystemUpdate.SystemUpdateState.OverrideReason.Builder {
    private SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType zza;
    private Integer zzb;
    private String zzc;

    public zzcv() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.OverrideReason.Builder
    public final SystemUpdate.SystemUpdateState.OverrideReason build() {
        Integer num;
        String str;
        SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType = this.zza;
        if (overrideReasonType != null && (num = this.zzb) != null && (str = this.zzc) != null) {
            return new zzcx(overrideReasonType, num, str, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" reasonType");
        }
        if (this.zzb == null) {
            sb2.append(" oemReasonCode");
        }
        if (this.zzc == null) {
            sb2.append(" oemReasonDescription");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.OverrideReason.Builder
    public final SystemUpdate.SystemUpdateState.OverrideReason.Builder setOemReasonCode(Integer num) {
        if (num == null) {
            throw new NullPointerException("Null oemReasonCode");
        }
        this.zzb = num;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.OverrideReason.Builder
    public final SystemUpdate.SystemUpdateState.OverrideReason.Builder setOemReasonDescription(String str) {
        if (str == null) {
            throw new NullPointerException("Null oemReasonDescription");
        }
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.SystemUpdate.SystemUpdateState.OverrideReason.Builder
    public final SystemUpdate.SystemUpdateState.OverrideReason.Builder setReasonType(SystemUpdate.SystemUpdateState.OverrideReason.OverrideReasonType overrideReasonType) {
        if (overrideReasonType == null) {
            throw new NullPointerException("Null reasonType");
        }
        this.zza = overrideReasonType;
        return this;
    }

    public zzcv(SystemUpdate.SystemUpdateState.OverrideReason overrideReason) {
        this.zza = overrideReason.getReasonType();
        this.zzb = overrideReason.getOemReasonCode();
        this.zzc = overrideReason.getOemReasonDescription();
    }
}
