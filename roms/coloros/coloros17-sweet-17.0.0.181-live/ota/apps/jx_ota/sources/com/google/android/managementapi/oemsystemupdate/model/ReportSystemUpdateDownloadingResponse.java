package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateDownloadingResponse {

    public static abstract class Builder {
        public abstract ReportSystemUpdateDownloadingResponse build();
    }

    public static Builder builder() {
        return new zzcd();
    }

    public static ReportSystemUpdateDownloadingResponse getDefaultInstance() {
        return new zzcf(null);
    }

    public abstract Builder toBuilder();
}
