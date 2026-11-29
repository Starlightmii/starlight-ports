package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.GetSystemUpdateRequest;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdateView;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaam extends SuspendLambda implements b {
    Object zza;
    int zzb;
    final /* synthetic */ zzabm zzc;
    final /* synthetic */ GetSystemUpdateRequest zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaam(zzabm zzabmVar, GetSystemUpdateRequest getSystemUpdateRequest, c cVar) {
        super(1, cVar);
        this.zzc = zzabmVar;
        this.zzd = getSystemUpdateRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaam(this.zzc, this.zzd, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaam) create((c) obj)).invokeSuspend(n.f10928a);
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
            GetSystemUpdateRequest getSystemUpdateRequest = this.zzd;
            zzaeq zzaeqVar = zzabmVar2.zzd;
            zzaex builder = zzaez.zza();
            j.g(builder, "builder");
            String name = getSystemUpdateRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            zzair zzairVarZza = zzaiq.zza(zzaip.zza());
            SystemUpdateView view = getSystemUpdateRequest.getView();
            j.f(view, "getView(...)");
            zzairVarZza.zzb(zzabm.zzc(zzabmVar2, view));
            zzaip value = zzairVarZza.zza();
            j.g(value, "value");
            builder.zzb(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = zzabmVar2;
            this.zzb = 1;
            Object objZzb = zzaeqVar.zzb((zzaez) zzarmVarZzA, new zzazu(), this);
            if (objZzb == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objZzb;
            zzabmVar = zzabmVar2;
        }
        return zzabm.zza(zzabmVar, (zzaik) obj);
    }
}
