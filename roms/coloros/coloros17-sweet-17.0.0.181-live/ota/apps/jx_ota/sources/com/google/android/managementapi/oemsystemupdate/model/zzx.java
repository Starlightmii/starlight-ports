package com.google.android.managementapi.oemsystemupdate.model;

import com.google.common.collect.ImmutableList;
import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzx extends ListPendingSystemUpdatesResponse {
    private final ImmutableList zza;

    public /* synthetic */ zzx(ImmutableList immutableList, zzw zzwVar) {
        this.zza = immutableList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ListPendingSystemUpdatesResponse) {
            return this.zza.equals(((ListPendingSystemUpdatesResponse) obj).getSystemUpdates());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesResponse
    public ImmutableList<SystemUpdate> getSystemUpdates() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesResponse
    public final ListPendingSystemUpdatesResponse.Builder toBuilder() {
        return new zzv(this);
    }

    public final String toString() {
        return a.u("ListPendingSystemUpdatesResponse{systemUpdates=", this.zza.toString(), "}");
    }
}
