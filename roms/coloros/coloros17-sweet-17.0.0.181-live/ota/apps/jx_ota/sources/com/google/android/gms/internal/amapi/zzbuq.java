package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.n;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
public final class zzbuq implements f {
    final /* synthetic */ f zza;
    final /* synthetic */ c zzb;

    public zzbuq(f fVar, c cVar) {
        this.zza = fVar;
        this.zzb = cVar;
    }

    @Override // kotlinx.coroutines.flow.f
    public final Object collect(g gVar, kotlin.coroutines.c cVar) {
        Object objCollect = this.zza.collect(new zzbup(gVar, this.zzb), cVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : n.f10928a;
    }
}
