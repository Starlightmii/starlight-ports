package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzxs extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzxz zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzxs(zzxz zzxzVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzxzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzxs(this.zzb, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzxs) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzxr zzxrVar = new zzxr(this.zzb.zzp.zza());
            this.zza = 1;
            obj = h.d(zzxrVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
