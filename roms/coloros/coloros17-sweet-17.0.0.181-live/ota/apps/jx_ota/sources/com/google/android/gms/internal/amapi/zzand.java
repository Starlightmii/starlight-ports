package com.google.android.gms.internal.amapi;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class zzand implements zzamv {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzamc zzd;
    private final int zze;

    private zzand(String str, boolean z10, int i9, Level level, boolean z11, Set set, zzamc zzamcVar) {
        this.zza = "";
        this.zze = 2;
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzamcVar;
    }

    @Override // com.google.android.gms.internal.amapi.zzamv
    public final zzalq zza(String str) {
        return new zzang(this.zza, str, true, 2, this.zzb, this.zzc, this.zzd, null);
    }

    public final zzand zzb(boolean z10) {
        Set set = this.zzc;
        zzamc zzamcVar = this.zzd;
        return new zzand(this.zza, true, 2, Level.OFF, false, set, zzamcVar);
    }

    private zzand() {
        this("", true, 2, Level.ALL, false, zzang.zza, zzang.zzb);
    }
}
