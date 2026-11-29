package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAbortedResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaaq extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateAbortedRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaaq(zzabm zzabmVar, ReportSystemUpdateAbortedRequest reportSystemUpdateAbortedRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateAbortedRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaaq(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaaq) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateAbortedRequest reportSystemUpdateAbortedRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzagb builder = zzagd.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateAbortedRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            SystemUpdate.SystemUpdateState.AbortReason reason = reportSystemUpdateAbortedRequest.getReason();
            j.f(reason, "getReason(...)");
            zzady builder2 = zzaea.zza();
            j.g(builder2, "builder");
            zzadm zzadmVarZza = zzacd.zza(reason);
            j.f(zzadmVarZza, "convertSystemUpdateSyste…dateStateAbortReason(...)");
            builder2.zza(zzadmVarZza);
            zzarm zzarmVarZzA = builder2.zzA();
            j.f(zzarmVarZzA, "build(...)");
            builder.zzb((zzaea) zzarmVarZzA);
            zzarm zzarmVarZzA2 = builder.zzA();
            j.f(zzarmVarZzA2, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zze((zzagd) zzarmVarZzA2, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzagg zzaggVar = (zzagg) obj;
        j.g(zzaggVar, "<this>");
        Object objConvert = zzabs.zza.reverse().convert(zzaggVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateAbortedResponse reportSystemUpdateAbortedResponseBuild = ReportSystemUpdateAbortedResponse.builder().build();
        j.f(reportSystemUpdateAbortedResponseBuild, "convertReportSystemUpdateAbortedResponse(...)");
        return reportSystemUpdateAbortedResponseBuild;
    }
}
