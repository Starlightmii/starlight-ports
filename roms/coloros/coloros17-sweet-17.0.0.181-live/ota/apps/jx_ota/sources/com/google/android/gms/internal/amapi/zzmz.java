package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzmz extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzqr zzqrVar = (zzqr) obj;
        int iOrdinal = zzqrVar.ordinal();
        if (iOrdinal == 0) {
            return zzos.WORK_PROFILE_STATE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzos.WORK_PROFILE_PRESENT;
        }
        if (iOrdinal == 2) {
            return zzos.WORK_PROFILE_NOT_PRESENT;
        }
        if (iOrdinal == 3) {
            return zzos.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzqrVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzos zzosVar = (zzos) obj;
        int iOrdinal = zzosVar.ordinal();
        if (iOrdinal == 0) {
            return zzqr.WORK_PROFILE_STATE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzqr.WORK_PROFILE_PRESENT;
        }
        if (iOrdinal == 2) {
            return zzqr.WORK_PROFILE_NOT_PRESENT;
        }
        if (iOrdinal == 3) {
            return zzqr.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzosVar)));
    }
}
