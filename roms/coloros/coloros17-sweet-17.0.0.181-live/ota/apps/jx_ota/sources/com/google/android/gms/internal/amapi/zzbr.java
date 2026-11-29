package com.google.android.gms.internal.amapi;

import kotlin.Result;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
final class zzbr extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbt zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbr(zzbt zzbtVar, c cVar) {
        super(cVar);
        this.zzb = zzbtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objZzd = this.zzb.zzd(null, this);
        return objZzd == CoroutineSingletons.COROUTINE_SUSPENDED ? objZzd : Result.m47boximpl(objZzd);
    }
}
