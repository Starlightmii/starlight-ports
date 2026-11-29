package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzvx extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzvy zzb;
    final /* synthetic */ l5.c zzc;
    final /* synthetic */ ComponentName zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvx(zzvy zzvyVar, l5.c cVar, ComponentName componentName, kotlin.coroutines.c cVar2) {
        super(2, cVar2);
        this.zzb = zzvyVar;
        this.zzd = componentName;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzvx(this.zzb, null, this.zzd, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzvx) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzvy zzvyVar = this.zzb;
            ComponentName componentName = this.zzd;
            zzaje zzajeVar = zzaje.LISTENABLE_FUTURE;
            this.zza = 1;
            obj = zzvyVar.zzr(null, componentName, zzajeVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
