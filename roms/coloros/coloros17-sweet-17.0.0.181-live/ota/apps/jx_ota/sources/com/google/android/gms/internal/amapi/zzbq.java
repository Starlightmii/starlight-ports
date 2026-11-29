package com.google.android.gms.internal.amapi;

import kotlin.Result;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
final class zzbq extends ContinuationImpl {
    Object zza;
    int zzb;
    int zzc;
    int zzd;
    /* synthetic */ Object zze;
    final /* synthetic */ zzbt zzf;
    int zzg;
    zzee zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbq(zzbt zzbtVar, c cVar) {
        super(cVar);
        this.zzf = zzbtVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zze = obj;
        this.zzg |= Integer.MIN_VALUE;
        Object objZzb = this.zzf.zzb(null, this);
        return objZzb == CoroutineSingletons.COROUTINE_SUSPENDED ? objZzb : Result.m47boximpl(objZzb);
    }
}
