package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateAppliedWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaau extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateAppliedWithOverrideRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaau(zzabm zzabmVar, ReportSystemUpdateAppliedWithOverrideRequest reportSystemUpdateAppliedWithOverrideRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateAppliedWithOverrideRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaau(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaau) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateAppliedWithOverrideRequest reportSystemUpdateAppliedWithOverrideRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzagn builder = zzagp.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateAppliedWithOverrideRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            SystemUpdate.SystemUpdateState.OverrideReason reason = reportSystemUpdateAppliedWithOverrideRequest.getReason();
            j.f(reason, "getReason(...)");
            zzafx value = zzabm.zze(zzabmVar, reason);
            j.g(value, "value");
            builder.zzb(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzg((zzagp) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzags zzagsVar = (zzags) obj;
        j.g(zzagsVar, "<this>");
        Object objConvert = zzabu.zza.reverse().convert(zzagsVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateAppliedWithOverrideResponse reportSystemUpdateAppliedWithOverrideResponseBuild = ReportSystemUpdateAppliedWithOverrideResponse.builder().build();
        j.f(reportSystemUpdateAppliedWithOverrideResponseBuild, "convertReportSystemUpdat…WithOverrideResponse(...)");
        return reportSystemUpdateAppliedWithOverrideResponseBuild;
    }
}
