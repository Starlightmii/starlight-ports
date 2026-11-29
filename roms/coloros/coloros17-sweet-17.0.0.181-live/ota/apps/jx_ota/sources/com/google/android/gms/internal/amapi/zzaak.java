package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaak extends SuspendLambda implements b {
    Object zza;
    int zzb;
    final /* synthetic */ zzabm zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaak(zzabm zzabmVar, c cVar) {
        super(1, cVar);
        this.zzc = zzabmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaak(this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaak) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzabm zzabmVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.zzb != 0) {
            zzabmVar = (zzabm) this.zza;
            d.b(obj);
        } else {
            d.b(obj);
            zzabm zzabmVar2 = this.zzc;
            zzaeq zzaeqVar = zzabmVar2.zzd;
            zzafa builder = zzafc.zza();
            j.g(builder, "builder");
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = zzabmVar2;
            this.zzb = 1;
            Object objZzc = zzaeqVar.zzc((zzafc) zzarmVarZzA, new zzazu(), this);
            if (objZzc == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objZzc;
            zzabmVar = zzabmVar2;
        }
        return zzabm.zzb(zzabmVar, (zzaiu) obj);
    }
}
