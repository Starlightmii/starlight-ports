package com.google.android.managementapi.oemsystemupdate.model;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzaa extends ListSystemUpdatesRequest {
    private final SystemUpdateView zza;

    public /* synthetic */ zzaa(SystemUpdateView systemUpdateView, zzz zzzVar) {
        this.zza = systemUpdateView;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ListSystemUpdatesRequest) {
            return this.zza.equals(((ListSystemUpdatesRequest) obj).getView());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesRequest
    public SystemUpdateView getView() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesRequest
    public final ListSystemUpdatesRequest.Builder toBuilder() {
        return new zzy(this);
    }

    public final String toString() {
        return a.u("ListSystemUpdatesRequest{view=", this.zza.toString(), "}");
    }
}
