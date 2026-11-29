package com.google.android.managementapi.oemsystemupdate.model;

import com.google.common.collect.ImmutableList;
import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzad extends ListSystemUpdatesResponse {
    private final ImmutableList zza;

    public /* synthetic */ zzad(ImmutableList immutableList, zzac zzacVar) {
        this.zza = immutableList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ListSystemUpdatesResponse) {
            return this.zza.equals(((ListSystemUpdatesResponse) obj).getSystemUpdates());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesResponse
    public ImmutableList<SystemUpdate> getSystemUpdates() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesResponse
    public final ListSystemUpdatesResponse.Builder toBuilder() {
        return new zzab(this);
    }

    public final String toString() {
        return a.u("ListSystemUpdatesResponse{systemUpdates=", this.zza.toString(), "}");
    }
}
