package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzmy extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzqq zzqqVar = (zzqq) obj;
        int iOrdinal = zzqqVar.ordinal();
        if (iOrdinal == 0) {
            return zzor.OWNERSHIP_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzor.COMPANY_OWNED;
        }
        if (iOrdinal == 2) {
            return zzor.PERSONALLY_OWNED;
        }
        if (iOrdinal == 3) {
            return zzor.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzqqVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzor zzorVar = (zzor) obj;
        int iOrdinal = zzorVar.ordinal();
        if (iOrdinal == 0) {
            return zzqq.OWNERSHIP_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzqq.COMPANY_OWNED;
        }
        if (iOrdinal == 2) {
            return zzqq.PERSONALLY_OWNED;
        }
        if (iOrdinal == 3) {
            return zzqq.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzorVar)));
    }
}
