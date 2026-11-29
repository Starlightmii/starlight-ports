package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzy extends ListSystemUpdatesRequest.Builder {
    private SystemUpdateView zza;

    public zzy() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesRequest.Builder
    public final ListSystemUpdatesRequest build() {
        SystemUpdateView systemUpdateView = this.zza;
        if (systemUpdateView != null) {
            return new zzaa(systemUpdateView, null);
        }
        throw new IllegalStateException("Missing required properties: view");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesRequest.Builder
    public final ListSystemUpdatesRequest.Builder setView(SystemUpdateView systemUpdateView) {
        if (systemUpdateView == null) {
            throw new NullPointerException("Null view");
        }
        this.zza = systemUpdateView;
        return this;
    }

    public zzy(ListSystemUpdatesRequest listSystemUpdatesRequest) {
        this.zza = listSystemUpdatesRequest.getView();
    }
}
