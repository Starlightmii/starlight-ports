package com.google.android.gms.internal.amapi;

import c5.d;
import com.google.android.managementapi.accountsetup.AccountSetupUnknownException;
import com.google.android.managementapi.environment.exception.EnvironmentNotReadyException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbg extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzbi zzb;
    final /* synthetic */ d zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbg(zzbi zzbiVar, d dVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzbiVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzbg(this.zzb, null, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbg) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AccountSetupUnknownException, EnvironmentNotReadyException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        kotlin.d.b(obj);
        if (i9 == 0) {
            zzbi zzbiVar = this.zzb;
            zzcdy zzcdyVar = zzcdy.API_LAYER_PUBLIC_LISTENABLE_FUTURE;
            this.zza = 1;
            obj = zzbiVar.zzm(null, zzcdyVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
