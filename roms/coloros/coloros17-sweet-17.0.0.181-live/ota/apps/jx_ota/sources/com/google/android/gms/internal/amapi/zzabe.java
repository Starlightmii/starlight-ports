package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingResponse;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzabe extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateDownloadingRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzabe(zzabm zzabmVar, ReportSystemUpdateDownloadingRequest reportSystemUpdateDownloadingRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateDownloadingRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzabe(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzabe) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateDownloadingRequest reportSystemUpdateDownloadingRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzahr builder = zzaht.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateDownloadingRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzl((zzaht) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzahw zzahwVar = (zzahw) obj;
        j.g(zzahwVar, "<this>");
        Object objConvert = zzabz.zza.reverse().convert(zzahwVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateDownloadingResponse reportSystemUpdateDownloadingResponseBuild = ReportSystemUpdateDownloadingResponse.builder().build();
        j.f(reportSystemUpdateDownloadingResponseBuild, "convertReportSystemUpdateDownloadingResponse(...)");
        return reportSystemUpdateDownloadingResponseBuild;
    }
}
