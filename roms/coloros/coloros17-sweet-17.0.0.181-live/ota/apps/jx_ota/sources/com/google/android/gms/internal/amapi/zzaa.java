package com.google.android.gms.internal.amapi;

import java.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class zzaa {
    private boolean zza = false;
    private boolean zzb = false;
    private boolean zzc = false;
    private final Duration zzd = Duration.ofMillis(120000);
    private final Duration zze = Duration.ofMillis(20000);

    public final zzaa zza(boolean z10) {
        this.zzb = true;
        return this;
    }

    public final zzaa zzb(boolean z10) {
        this.zzc = true;
        return this;
    }

    public final zzaa zzc(boolean z10) {
        this.zza = true;
        return this;
    }

    public final zzac zzd() {
        return new zzac(83301700, true, 12800000, true, false, false, this.zza, true, this.zzb, false, false, this.zzc, 3, this.zzd, this.zze, null);
    }
}
