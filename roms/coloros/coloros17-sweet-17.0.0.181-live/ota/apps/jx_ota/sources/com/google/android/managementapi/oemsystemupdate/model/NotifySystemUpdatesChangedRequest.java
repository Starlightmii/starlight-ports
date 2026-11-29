package com.google.android.managementapi.oemsystemupdate.model;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public abstract class NotifySystemUpdatesChangedRequest {

    public static abstract class Builder {
        public abstract NotifySystemUpdatesChangedRequest build();

        public Builder setSystemUpdates(Iterable<SystemUpdate> iterable) {
            zza(ImmutableList.copyOf(iterable));
            return this;
        }

        public abstract Builder zza(ImmutableList immutableList);
    }

    public static Builder builder() {
        zzae zzaeVar = new zzae();
        zzaeVar.zza(ImmutableList.of());
        return zzaeVar;
    }

    public static NotifySystemUpdatesChangedRequest getDefaultInstance() {
        return builder().build();
    }

    public abstract ImmutableList<SystemUpdate> getSystemUpdates();

    public abstract Builder toBuilder();
}
