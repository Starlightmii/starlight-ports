package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedResponse;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaba extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateDownloadedRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaba(zzabm zzabmVar, ReportSystemUpdateDownloadedRequest reportSystemUpdateDownloadedRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateDownloadedRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaba(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaba) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateDownloadedRequest reportSystemUpdateDownloadedRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzahf builder = zzahh.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateDownloadedRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzj((zzahh) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzahk zzahkVar = (zzahk) obj;
        j.g(zzahkVar, "<this>");
        Object objConvert = zzabx.zza.reverse().convert(zzahkVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateDownloadedResponse reportSystemUpdateDownloadedResponseBuild = ReportSystemUpdateDownloadedResponse.builder().build();
        j.f(reportSystemUpdateDownloadedResponseBuild, "convertReportSystemUpdateDownloadedResponse(...)");
        return reportSystemUpdateDownloadedResponseBuild;
    }
}
