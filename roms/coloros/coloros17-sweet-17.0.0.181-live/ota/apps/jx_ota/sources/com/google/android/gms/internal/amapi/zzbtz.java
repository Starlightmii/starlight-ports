package com.google.android.gms.internal.amapi;

import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.coroutines.h;
import kotlin.coroutines.i;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.m1;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzbtz implements m1 {
    public static final zzbty zza = new zzbty(null);
    private final zzawu zzb;

    public zzbtz(zzawu grpcContext) {
        j.g(grpcContext, "grpcContext");
        this.zzb = grpcContext;
    }

    @Override // kotlin.coroutines.i
    public final Object fold(Object obj, c operation) {
        j.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // kotlin.coroutines.i
    public final g get(h hVar) {
        return f.a(this, hVar);
    }

    @Override // kotlin.coroutines.g
    public final h getKey() {
        return zza;
    }

    @Override // kotlin.coroutines.i
    public final i minusKey(h hVar) {
        return f.b(this, hVar);
    }

    @Override // kotlin.coroutines.i
    public final i plus(i iVar) {
        return f.c(iVar, this);
    }

    @Override // kotlinx.coroutines.m1
    public final /* bridge */ /* synthetic */ void restoreThreadContext(i context, Object obj) {
        zzawu oldState = (zzawu) obj;
        j.g(context, "context");
        j.g(oldState, "oldState");
        this.zzb.zzh(oldState);
    }

    @Override // kotlinx.coroutines.m1
    public final /* bridge */ /* synthetic */ Object updateThreadContext(i context) {
        j.g(context, "context");
        zzawu zzawuVarZza = this.zzb.zza();
        j.f(zzawuVarZza, "attach(...)");
        return zzawuVarZza;
    }
}
