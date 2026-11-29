package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzxv extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzxz zzb;
    final /* synthetic */ l5.c zzc;
    final /* synthetic */ ComponentName zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzxv(zzxz zzxzVar, l5.c cVar, ComponentName componentName, kotlin.coroutines.c cVar2) {
        super(2, cVar2);
        this.zzb = zzxzVar;
        this.zzd = componentName;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzxv(this.zzb, null, this.zzd, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzxv) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzxz zzxzVar = this.zzb;
            ComponentName componentName = this.zzd;
            this.zza = 1;
            obj = zzxzVar.prepareEnvironment(null, componentName, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
