package com.google.android.managementapi.oemsystemupdate.model;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListSystemUpdatesResponse {

    public static abstract class Builder {
        public abstract ListSystemUpdatesResponse build();

        public Builder setSystemUpdates(Iterable<SystemUpdate> iterable) {
            zza(ImmutableList.copyOf(iterable));
            return this;
        }

        public abstract Builder zza(ImmutableList immutableList);
    }

    public static Builder builder() {
        zzab zzabVar = new zzab();
        zzabVar.zza(ImmutableList.of());
        return zzabVar;
    }

    public static ListSystemUpdatesResponse getDefaultInstance() {
        return builder().build();
    }

    public abstract ImmutableList<SystemUpdate> getSystemUpdates();

    public abstract Builder toBuilder();
}
