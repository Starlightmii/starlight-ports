package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateAppliedResponse {

    public static abstract class Builder {
        public abstract ReportSystemUpdateAppliedResponse build();
    }

    public static Builder builder() {
        return new zzat();
    }

    public static ReportSystemUpdateAppliedResponse getDefaultInstance() {
        return new zzav(null);
    }

    public abstract Builder toBuilder();
}
