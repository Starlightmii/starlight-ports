package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzvs extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzyt zzb;
    final /* synthetic */ zzaji zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvs(zzyt zzytVar, zzaji zzajiVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzytVar;
        this.zzc = zzajiVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzvs(this.zzb, this.zzc, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzvs) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzyt zzytVar = this.zzb;
            zzaji zzajiVar = this.zzc;
            zzze builder = zzzf.zza();
            j.g(builder, "builder");
            zzavb value = zzajiVar.zzb();
            j.g(value, "value");
            builder.zzb(value);
            zzzc builder2 = zzzd.zza();
            j.g(builder2, "builder");
            zzarm zzarmVarZzA = builder2.zzA();
            j.f(zzarmVarZzA, "build(...)");
            builder.zza((zzzd) zzarmVarZzA);
            zzarm zzarmVarZzA2 = builder.zzA();
            j.f(zzarmVarZzA2, "build(...)");
            this.zza = 1;
            obj = zzytVar.zza((zzzf) zzarmVarZzA2, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return n.f10928a;
    }
}
