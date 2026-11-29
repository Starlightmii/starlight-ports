package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzgx extends SuspendLambda implements c {
    final /* synthetic */ zzgy zza;
    final /* synthetic */ zzkc zzb;
    final /* synthetic */ zzbvn zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgx(zzgy zzgyVar, zzkc zzkcVar, zzbvn zzbvnVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zza = zzgyVar;
        this.zzb = zzkcVar;
        this.zzc = zzbvnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzgx(this.zza, this.zzb, this.zzc, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgx) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        d.b(obj);
        try {
            zzgy.zza(this.zza);
            zzgz.zza(this.zzb);
            throw null;
        } catch (Throwable th) {
            this.zzc.zzb(new zzbcg(zzbcf.zzc.zzh(th.getMessage()).zzg(th), null));
            return n.f10928a;
        }
    }
}
