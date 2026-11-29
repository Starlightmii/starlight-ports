package com.google.android.gms.internal.amapi;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzvk {
    public static final boolean zza(ApiException apiException) {
        ConnectionResult connectionResult;
        j.g(apiException, "<this>");
        return (apiException.getStatus().d == null || (connectionResult = apiException.getStatus().d) == null || connectionResult.f5013b != 16) ? false : true;
    }

    public static final boolean zzb(ApiException apiException) {
        j.g(apiException, "<this>");
        if (apiException.getStatus().d == null) {
            return false;
        }
        ConnectionResult connectionResult = apiException.getStatus().d;
        if (connectionResult != null && connectionResult.f5013b == 21700) {
            return true;
        }
        ConnectionResult connectionResult2 = apiException.getStatus().d;
        return connectionResult2 != null && connectionResult2.f5013b == 21701;
    }
}
