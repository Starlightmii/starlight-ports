package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.CreateSystemUpdateRequest;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaah extends SuspendLambda implements b {
    Object zza;
    int zzb;
    final /* synthetic */ zzabm zzc;
    final /* synthetic */ CreateSystemUpdateRequest zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaah(zzabm zzabmVar, CreateSystemUpdateRequest createSystemUpdateRequest, c cVar) {
        super(1, cVar);
        this.zzc = zzabmVar;
        this.zzd = createSystemUpdateRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaah(this.zzc, this.zzd, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaah) create((c) obj)).invokeSuspend(n.f10928a);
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
            CreateSystemUpdateRequest createSystemUpdateRequest = this.zzd;
            zzaeq zzaeqVar = zzabmVar2.zzd;
            zzaer builder = zzaet.zza();
            j.g(builder, "builder");
            SystemUpdate systemUpdate = createSystemUpdateRequest.getSystemUpdate();
            j.f(systemUpdate, "getSystemUpdate(...)");
            zzaim zzaimVarZza = zzail.zza(zzaik.zzb());
            zzadt zzadtVarZzd = zzacd.zzd(systemUpdate);
            j.f(zzadtVarZzd, "convertSystemUpdate(...)");
            zzaimVarZza.zzb(zzadtVarZzd);
            zzaik value = zzaimVarZza.zza();
            j.g(value, "value");
            builder.zza(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = zzabmVar2;
            this.zzb = 1;
            Object objZza = zzaeqVar.zza((zzaet) zzarmVarZzA, new zzazu(), this);
            if (objZza == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objZza;
            zzabmVar = zzabmVar2;
        }
        return zzabm.zza(zzabmVar, (zzaik) obj);
    }
}
