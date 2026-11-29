package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.u;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzxy extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzxz zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzxy(zzxz zzxzVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzxzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzxy(this.zzb, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzxy) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzxz zzxzVar = this.zzb;
            u uVarZzh = zzxzVar.zzh();
            zzxx zzxxVar = new zzxx(zzxzVar, null);
            this.zza = 1;
            obj = a0.x(uVarZzh, zzxxVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
