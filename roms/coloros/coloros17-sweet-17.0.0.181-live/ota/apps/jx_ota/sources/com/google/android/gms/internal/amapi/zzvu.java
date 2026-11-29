package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.common.exceptions.InternalException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import l5.b;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzvu extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzvy zzb;
    final /* synthetic */ b zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvu(zzvy zzvyVar, b bVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzvyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzvu(this.zzb, null, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzvu) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InternalException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzvy zzvyVar = this.zzb;
            zzaje zzajeVar = zzaje.LISTENABLE_FUTURE;
            this.zza = 1;
            obj = zzvyVar.zzq(null, zzajeVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
