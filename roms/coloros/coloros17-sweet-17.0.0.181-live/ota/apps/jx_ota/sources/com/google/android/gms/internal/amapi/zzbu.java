package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.accountsetup.model.AccountSetupAttempt$EnterpriseAccount$AuthenticationType;

/* JADX INFO: loaded from: classes.dex */
public final class zzbu {
    public static AccountSetupAttempt$EnterpriseAccount$AuthenticationType zza(zzcq zzcqVar) {
        int iOrdinal = zzcqVar.ordinal();
        if (iOrdinal != 1) {
            return iOrdinal != 2 ? AccountSetupAttempt$EnterpriseAccount$AuthenticationType.AUTHENTICATION_TYPE_UNSPECIFIED : AccountSetupAttempt$EnterpriseAccount$AuthenticationType.ANONYMOUS;
        }
        return AccountSetupAttempt$EnterpriseAccount$AuthenticationType.USER_AUTHENTICATED;
    }
}
