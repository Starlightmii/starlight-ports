package com.google.android.gms.internal.amapi;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzasd {
    public static final List zza(Object obj, long j2) {
        zzart zzartVar = (zzart) zzatz.zzf(obj, j2);
        if (zzartVar.zzc()) {
            return zzartVar;
        }
        int size = zzartVar.size();
        zzart zzartVarZzd = zzartVar.zzd(size == 0 ? 10 : size + size);
        zzatz.zzs(obj, j2, zzartVarZzd);
        return zzartVarZzd;
    }
}
