package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzmw extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzql zzqlVar = (zzql) obj;
        int iOrdinal = zzqlVar.ordinal();
        if (iOrdinal == 0) {
            return zzom.APPLICATION_SOURCE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzom.SYSTEM_APP_FACTORY_VERSION;
        }
        if (iOrdinal == 2) {
            return zzom.SYSTEM_APP_UPDATED_VERSION;
        }
        if (iOrdinal == 3) {
            return zzom.INSTALLED_FROM_PLAY_STORE;
        }
        if (iOrdinal == 4) {
            return zzom.CUSTOM;
        }
        if (iOrdinal == 5) {
            return zzom.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzqlVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzom zzomVar = (zzom) obj;
        int iOrdinal = zzomVar.ordinal();
        if (iOrdinal == 0) {
            return zzql.APPLICATION_SOURCE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzql.SYSTEM_APP_FACTORY_VERSION;
        }
        if (iOrdinal == 2) {
            return zzql.SYSTEM_APP_UPDATED_VERSION;
        }
        if (iOrdinal == 3) {
            return zzql.INSTALLED_FROM_PLAY_STORE;
        }
        if (iOrdinal == 4) {
            return zzql.CUSTOM;
        }
        if (iOrdinal == 5) {
            return zzql.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzomVar)));
    }
}
