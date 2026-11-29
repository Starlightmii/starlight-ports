package com.google.android.gms.internal.amapi;

import kotlin.Result;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
final class zzbs extends ContinuationImpl {
    int zza;
    int zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzbt zze;
    int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbs(zzbt zzbtVar, c cVar) {
        super(cVar);
        this.zze = zzbtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        Object objZzc = this.zze.zzc(this);
        return objZzc == CoroutineSingletons.COROUTINE_SUSPENDED ? objZzc : Result.m47boximpl(objZzc);
    }
}
