package com.google.android.gms.internal.amapi;

import java.net.URI;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class zzbat extends zzbak {
    final /* synthetic */ zzbaw zza;

    public /* synthetic */ zzbat(zzbaw zzbawVar, zzbav zzbavVar) {
        Objects.requireNonNull(zzbawVar);
        this.zza = zzbawVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    @Nullable
    public final zzbaq zzb(URI uri, zzbai zzbaiVar) {
        zzbar zzbarVarZza = this.zza.zza(uri.getScheme());
        if (zzbarVarZza == null) {
            return null;
        }
        return zzbarVarZza.zzb(uri, zzbaiVar);
    }

    @Override // com.google.android.gms.internal.amapi.zzbak
    public final String zzc() {
        throw null;
    }
}
