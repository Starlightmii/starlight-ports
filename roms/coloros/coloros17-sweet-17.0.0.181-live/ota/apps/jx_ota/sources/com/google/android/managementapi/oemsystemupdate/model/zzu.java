package com.google.android.managementapi.oemsystemupdate.model;

/* JADX INFO: loaded from: classes.dex */
final class zzu extends ListPendingSystemUpdatesRequest {
    private zzu() {
        throw null;
    }

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof ListPendingSystemUpdatesRequest);
    }

    public final int hashCode() {
        return 1;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesRequest
    public final ListPendingSystemUpdatesRequest.Builder toBuilder() {
        return new zzs();
    }

    public final String toString() {
        return "ListPendingSystemUpdatesRequest{}";
    }

    public /* synthetic */ zzu(zzt zztVar) {
    }
}
