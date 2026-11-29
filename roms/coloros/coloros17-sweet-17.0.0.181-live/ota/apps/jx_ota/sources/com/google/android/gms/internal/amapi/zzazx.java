package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzazx {
    UNARY,
    CLIENT_STREAMING,
    SERVER_STREAMING,
    BIDI_STREAMING,
    UNKNOWN;

    public final boolean zza() {
        return this == UNARY || this == SERVER_STREAMING;
    }

    public final boolean zzb() {
        return this == UNARY || this == CLIENT_STREAMING;
    }
}
