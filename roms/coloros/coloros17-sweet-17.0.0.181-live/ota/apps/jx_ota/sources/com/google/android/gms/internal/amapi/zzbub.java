package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.n;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbub extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ f zzb;
    final /* synthetic */ String zzc = "request";
    final /* synthetic */ Object zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbub(f fVar, String str, Object obj, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = fVar;
        this.zzd = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        zzbub zzbubVar = new zzbub(this.zzb, this.zzc, this.zzd, cVar);
        zzbubVar.zze = obj;
        return zzbubVar;
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbub) create((g) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzbcg {
        Ref$BooleanRef ref$BooleanRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.zza != 0) {
            ref$BooleanRef = (Ref$BooleanRef) this.zze;
            d.b(obj);
        } else {
            d.b(obj);
            g gVar = (g) this.zze;
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            f fVar = this.zzb;
            zzbua zzbuaVar = new zzbua(ref$BooleanRef2, gVar, this.zzc, this.zzd);
            this.zze = ref$BooleanRef2;
            this.zza = 1;
            if (fVar.collect(zzbuaVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$BooleanRef = ref$BooleanRef2;
        }
        if (ref$BooleanRef.element) {
            return n.f10928a;
        }
        String str = this.zzc;
        Object obj2 = this.zzd;
        throw new zzbcg(zzbcf.zzi.zzh("Expected one " + str + " for " + obj2 + " but received none"), null);
    }
}
