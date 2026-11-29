package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class UpdateUpdateControlStateRequest {

    public static abstract class Builder {
        public abstract UpdateUpdateControlStateRequest build();

        public Builder clearUpdateControlState() {
            zza(null);
            return this;
        }

        public Builder setUpdateControlState(UpdateControlState updateControlState) {
            zza(updateControlState);
            return this;
        }

        public abstract Builder zza(UpdateControlState updateControlState);
    }

    public static Builder builder() {
        return new zzde();
    }

    public static UpdateUpdateControlStateRequest getDefaultInstance() {
        return builder().build();
    }

    public UpdateControlState getUpdateControlState() {
        UpdateControlState updateControlStateZza = zza();
        return updateControlStateZza == null ? UpdateControlState.getDefaultInstance() : updateControlStateZza;
    }

    public boolean hasUpdateControlState() {
        return zza() != null;
    }

    public abstract Builder toBuilder();

    public abstract UpdateControlState zza();
}
