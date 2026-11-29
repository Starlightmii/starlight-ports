package com.google.android.gms.internal.amapi;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbrz implements zzbsm {
    final /* synthetic */ zzbsi zza;

    public /* synthetic */ zzbrz(zzbsi zzbsiVar, zzbsh zzbshVar) {
        Objects.requireNonNull(zzbsiVar);
        this.zza = zzbsiVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbsm
    public final zzbsq zza(zzbsp zzbspVar) {
        zzbsi zzbsiVar = this.zza;
        synchronized (zzbsiVar.zzr) {
            zzbsiVar.zzt.add(zzbspVar);
        }
        zzbsg zzbsgVar = new zzbsg(this.zza, zzbspVar);
        zzbsgVar.zze();
        return zzbsgVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzbsm
    public final void zzc() {
        zzbsi zzbsiVar = this.zza;
        synchronized (zzbsiVar.zzr) {
            try {
                if (zzbsiVar.zzo) {
                    return;
                }
                ArrayList arrayList = new ArrayList(zzbsiVar.zzt);
                zzbcf zzbcfVar = zzbsiVar.zzn;
                zzbsiVar.zzo = true;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    zzbsp zzbspVar = (zzbsp) arrayList.get(i9);
                    if (zzbcfVar == null) {
                        zzbspVar.zze();
                    } else {
                        zzbspVar.zzf(zzbcfVar);
                    }
                }
                zzbsi zzbsiVar2 = this.zza;
                synchronized (zzbsiVar2.zzr) {
                    zzbsiVar2.zzs = true;
                    zzbsiVar2.zzz();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
