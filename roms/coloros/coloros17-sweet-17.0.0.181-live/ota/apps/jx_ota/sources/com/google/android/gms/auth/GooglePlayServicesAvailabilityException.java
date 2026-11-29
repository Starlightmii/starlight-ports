package com.google.android.gms.auth;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class GooglePlayServicesAvailabilityException extends UserRecoverableAuthException {
    private final int zza;

    public GooglePlayServicesAvailabilityException(int i9, String str, Intent intent) {
        super(str, intent);
        this.zza = i9;
    }

    public int getConnectionStatusCode() {
        return this.zza;
    }
}
