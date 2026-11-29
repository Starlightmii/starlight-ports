package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzal extends Exception {
    public zzal() {
    }

    public zzal(String str) {
        super(str);
    }

    public zzal(String str, Throwable th) {
        super("ContentProvider query failed", th);
    }
}
