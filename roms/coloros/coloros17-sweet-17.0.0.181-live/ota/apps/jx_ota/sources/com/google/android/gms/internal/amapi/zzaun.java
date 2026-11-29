package com.google.android.gms.internal.amapi;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzaun extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaun(String message, Throwable cause) {
        super(message, cause);
        j.g(message, "message");
        j.g(cause, "cause");
    }
}
