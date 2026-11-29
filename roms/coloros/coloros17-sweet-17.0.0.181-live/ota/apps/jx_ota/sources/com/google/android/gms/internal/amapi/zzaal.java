package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.GetUpdateControlStateRequest;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzaal extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ GetUpdateControlStateRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaal(zzabm zzabmVar, GetUpdateControlStateRequest getUpdateControlStateRequest, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzabmVar;
        this.zzc = getUpdateControlStateRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzaal(this.zzb, this.zzc, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaal) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            GetUpdateControlStateRequest getUpdateControlStateRequest = this.zzc;
            this.zza = 1;
            obj = zzabmVar.getUpdateControlState(getUpdateControlStateRequest, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
