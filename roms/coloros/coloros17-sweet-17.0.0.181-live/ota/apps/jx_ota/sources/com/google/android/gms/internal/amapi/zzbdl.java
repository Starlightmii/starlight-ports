package com.google.android.gms.internal.amapi;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class zzbdl extends zzbdn {
    final /* synthetic */ zzbdn[] zza;

    public zzbdl(zzbdn[] zzbdnVarArr) {
        this.zza = zzbdnVarArr;
    }

    @Override // com.google.android.gms.internal.amapi.zzbdn
    public final zzbcf zza(int i9) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 2; i10++) {
            zzbcf zzbcfVarZza = this.zza[i10].zza(i9);
            if (zzbcfVarZza.zzm()) {
                return zzbcfVarZza;
            }
            arrayList.add(zzbcfVarZza);
        }
        Iterator it = arrayList.iterator();
        zzbcf zzbcfVarZzd = (zzbcf) it.next();
        while (it.hasNext()) {
            zzbcf zzbcfVar = (zzbcf) it.next();
            zzbcfVarZzd = zzbcfVarZzd.zzd(zzbcfVar.zzj());
            if (zzbcfVar.zzk() != null) {
                if (zzbcfVarZzd.zzk() != null) {
                    zzbcfVarZzd.zzk().addSuppressed(zzbcfVar.zzk());
                } else {
                    zzbcfVarZzd = zzbcfVarZzd.zzg(zzbcfVar.zzk());
                }
            }
        }
        return zzbcfVarZzd;
    }
}
