package com.google.android.gms.tasks;

import a5.b;
import a5.i;

/* JADX INFO: loaded from: classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    public static IllegalStateException of(b bVar) {
        boolean z10;
        boolean z11;
        String strConcat;
        i iVar = (i) bVar;
        synchronized (iVar.f152a) {
            z10 = iVar.c;
        }
        if (!z10) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excA = bVar.a();
        if (excA != null) {
            strConcat = "failure";
        } else {
            i iVar2 = (i) bVar;
            synchronized (iVar2.f152a) {
                try {
                    z11 = false;
                    if (iVar2.c && iVar2.f154e == null) {
                        z11 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            strConcat = z11 ? "result ".concat(String.valueOf(bVar.b())) : "unknown issue";
        }
        return new DuplicateTaskCompletionException("Complete with: ".concat(strConcat), excA);
    }
}
