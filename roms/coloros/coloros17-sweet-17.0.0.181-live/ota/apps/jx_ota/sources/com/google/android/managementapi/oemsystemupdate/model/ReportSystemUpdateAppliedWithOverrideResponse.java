package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateAppliedWithOverrideResponse {

    public static abstract class Builder {
        public abstract ReportSystemUpdateAppliedWithOverrideResponse build();
    }

    public static Builder builder() {
        return new zzaz();
    }

    public static ReportSystemUpdateAppliedWithOverrideResponse getDefaultInstance() {
        return new zzbb(null);
    }

    public abstract Builder toBuilder();
}
