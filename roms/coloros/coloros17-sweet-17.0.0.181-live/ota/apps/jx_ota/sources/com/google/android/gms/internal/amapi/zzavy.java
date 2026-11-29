package com.google.android.gms.internal.amapi;

import com.coui.appcompat.poplist.d;
import com.google.common.base.y;

/* JADX INFO: loaded from: classes.dex */
public final class zzavy {
    private final zzavm zza;
    private final int zzb;
    private final boolean zzc;
    private final boolean zzd;

    public zzavy(zzavm zzavmVar, int i9, boolean z10, boolean z11) {
        y.l(zzavmVar, "callOptions");
        this.zza = zzavmVar;
        this.zzb = i9;
        this.zzc = z10;
        this.zzd = z11;
    }

    public static zzavx zza() {
        return new zzavx();
    }

    public final String toString() {
        d dVarE = y.E(this);
        dVarE.b(this.zza, "callOptions");
        dVarE.a(this.zzb, "previousAttempts");
        dVarE.e("isTransparentRetry", this.zzc);
        dVarE.e("isHedging", this.zzd);
        return dVarE.toString();
    }
}
