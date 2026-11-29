package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzhl extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzjr zzjrVar = (zzjr) obj;
        int iOrdinal = zzjrVar.ordinal();
        if (iOrdinal == 0) {
            return zzhx.UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzhx.SUCCESS;
        }
        if (iOrdinal == 2) {
            return zzhx.APP_NOT_FOUND;
        }
        if (iOrdinal == 3) {
            return zzhx.APP_PROTECTED;
        }
        if (iOrdinal == 4) {
            return zzhx.API_LEVEL;
        }
        if (iOrdinal == 5) {
            return zzhx.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzjrVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzhx zzhxVar = (zzhx) obj;
        int iOrdinal = zzhxVar.ordinal();
        if (iOrdinal == 0) {
            return zzjr.UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzjr.SUCCESS;
        }
        if (iOrdinal == 2) {
            return zzjr.APP_NOT_FOUND;
        }
        if (iOrdinal == 3) {
            return zzjr.APP_PROTECTED;
        }
        if (iOrdinal == 4) {
            return zzjr.API_LEVEL;
        }
        if (iOrdinal == 5) {
            return zzjr.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzhxVar)));
    }
}
