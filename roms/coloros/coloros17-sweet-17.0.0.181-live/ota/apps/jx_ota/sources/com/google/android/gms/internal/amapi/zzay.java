package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.accountsetup.AccountSetupUnknownException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzay extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzbi zzb;
    final /* synthetic */ c5.c zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzay(zzbi zzbiVar, c5.c cVar, kotlin.coroutines.c cVar2) {
        super(2, cVar2);
        this.zzb = zzbiVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzay(this.zzb, null, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzay) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AccountSetupUnknownException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzbi zzbiVar = this.zzb;
            zzcdy zzcdyVar = zzcdy.API_LAYER_PUBLIC_LISTENABLE_FUTURE;
            this.zza = 1;
            obj = zzbiVar.zzj(null, zzcdyVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
