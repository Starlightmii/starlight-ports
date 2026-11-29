package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;
import i4.l;

/* JADX INFO: loaded from: classes.dex */
public final class zzaf extends Exception {
    public final ConnectionResult zza;

    public zzaf(ConnectionResult connectionResult) {
        l.a("ResolvableConnectionException can only be created with a connection result containing a resolution.", (connectionResult.f5013b == 0 || connectionResult.c == null) ? false : true);
        this.zza = connectionResult;
    }
}
