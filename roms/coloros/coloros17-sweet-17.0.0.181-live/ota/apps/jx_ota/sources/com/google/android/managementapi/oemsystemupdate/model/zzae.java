package com.google.android.managementapi.oemsystemupdate.model;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
final class zzae extends NotifySystemUpdatesChangedRequest.Builder {
    private ImmutableList zza;

    public zzae() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedRequest.Builder
    public final NotifySystemUpdatesChangedRequest build() {
        ImmutableList immutableList = this.zza;
        if (immutableList != null) {
            return new zzag(immutableList, null);
        }
        throw new IllegalStateException("Missing required properties: systemUpdates");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.NotifySystemUpdatesChangedRequest.Builder
    public final NotifySystemUpdatesChangedRequest.Builder zza(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null systemUpdates");
        }
        this.zza = immutableList;
        return this;
    }

    public zzae(NotifySystemUpdatesChangedRequest notifySystemUpdatesChangedRequest) {
        this.zza = notifySystemUpdatesChangedRequest.getSystemUpdates();
    }
}
