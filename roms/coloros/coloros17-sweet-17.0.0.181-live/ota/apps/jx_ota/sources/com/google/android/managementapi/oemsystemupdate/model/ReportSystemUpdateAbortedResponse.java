package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateAbortedResponse {

    public static abstract class Builder {
        public abstract ReportSystemUpdateAbortedResponse build();
    }

    public static Builder builder() {
        return new zzan();
    }

    public static ReportSystemUpdateAbortedResponse getDefaultInstance() {
        return new zzap(null);
    }

    public abstract Builder toBuilder();
}
