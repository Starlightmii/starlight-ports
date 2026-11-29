package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.s;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzwg extends SuspendLambda implements c {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzwk zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzwg(zzwk zzwkVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzwkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzwg(this.zzb, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzwg) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            s sVar = new s(new zzwf(this.zzb.zze), 1);
            this.zza = 1;
            obj = h.d(sVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
