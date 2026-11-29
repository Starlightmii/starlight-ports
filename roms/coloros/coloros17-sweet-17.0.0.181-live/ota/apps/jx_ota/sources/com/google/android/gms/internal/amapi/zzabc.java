package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzabc extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateDownloadedWithOverrideRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzabc(zzabm zzabmVar, ReportSystemUpdateDownloadedWithOverrideRequest reportSystemUpdateDownloadedWithOverrideRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateDownloadedWithOverrideRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzabc(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzabc) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateDownloadedWithOverrideRequest reportSystemUpdateDownloadedWithOverrideRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzahl builder = zzahn.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateDownloadedWithOverrideRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            SystemUpdate.SystemUpdateState.OverrideReason reason = reportSystemUpdateDownloadedWithOverrideRequest.getReason();
            j.f(reason, "getReason(...)");
            zzafx value = zzabm.zze(zzabmVar, reason);
            j.g(value, "value");
            builder.zzb(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzk((zzahn) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzahq zzahqVar = (zzahq) obj;
        j.g(zzahqVar, "<this>");
        Object objConvert = zzaby.zza.reverse().convert(zzahqVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateDownloadedWithOverrideResponse reportSystemUpdateDownloadedWithOverrideResponseBuild = ReportSystemUpdateDownloadedWithOverrideResponse.builder().build();
        j.f(reportSystemUpdateDownloadedWithOverrideResponseBuild, "convertReportSystemUpdat…WithOverrideResponse(...)");
        return reportSystemUpdateDownloadedWithOverrideResponseBuild;
    }
}
