package com.google.android.gms.internal.amapi;

import f5.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzgu extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzgv zzb;
    final /* synthetic */ d zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgu(zzgv zzgvVar, d dVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzgvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzgu(this.zzb, null, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgu) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        kotlin.d.b(obj);
        if (i9 == 0) {
            zzgv zzgvVar = this.zzb;
            zzaje zzajeVar = zzaje.LISTENABLE_FUTURE;
            this.zza = 1;
            obj = zzgvVar.zzd(null, zzajeVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
