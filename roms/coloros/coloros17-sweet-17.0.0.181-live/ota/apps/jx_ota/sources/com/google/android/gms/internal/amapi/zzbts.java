package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbts extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ w0 zzb;
    final /* synthetic */ Exception zzc;
    final /* synthetic */ zzavr zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbts(w0 w0Var, Exception exc, zzavr zzavrVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = w0Var;
        this.zzc = exc;
        this.zzd = zzavrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzbts(this.zzb, this.zzc, this.zzd, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbts) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            w0 w0Var = this.zzb;
            Exception exc = this.zzc;
            this.zza = 1;
            if (zzbuc.zza(w0Var, "Collection of responses completed exceptionally", exc, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        this.zzd.zza("Collection of responses completed exceptionally", this.zzc);
        return n.f10928a;
    }
}
