package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListSystemUpdatesRequest {

    public static abstract class Builder {
        public abstract ListSystemUpdatesRequest build();

        public abstract Builder setView(SystemUpdateView systemUpdateView);
    }

    public static Builder builder() {
        zzy zzyVar = new zzy();
        zzyVar.setView(SystemUpdateView.SYSTEM_UPDATE_VIEW_UNSPECIFIED);
        return zzyVar;
    }

    public static ListSystemUpdatesRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract SystemUpdateView getView();

    public abstract Builder toBuilder();
}
