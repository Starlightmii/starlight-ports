package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class GetUpdateControlStateRequest {

    public static abstract class Builder {
        public abstract GetUpdateControlStateRequest build();
    }

    public static Builder builder() {
        return new zzm();
    }

    public static GetUpdateControlStateRequest getDefaultInstance() {
        return new zzo(null);
    }

    public abstract Builder toBuilder();
}
