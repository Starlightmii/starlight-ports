package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes.dex */
public final class zzgx extends RuntimeException {
    public zzgx(o oVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzfa zza() {
        return new zzfa(getMessage());
    }
}
