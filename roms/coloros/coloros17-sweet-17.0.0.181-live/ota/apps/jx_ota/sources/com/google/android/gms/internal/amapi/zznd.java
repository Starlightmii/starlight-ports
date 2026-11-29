package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zznd extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzri zzriVar = (zzri) obj;
        int iOrdinal = zzriVar.ordinal();
        if (iOrdinal == 0) {
            return zzpj.ISSUE_LEVEL_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzpj.WARNING;
        }
        if (iOrdinal == 2) {
            return zzpj.ERROR;
        }
        if (iOrdinal == 3) {
            return zzpj.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzriVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzpj zzpjVar = (zzpj) obj;
        int iOrdinal = zzpjVar.ordinal();
        if (iOrdinal == 0) {
            return zzri.ISSUE_LEVEL_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzri.WARNING;
        }
        if (iOrdinal == 2) {
            return zzri.ERROR;
        }
        if (iOrdinal == 3) {
            return zzri.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzpjVar)));
    }
}
