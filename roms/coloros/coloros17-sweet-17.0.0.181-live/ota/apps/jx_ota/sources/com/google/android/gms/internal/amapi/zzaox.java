package com.google.android.gms.internal.amapi;

import com.google.common.collect.ImmutableSet;
import dc.a;

/* JADX INFO: loaded from: classes.dex */
final class zzaox extends zzape {
    private final ImmutableSet zza;

    public /* synthetic */ zzaox(ImmutableSet immutableSet, zzaow zzaowVar) {
        this.zza = immutableSet;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzape) {
            return this.zza.equals(((zzape) obj).zza());
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a.u("GrpcServiceConfig{grpcMethodConfigs=", this.zza.toString(), "}");
    }

    @Override // com.google.android.gms.internal.amapi.zzape
    public final ImmutableSet zza() {
        return this.zza;
    }
}
