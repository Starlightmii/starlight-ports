package com.google.android.managementapi.oemsystemupdate.model;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
final class zzab extends ListSystemUpdatesResponse.Builder {
    private ImmutableList zza;

    public zzab() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesResponse.Builder
    public final ListSystemUpdatesResponse build() {
        ImmutableList immutableList = this.zza;
        if (immutableList != null) {
            return new zzad(immutableList, null);
        }
        throw new IllegalStateException("Missing required properties: systemUpdates");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesResponse.Builder
    public final ListSystemUpdatesResponse.Builder zza(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null systemUpdates");
        }
        this.zza = immutableList;
        return this;
    }

    public zzab(ListSystemUpdatesResponse listSystemUpdatesResponse) {
        this.zza = listSystemUpdatesResponse.getSystemUpdates();
    }
}
