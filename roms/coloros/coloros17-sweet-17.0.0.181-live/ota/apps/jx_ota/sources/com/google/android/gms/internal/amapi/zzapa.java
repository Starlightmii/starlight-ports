package com.google.android.gms.internal.amapi;

import com.google.common.base.y;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzapa {
    public abstract zzapa zza(double d);

    public abstract zzapa zzc(float f3);

    public abstract zzapa zzd(int i9);

    public abstract zzapa zze(float f3);

    public abstract zzapa zzf(ImmutableList immutableList);

    public abstract zzapb zzg();

    public final zzapb zzh() {
        zzapb zzapbVarZzg = zzg();
        int iZzd = zzapbVarZzg.zzd();
        y.o("maxAttempts must be greater than or equal to 2. Was %s", iZzd, iZzd >= 2);
        double dZzb = zzapbVarZzg.zzb();
        boolean z10 = dZzb > 0.0d;
        Double dValueOf = Double.valueOf(dZzb);
        y.s(z10, "Initial backoff seconds must be greater than 0. Was %s", dValueOf);
        double dZzc = zzapbVarZzg.zzc();
        y.t(dZzc > dZzb, "maxBackoffSeconds must be greater than initialBackoffSeconds. Were %s and %s, respectively", Double.valueOf(dZzc), dValueOf);
        double dZza = zzapbVarZzg.zza();
        y.s(dZza >= 1.0d, "backoffMultiplier must be greater than or equal to 1. Was %s", Double.valueOf(dZza));
        y.p("retryableStatusCodes may not be empty.", !zzapbVarZzg.zze().isEmpty());
        return zzapbVarZzg;
    }
}
