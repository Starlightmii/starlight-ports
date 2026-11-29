package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.n;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes.dex */
public final class zzxr implements f {
    final /* synthetic */ f zza;

    public zzxr(f fVar) {
        this.zza = fVar;
    }

    @Override // kotlinx.coroutines.flow.f
    public final Object collect(g gVar, c cVar) {
        Object objCollect = this.zza.collect(new zzxq(gVar), cVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : n.f10928a;
    }
}
