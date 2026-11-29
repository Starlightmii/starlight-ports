package com.google.android.gms.internal.amapi;

import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class zzavd {
    private zzavg zza;
    private IdentityHashMap zzb;

    public /* synthetic */ zzavd(zzavg zzavgVar, zzavf zzavfVar) {
        this.zza = zzavgVar;
    }

    private final IdentityHashMap zzd(int i9) {
        if (this.zzb == null) {
            IdentityHashMap identityHashMap = new IdentityHashMap(this.zza.zzc.size() + i9);
            this.zzb = identityHashMap;
            identityHashMap.putAll(this.zza.zzc);
            this.zza = null;
        }
        return this.zzb;
    }

    public final zzavd zza(zzave zzaveVar) {
        zzavg zzavgVar = this.zza;
        if (zzavgVar == null) {
            this.zzb.remove(zzaveVar);
        } else if (zzavgVar.zzc.containsKey(zzaveVar)) {
            zzd(0).remove(zzaveVar);
        }
        return this;
    }

    public final zzavd zzb(zzave zzaveVar, Object obj) {
        zzd(1).put(zzaveVar, obj);
        return this;
    }

    public final zzavg zzc() {
        if (this.zzb != null) {
            this.zza = new zzavg(this.zzb, null);
            this.zzb = null;
        }
        return this.zza;
    }
}
