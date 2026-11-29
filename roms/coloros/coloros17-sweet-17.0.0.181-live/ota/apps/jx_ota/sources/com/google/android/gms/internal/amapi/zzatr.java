package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzatr extends RuntimeException {
    public zzatr(zzasr zzasrVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzasa zza() {
        return new zzasa(getMessage());
    }
}
