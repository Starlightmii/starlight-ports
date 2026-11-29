package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zznj extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzsd zzsdVar = (zzsd) obj;
        int iOrdinal = zzsdVar.ordinal();
        if (iOrdinal == 0) {
            return zzqe.UPDATE_STATUS_UNKNOWN;
        }
        if (iOrdinal == 1) {
            return zzqe.UP_TO_DATE;
        }
        if (iOrdinal == 2) {
            return zzqe.UNKNOWN_UPDATE_AVAILABLE;
        }
        if (iOrdinal == 3) {
            return zzqe.SECURITY_UPDATE_AVAILABLE;
        }
        if (iOrdinal == 4) {
            return zzqe.OS_UPDATE_AVAILABLE;
        }
        if (iOrdinal == 5) {
            return zzqe.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzsdVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzqe zzqeVar = (zzqe) obj;
        int iOrdinal = zzqeVar.ordinal();
        if (iOrdinal == 0) {
            return zzsd.UPDATE_STATUS_UNKNOWN;
        }
        if (iOrdinal == 1) {
            return zzsd.UP_TO_DATE;
        }
        if (iOrdinal == 2) {
            return zzsd.UNKNOWN_UPDATE_AVAILABLE;
        }
        if (iOrdinal == 3) {
            return zzsd.SECURITY_UPDATE_AVAILABLE;
        }
        if (iOrdinal == 4) {
            return zzsd.OS_UPDATE_AVAILABLE;
        }
        if (iOrdinal == 5) {
            return zzsd.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzqeVar)));
    }
}
