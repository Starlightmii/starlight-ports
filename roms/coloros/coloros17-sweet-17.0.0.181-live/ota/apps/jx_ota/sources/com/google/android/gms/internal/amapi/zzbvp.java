package com.google.android.gms.internal.amapi;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class zzbvp extends zzbvo {
    final /* synthetic */ zzbvq zza;

    public zzbvp(zzbvq zzbvqVar) {
        Objects.requireNonNull(zzbvqVar);
        this.zza = zzbvqVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbvo, com.google.android.gms.internal.amapi.zzayr
    public void zze(zzawi zzawiVar, zzayy zzayyVar) {
        zzbvq zzbvqVar = this.zza;
        if (zzbvqVar.zzd == zzawi.SHUTDOWN) {
            return;
        }
        zzbvqVar.zzd = zzawiVar;
        zzbvqVar.zze = zzayyVar;
        zzbvs zzbvsVar = zzbvqVar.zza;
        if (zzbvsVar.zzf) {
            return;
        }
        zzbvsVar.zzk();
    }

    @Override // com.google.android.gms.internal.amapi.zzbvo
    public final zzayr zzf() {
        return this.zza.zza.zzl;
    }
}
