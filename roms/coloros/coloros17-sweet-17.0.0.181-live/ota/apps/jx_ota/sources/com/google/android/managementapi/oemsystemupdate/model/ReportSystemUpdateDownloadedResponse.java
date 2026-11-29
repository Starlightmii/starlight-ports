package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateDownloadedResponse {

    public static abstract class Builder {
        public abstract ReportSystemUpdateDownloadedResponse build();
    }

    public static Builder builder() {
        return new zzbr();
    }

    public static ReportSystemUpdateDownloadedResponse getDefaultInstance() {
        return new zzbt(null);
    }

    public abstract Builder toBuilder();
}
