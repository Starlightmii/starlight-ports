package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.common.exceptions.InternalException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppDisabledException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppNotInstalledException;
import com.google.android.managementapi.environment.exception.AndroidDevicePolicyAppNotUpdatedException;
import h5.a;
import java.util.concurrent.TimeoutException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzma extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzmc zzb;
    final /* synthetic */ a zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzma(zzmc zzmcVar, a aVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzmcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzma(this.zzb, null, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzma) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AndroidDevicePolicyAppNotInstalledException, InternalException, TimeoutException, AndroidDevicePolicyAppNotUpdatedException, AndroidDevicePolicyAppDisabledException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzmc zzmcVar = this.zzb;
            this.zza = 1;
            obj = zzmcVar.getDeviceAwait(null, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
