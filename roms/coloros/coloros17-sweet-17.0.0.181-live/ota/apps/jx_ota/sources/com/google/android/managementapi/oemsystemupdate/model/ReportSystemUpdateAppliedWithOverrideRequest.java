package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateAppliedWithOverrideRequest {

    public static abstract class Builder {
        public abstract ReportSystemUpdateAppliedWithOverrideRequest build();

        public Builder clearReason() {
            zza(null);
            return this;
        }

        public abstract Builder setName(String str);

        public Builder setReason(SystemUpdate.SystemUpdateState.OverrideReason overrideReason) {
            zza(overrideReason);
            return this;
        }

        public abstract Builder zza(SystemUpdate.SystemUpdateState.OverrideReason overrideReason);
    }

    public static Builder builder() {
        zzaw zzawVar = new zzaw();
        zzawVar.setName("");
        return zzawVar;
    }

    public static ReportSystemUpdateAppliedWithOverrideRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract String getName();

    public SystemUpdate.SystemUpdateState.OverrideReason getReason() {
        SystemUpdate.SystemUpdateState.OverrideReason overrideReasonZza = zza();
        return overrideReasonZza == null ? SystemUpdate.SystemUpdateState.OverrideReason.getDefaultInstance() : overrideReasonZza;
    }

    public boolean hasReason() {
        return zza() != null;
    }

    public abstract Builder toBuilder();

    public abstract SystemUpdate.SystemUpdateState.OverrideReason zza();
}
