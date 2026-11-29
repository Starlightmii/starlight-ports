package com.google.android.gms.internal.amapi;

import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes.dex */
@Immutable
public enum zzbta implements zzbka {
    SUBCHANNEL_SHUTDOWN("subchannel shutdown"),
    CONNECTION_RESET("connection reset"),
    CONNECTION_TIMED_OUT("connection timed out"),
    CONNECTION_ABORTED("connection aborted"),
    SOCKET_ERROR("socket error"),
    UNKNOWN("unknown");

    private final String zzh;

    zzbta(String str) {
        this.zzh = str;
    }

    @Override // com.google.android.gms.internal.amapi.zzbka
    public final String zza() {
        return this.zzh;
    }
}
