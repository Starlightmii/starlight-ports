package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class UpdateControlState {

    public static abstract class Builder {
        public abstract UpdateControlState build();

        public abstract Builder setControlState(ControlState controlState);
    }

    public enum ControlState {
        CONTROL_STATE_UNSPECIFIED,
        UNIFIED_UPDATE_CONTROL,
        OEM_CUSTOM_CONTROL,
        SYSTEM_UPDATE_POLICY_CONTROL
    }

    public static Builder builder() {
        zzdb zzdbVar = new zzdb();
        zzdbVar.setControlState(ControlState.CONTROL_STATE_UNSPECIFIED);
        return zzdbVar;
    }

    public static UpdateControlState getDefaultInstance() {
        return builder().build();
    }

    public abstract ControlState getControlState();

    public abstract Builder toBuilder();
}
