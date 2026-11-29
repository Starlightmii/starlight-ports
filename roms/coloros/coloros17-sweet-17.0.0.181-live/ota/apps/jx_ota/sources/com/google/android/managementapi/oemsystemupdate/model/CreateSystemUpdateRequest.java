package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class CreateSystemUpdateRequest {

    public static abstract class Builder {
        public abstract CreateSystemUpdateRequest build();

        public Builder clearSystemUpdate() {
            zza(null);
            return this;
        }

        public Builder setSystemUpdate(SystemUpdate systemUpdate) {
            zza(systemUpdate);
            return this;
        }

        public abstract Builder zza(SystemUpdate systemUpdate);
    }

    public static Builder builder() {
        return new zzg();
    }

    public static CreateSystemUpdateRequest getDefaultInstance() {
        return builder().build();
    }

    public SystemUpdate getSystemUpdate() {
        SystemUpdate systemUpdateZza = zza();
        return systemUpdateZza == null ? SystemUpdate.getDefaultInstance() : systemUpdateZza;
    }

    public boolean hasSystemUpdate() {
        return zza() != null;
    }

    public abstract Builder toBuilder();

    public abstract SystemUpdate zza();
}
