package com.google.android.managementapi.oemsystemupdate.model;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
final class zzv extends ListPendingSystemUpdatesResponse.Builder {
    private ImmutableList zza;

    public zzv() {
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesResponse.Builder
    public final ListPendingSystemUpdatesResponse build() {
        ImmutableList immutableList = this.zza;
        if (immutableList != null) {
            return new zzx(immutableList, null);
        }
        throw new IllegalStateException("Missing required properties: systemUpdates");
    }

    @Override // com.google.android.managementapi.oemsystemupdate.model.ListPendingSystemUpdatesResponse.Builder
    public final ListPendingSystemUpdatesResponse.Builder zza(ImmutableList immutableList) {
        if (immutableList == null) {
            throw new NullPointerException("Null systemUpdates");
        }
        this.zza = immutableList;
        return this;
    }

    public zzv(ListPendingSystemUpdatesResponse listPendingSystemUpdatesResponse) {
        this.zza = listPendingSystemUpdatesResponse.getSystemUpdates();
    }
}
