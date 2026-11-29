package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.heytap.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes.dex */
public final class zzaxo {
    private String zza;
    private zzaxp zzb;
    private Long zzc;
    private zzayl zzd;

    public final zzaxo zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzaxo zzb(zzaxp zzaxpVar) {
        this.zzb = zzaxpVar;
        return this;
    }

    public final zzaxo zzc(zzayl zzaylVar) {
        this.zzd = zzaylVar;
        return this;
    }

    public final zzaxo zzd(long j2) {
        this.zzc = Long.valueOf(j2);
        return this;
    }

    public final zzaxq zze() {
        y.l(this.zza, Message.DESCRIPTION);
        y.l(this.zzb, "severity");
        y.l(this.zzc, "timestampNanos");
        return new zzaxq(this.zza, this.zzb, this.zzc.longValue(), null, this.zzd, null);
    }
}
