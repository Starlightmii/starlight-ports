package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateAbortedRequest {

    public static abstract class Builder {
        public abstract ReportSystemUpdateAbortedRequest build();

        public Builder clearReason() {
            zza(null);
            return this;
        }

        public abstract Builder setName(String str);

        public Builder setReason(SystemUpdate.SystemUpdateState.AbortReason abortReason) {
            zza(abortReason);
            return this;
        }

        public abstract Builder zza(SystemUpdate.SystemUpdateState.AbortReason abortReason);
    }

    public static Builder builder() {
        zzak zzakVar = new zzak();
        zzakVar.setName("");
        return zzakVar;
    }

    public static ReportSystemUpdateAbortedRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract String getName();

    public SystemUpdate.SystemUpdateState.AbortReason getReason() {
        SystemUpdate.SystemUpdateState.AbortReason abortReasonZza = zza();
        return abortReasonZza == null ? SystemUpdate.SystemUpdateState.AbortReason.getDefaultInstance() : abortReasonZza;
    }

    public boolean hasReason() {
        return zza() != null;
    }

    public abstract Builder toBuilder();

    public abstract SystemUpdate.SystemUpdateState.AbortReason zza();
}
