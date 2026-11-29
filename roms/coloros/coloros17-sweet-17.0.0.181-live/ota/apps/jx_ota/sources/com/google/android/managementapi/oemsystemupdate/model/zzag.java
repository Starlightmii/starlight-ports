package com.google.android.managementapi.oemsystemupdate.model;

import com.google.common.collect.ImmutableList;
import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzag extends NotifySystemUpdatesChangedRequest {
    private final ImmutableList zza;

    public /* synthetic */ zzag(ImmutableList immutableList, zzaf zzafVar) {
        this.zza = immutableList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NotifySystemUpdatesChangedRequest) {
            return this.zza.equals(((NotifySystemUpdatesChangedRequest) obj).getSystemUpdates());
        }
        return false;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedRequest
    public ImmutableList<SystemUpdate> getSystemUpdates() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedRequest
    public final NotifySystemUpdatesChangedRequest.Builder toBuilder() {
        return new zzae(this);
    }

    public final String toString() {
        return a.u("NotifySystemUpdatesChangedRequest{systemUpdates=", this.zza.toString(), "}");
    }
}
