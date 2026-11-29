package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class GetSystemUpdateRequest {

    public static abstract class Builder {
        public abstract GetSystemUpdateRequest build();

        public abstract Builder setName(String str);

        public abstract Builder setView(SystemUpdateView systemUpdateView);
    }

    public static Builder builder() {
        zzj zzjVar = new zzj();
        zzjVar.setName("");
        zzjVar.setView(SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED);
        return zzjVar;
    }

    public static GetSystemUpdateRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract String getName();

    public abstract SystemUpdateView getView();

    public abstract Builder toBuilder();
}
