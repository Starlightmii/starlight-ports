package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableSet;

/* JADX INFO: loaded from: classes.dex */
final class zzaov extends zzapd {
    private ImmutableSet zza;

    @Override // com.google.android.gms.internal.amapi.zzapd
    public final zzapd zza(ImmutableSet immutableSet) {
        if (immutableSet == null) {
            throw new NullPointerException("Null grpcMethodConfigs");
        }
        this.zza = immutableSet;
        return this;
    }

    @Override // com.google.android.gms.internal.amapi.zzapd
    public final zzape zzb() {
        ImmutableSet immutableSet = this.zza;
        if (immutableSet != null) {
            return new zzaox(immutableSet, null);
        }
        throw new IllegalStateException("Missing required properties: grpcMethodConfigs");
    }
}
