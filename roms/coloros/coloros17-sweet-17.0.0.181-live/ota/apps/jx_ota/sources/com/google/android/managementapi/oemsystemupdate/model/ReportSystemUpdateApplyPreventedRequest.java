package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateApplyPreventedRequest {

    public static abstract class Builder {
        public abstract ReportSystemUpdateApplyPreventedRequest build();

        public Builder clearReason() {
            zza(null);
            return this;
        }

        public abstract Builder setName(String str);

        public Builder setReason(SystemUpdate.SystemUpdateState.PreventionReason preventionReason) {
            zza(preventionReason);
            return this;
        }

        public abstract Builder zza(SystemUpdate.SystemUpdateState.PreventionReason preventionReason);
    }

    public static Builder builder() {
        zzbc zzbcVar = new zzbc();
        zzbcVar.setName("");
        return zzbcVar;
    }

    public static ReportSystemUpdateApplyPreventedRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract String getName();

    public SystemUpdate.SystemUpdateState.PreventionReason getReason() {
        SystemUpdate.SystemUpdateState.PreventionReason preventionReasonZza = zza();
        return preventionReasonZza == null ? SystemUpdate.SystemUpdateState.PreventionReason.getDefaultInstance() : preventionReasonZza;
    }

    public boolean hasReason() {
        return zza() != null;
    }

    public abstract Builder toBuilder();

    public abstract SystemUpdate.SystemUpdateState.PreventionReason zza();
}
