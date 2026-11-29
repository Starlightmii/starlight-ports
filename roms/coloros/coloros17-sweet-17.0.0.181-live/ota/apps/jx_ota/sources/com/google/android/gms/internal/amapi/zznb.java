package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zznb extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzqv zzqvVar = (zzqv) obj;
        int iOrdinal = zzqvVar.ordinal();
        if (iOrdinal == 0) {
            return zzow.GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzow.ENFORCED_BY_POLICY;
        }
        if (iOrdinal == 2) {
            return zzow.ENABLED;
        }
        if (iOrdinal == 3) {
            return zzow.DISABLED;
        }
        if (iOrdinal == 4) {
            return zzow.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzqvVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzow zzowVar = (zzow) obj;
        int iOrdinal = zzowVar.ordinal();
        if (iOrdinal == 0) {
            return zzqv.GOOGLE_PLAY_PROTECT_VERIFY_APPS_STATE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzqv.ENFORCED_BY_POLICY;
        }
        if (iOrdinal == 2) {
            return zzqv.ENABLED;
        }
        if (iOrdinal == 3) {
            return zzqv.DISABLED;
        }
        if (iOrdinal == 4) {
            return zzqv.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzowVar)));
    }
}
