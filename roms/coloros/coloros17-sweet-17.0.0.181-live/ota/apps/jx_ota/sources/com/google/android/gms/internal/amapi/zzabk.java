package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.UpdateControlState;
import com.google.android.managementapi.oemsystemupdate.model.UpdateUpdateControlStateRequest;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzabk extends SuspendLambda implements b {
    Object zza;
    int zzb;
    final /* synthetic */ zzabm zzc;
    final /* synthetic */ UpdateUpdateControlStateRequest zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzabk(zzabm zzabmVar, UpdateUpdateControlStateRequest updateUpdateControlStateRequest, c cVar) {
        super(1, cVar);
        this.zzc = zzabmVar;
        this.zzd = updateUpdateControlStateRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzabk(this.zzc, this.zzd, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzabk) create((c) obj)).invokeSuspend(n.f10928a);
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
            UpdateUpdateControlStateRequest updateUpdateControlStateRequest = this.zzd;
            zzaeq zzaeqVar = zzabmVar2.zzd;
            zzaix builder = zzaiz.zza();
            j.g(builder, "builder");
            UpdateControlState updateControlState = updateUpdateControlStateRequest.getUpdateControlState();
            j.f(updateControlState, "getUpdateControlState(...)");
            zzaiw zzaiwVarZza = zzaiv.zza(zzaiu.zzb());
            zzadw zzadwVarZze = zzacd.zze(updateControlState);
            j.f(zzadwVarZze, "convertUpdateControlState(...)");
            zzaiwVarZza.zzb(zzadwVarZze);
            zzaiu value = zzaiwVarZza.zza();
            j.g(value, "value");
            builder.zza(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = zzabmVar2;
            this.zzb = 1;
            Object objZzn = zzaeqVar.zzn((zzaiz) zzarmVarZzA, new zzazu(), this);
            if (objZzn == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objZzn;
            zzabmVar = zzabmVar2;
        }
        return zzabm.zzb(zzabmVar, (zzaiu) obj);
    }
}
