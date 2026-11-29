package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedResponse;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaas extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateAppliedRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaas(zzabm zzabmVar, ReportSystemUpdateAppliedRequest reportSystemUpdateAppliedRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateAppliedRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaas(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaas) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateAppliedRequest reportSystemUpdateAppliedRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzagh builder = zzagj.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateAppliedRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzf((zzagj) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzagm zzagmVar = (zzagm) obj;
        j.g(zzagmVar, "<this>");
        Object objConvert = zzabt.zza.reverse().convert(zzagmVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateAppliedResponse reportSystemUpdateAppliedResponseBuild = ReportSystemUpdateAppliedResponse.builder().build();
        j.f(reportSystemUpdateAppliedResponseBuild, "convertReportSystemUpdateAppliedResponse(...)");
        return reportSystemUpdateAppliedResponseBuild;
    }
}
