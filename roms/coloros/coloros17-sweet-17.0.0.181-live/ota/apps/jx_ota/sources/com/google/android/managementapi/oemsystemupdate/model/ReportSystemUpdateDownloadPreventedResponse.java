package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateDownloadPreventedResponse {

    public static abstract class Builder {
        public abstract ReportSystemUpdateDownloadPreventedResponse build();
    }

    public static Builder builder() {
        return new zzbl();
    }

    public static ReportSystemUpdateDownloadPreventedResponse getDefaultInstance() {
        return new zzbn(null);
    }

    public abstract Builder toBuilder();
}
