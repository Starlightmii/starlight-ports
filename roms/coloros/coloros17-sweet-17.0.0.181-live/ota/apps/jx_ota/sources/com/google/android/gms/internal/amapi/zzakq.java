package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public final class zzakq extends Exception {
    public zzakq(Throwable th, zzalg zzalgVar, StackTraceElement[] stackTraceElementArr) {
        super(zzalgVar.toString(), th);
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return this;
    }
}
