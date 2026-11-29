package com.google.android.gms.internal.amapi;

import java.net.SocketAddress;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbnx extends zzbaq {
    final /* synthetic */ zzbny zzb;

    public zzbnx(zzbny zzbnyVar) {
        Objects.requireNonNull(zzbnyVar);
        this.zzb = zzbnyVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final String zza() {
        return this.zzb.zzb;
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.amapi.zzbaq
    public final void zzd(zzbal zzbalVar) {
        SocketAddress socketAddress = this.zzb.zza;
        zzbam zzbamVarZzc = zzban.zzc();
        zzavg zzavgVar = zzavg.zza;
        zzbamVarZzc.zza(zzbch.zzc(Collections.singletonList(new zzaxd(Collections.singletonList(socketAddress), zzavgVar))));
        zzbamVarZzc.zzb(zzavgVar);
        zzbalVar.zza(zzbamVarZzc.zzd());
    }
}
