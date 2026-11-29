package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbtt extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzbtp zzb;
    final /* synthetic */ zzavr zzc;
    final /* synthetic */ zzbuf zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbtt(zzbtp zzbtpVar, zzavr zzavrVar, zzbuf zzbufVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzbtpVar;
        this.zzc = zzavrVar;
        this.zzd = zzbufVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzbtt(this.zzb, this.zzc, this.zzd, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbtt) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (this.zza != 0) {
                d.b(obj);
            } else {
                d.b(obj);
                zzbtp zzbtpVar = this.zzb;
                zzavr zzavrVar = this.zzc;
                zzbuf zzbufVar = this.zzd;
                this.zza = 1;
                if (zzbtpVar.zza(zzavrVar, zzbufVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            this.zzc.zzb();
            return n.f10928a;
        } catch (Exception e3) {
            this.zzc.zza("Collection of requests completed exceptionally", e3);
            throw e3;
        }
    }
}
