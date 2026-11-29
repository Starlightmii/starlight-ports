package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadPreventedResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaay extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateDownloadPreventedRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaay(zzabm zzabmVar, ReportSystemUpdateDownloadPreventedRequest reportSystemUpdateDownloadPreventedRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateDownloadPreventedRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaay(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaay) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateDownloadPreventedRequest reportSystemUpdateDownloadPreventedRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzagz builder = zzahb.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateDownloadPreventedRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            SystemUpdate.SystemUpdateState.PreventionReason reason = reportSystemUpdateDownloadPreventedRequest.getReason();
            j.f(reason, "getReason(...)");
            zzaga value = zzabm.zzf(zzabmVar, reason);
            j.g(value, "value");
            builder.zzb(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzi((zzahb) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzahe zzaheVar = (zzahe) obj;
        j.g(zzaheVar, "<this>");
        Object objConvert = zzabw.zza.reverse().convert(zzaheVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateDownloadPreventedResponse reportSystemUpdateDownloadPreventedResponseBuild = ReportSystemUpdateDownloadPreventedResponse.builder().build();
        j.f(reportSystemUpdateDownloadPreventedResponseBuild, "convertReportSystemUpdat…oadPreventedResponse(...)");
        return reportSystemUpdateDownloadPreventedResponseBuild;
    }
}
