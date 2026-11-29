package com.google.android.gms.internal.amapi;

import com.google.common.base.l;

/* JADX INFO: loaded from: classes.dex */
class zzcg extends l {
    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doBackward(Object obj) {
        zzds zzdsVar = (zzds) obj;
        int iOrdinal = zzdsVar.ordinal();
        if (iOrdinal == 0) {
            return zzck.ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzck.ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN;
        }
        if (iOrdinal == 2) {
            return zzck.ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED;
        }
        if (iOrdinal == 3) {
            return zzck.ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE;
        }
        if (iOrdinal == 4) {
            return zzck.ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE;
        }
        if (iOrdinal == 5) {
            return zzck.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzdsVar)));
    }

    @Override // com.google.common.base.l
    public final /* bridge */ /* synthetic */ Object doForward(Object obj) {
        zzck zzckVar = (zzck) obj;
        int iOrdinal = zzckVar.ordinal();
        if (iOrdinal == 0) {
            return zzds.ACCOUNT_SETUP_FAILURE_REASON_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return zzds.ACCOUNT_SETUP_FAILURE_REASON_UNKNOWN;
        }
        if (iOrdinal == 2) {
            return zzds.ACCOUNT_SETUP_FAILURE_ATTEMPT_CANCELLED;
        }
        if (iOrdinal == 3) {
            return zzds.ACCOUNT_SETUP_FAILURE_REQUIRED_ACCOUNT_NOT_IN_ENTERPRISE;
        }
        if (iOrdinal == 4) {
            return zzds.ACCOUNT_SETUP_FAILURE_NEW_ACCOUNT_NOT_IN_ENTERPRISE;
        }
        if (iOrdinal == 5) {
            return zzds.UNRECOGNIZED;
        }
        throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(zzckVar)));
    }
}
