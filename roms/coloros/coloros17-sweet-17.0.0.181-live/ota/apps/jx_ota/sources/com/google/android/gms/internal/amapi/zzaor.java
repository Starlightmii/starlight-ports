package com.google.android.gms.internal.amapi;

import dc.a;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzaor extends zzapc {
    private final String zza;

    @Nullable
    private final zzapb zzb;

    public /* synthetic */ zzaor(String str, zzazz zzazzVar, zzapb zzapbVar, zzaoq zzaoqVar) {
        this.zza = str;
        this.zzb = zzapbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzapc) {
            zzapc zzapcVar = (zzapc) obj;
            if (this.zza.equals(zzapcVar.zzc())) {
                zzapcVar.zzb();
                zzapb zzapbVar = this.zzb;
                if (zzapbVar != null ? zzapbVar.equals(zzapcVar.zza()) : zzapcVar.zza() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        zzapb zzapbVar = this.zzb;
        return (zzapbVar == null ? 0 : zzapbVar.hashCode()) ^ (iHashCode * (-721379959));
    }

    public final String toString() {
        return a.i(new StringBuilder("GrpcMethodConfig{service="), this.zza, ", method=null, grpcRetryConfig=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.gms.internal.amapi.zzapc
    @Nullable
    public final zzapb zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzapc
    @Nullable
    public final zzazz zzb() {
        return null;
    }

    @Override // com.google.android.gms.internal.amapi.zzapc
    public final String zzc() {
        return this.zza;
    }
}
