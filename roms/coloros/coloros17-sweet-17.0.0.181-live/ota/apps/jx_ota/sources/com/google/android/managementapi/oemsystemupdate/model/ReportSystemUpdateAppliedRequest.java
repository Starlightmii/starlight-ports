package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ReportSystemUpdateAppliedRequest {

    public static abstract class Builder {
        public abstract ReportSystemUpdateAppliedRequest build();

        public abstract Builder setName(String str);
    }

    public static Builder builder() {
        zzaq zzaqVar = new zzaq();
        zzaqVar.setName("");
        return zzaqVar;
    }

    public static ReportSystemUpdateAppliedRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract String getName();

    public abstract Builder toBuilder();
}
