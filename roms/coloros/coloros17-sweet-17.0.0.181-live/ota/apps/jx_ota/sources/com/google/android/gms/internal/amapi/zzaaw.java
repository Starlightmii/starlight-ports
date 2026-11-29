package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateApplyPreventedResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaaw extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateApplyPreventedRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaaw(zzabm zzabmVar, ReportSystemUpdateApplyPreventedRequest reportSystemUpdateApplyPreventedRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateApplyPreventedRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaaw(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaaw) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateApplyPreventedRequest reportSystemUpdateApplyPreventedRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzagt builder = zzagv.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateApplyPreventedRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            SystemUpdate.SystemUpdateState.PreventionReason reason = reportSystemUpdateApplyPreventedRequest.getReason();
            j.f(reason, "getReason(...)");
            zzaga value = zzabm.zzf(zzabmVar, reason);
            j.g(value, "value");
            builder.zzb(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzh((zzagv) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzagy zzagyVar = (zzagy) obj;
        j.g(zzagyVar, "<this>");
        Object objConvert = zzabv.zza.reverse().convert(zzagyVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateApplyPreventedResponse reportSystemUpdateApplyPreventedResponseBuild = ReportSystemUpdateApplyPreventedResponse.builder().build();
        j.f(reportSystemUpdateApplyPreventedResponseBuild, "convertReportSystemUpdat…plyPreventedResponse(...)");
        return reportSystemUpdateApplyPreventedResponseBuild;
    }
}
