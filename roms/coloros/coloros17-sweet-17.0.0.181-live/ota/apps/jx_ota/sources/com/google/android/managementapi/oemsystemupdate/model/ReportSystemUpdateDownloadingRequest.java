package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateDownloadingRequest {

    public static abstract class Builder {
        public abstract ReportSystemUpdateDownloadingRequest build();

        public abstract Builder setName(String str);
    }

    public static Builder builder() {
        zzca zzcaVar = new zzca();
        zzcaVar.setName("");
        return zzcaVar;
    }

    public static ReportSystemUpdateDownloadingRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract String getName();

    public abstract Builder toBuilder();
}
