package com.google.android.gms.internal.amapi;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzaqy {
    static final zzaqy zza = new zzaqy(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc;
    private final Map zzd;

    public zzaqy() {
        this.zzd = new HashMap();
    }

    public static zzaqy zza() {
        int i9 = zzapw.zza;
        return zza;
    }

    public final zzarl zzb(zzasr zzasrVar, int i9) {
        return (zzarl) this.zzd.get(new zzaqx(zzasrVar, i9));
    }

    public zzaqy(boolean z10) {
        this.zzd = Collections.emptyMap();
    }
}
