package com.google.android.gms.internal.amapi;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.flow.e2;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: classes.dex */
public final class zzbuc {
    public static final Object zza(w0 w0Var, String str, Exception exc, c cVar) {
        CancellationException cancellationException = new CancellationException("Collection of responses completed exceptionally");
        cancellationException.initCause(exc);
        w0Var.b(cancellationException);
        Object objI = w0Var.i(cVar);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : n.f10928a;
    }

    public static final f zzb(f fVar, String str, Object descriptor) {
        j.g(fVar, "<this>");
        j.g(descriptor, "descriptor");
        return new e2(new zzbub(fVar, "request", descriptor, null));
    }
}
