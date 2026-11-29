package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class NotifySystemUpdatesChangedResponse {

    public static abstract class Builder {
        public abstract NotifySystemUpdatesChangedResponse build();
    }

    public static Builder builder() {
        return new zzah();
    }

    public static NotifySystemUpdatesChangedResponse getDefaultInstance() {
        return new zzaj(null);
    }

    public abstract Builder toBuilder();
}
