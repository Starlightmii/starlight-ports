package com.google.android.gms.internal.amapi;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzalx {
    private static final zzama zza = new zzalv();
    private static final zzalz zzb = new zzalw();
    private final zzama zze;
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private zzalz zzf = null;

    public final zzalx zza(zzalz zzalzVar) {
        this.zzf = zzalzVar;
        return this;
    }

    public final zzamc zzd() {
        return new zzaly(this, null);
    }

    public final void zzg(zzakv zzakvVar) {
        zzaog.zza(zzakvVar, "key");
        if (!zzakvVar.zzi()) {
            zzama zzamaVar = zza;
            zzaog.zza(zzakvVar, "key");
            this.zzd.remove(zzakvVar);
            this.zzc.put(zzakvVar, zzamaVar);
            return;
        }
        zzalz zzalzVar = zzb;
        zzaog.zza(zzakvVar, "key");
        zzaog.zzc(zzakvVar.zzi(), "key must be repeating");
        this.zzc.remove(zzakvVar);
        this.zzd.put(zzakvVar, zzalzVar);
    }
}
