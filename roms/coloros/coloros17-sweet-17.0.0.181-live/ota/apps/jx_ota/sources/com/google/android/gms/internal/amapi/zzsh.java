package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.dpcmigration.DpcMigrationInternalException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzsh extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzsn zzb;
    final /* synthetic */ j5.c zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzsh(zzsn zzsnVar, j5.c cVar, kotlin.coroutines.c cVar2) {
        super(2, cVar2);
        this.zzb = zzsnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzsh(this.zzb, null, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzsh) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws DpcMigrationInternalException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzsn zzsnVar = this.zzb;
            zzaje zzajeVar = zzaje.LISTENABLE_FUTURE;
            this.zza = 1;
            obj = zzsnVar.zzi(null, zzajeVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
