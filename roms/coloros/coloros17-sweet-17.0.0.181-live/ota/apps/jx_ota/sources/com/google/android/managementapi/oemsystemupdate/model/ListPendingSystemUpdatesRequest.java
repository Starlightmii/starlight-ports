package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListPendingSystemUpdatesRequest {

    public static abstract class Builder {
        public abstract ListPendingSystemUpdatesRequest build();
    }

    public static Builder builder() {
        return new zzs();
    }

    public static ListPendingSystemUpdatesRequest getDefaultInstance() {
        return new zzu(null);
    }

    public abstract Builder toBuilder();
}
