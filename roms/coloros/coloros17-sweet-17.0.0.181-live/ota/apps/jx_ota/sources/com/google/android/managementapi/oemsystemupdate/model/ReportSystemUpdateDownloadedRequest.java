package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateDownloadedRequest {

    public static abstract class Builder {
        public abstract ReportSystemUpdateDownloadedRequest build();

        public abstract Builder setName(String str);
    }

    public static Builder builder() {
        zzbo zzboVar = new zzbo();
        zzboVar.setName("");
        return zzboVar;
    }

    public static ReportSystemUpdateDownloadedRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract String getName();

    public abstract Builder toBuilder();
}
