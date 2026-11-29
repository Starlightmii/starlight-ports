package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzng extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzrq zzrqVar = (zzrq) obj;
        int iOrdinal = zzrqVar.ordinal();
        if (iOrdinal == 0) {
            return zzpr.PRIVATE_DNS_STATE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzpr.ACTIVE;
        }
        if (iOrdinal == 2) {
            return zzpr.INACTIVE;
        }
        if (iOrdinal == 3) {
            return zzpr.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzrqVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzpr zzprVar = (zzpr) obj;
        int iOrdinal = zzprVar.ordinal();
        if (iOrdinal == 0) {
            return zzrq.PRIVATE_DNS_STATE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzrq.ACTIVE;
        }
        if (iOrdinal == 2) {
            return zzrq.INACTIVE;
        }
        if (iOrdinal == 3) {
            return zzrq.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzprVar)));
    }
}
