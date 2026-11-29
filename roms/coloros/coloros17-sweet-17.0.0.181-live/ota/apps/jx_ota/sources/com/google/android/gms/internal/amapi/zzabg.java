package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest;
import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzabg extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateDownloadingWithOverrideRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzabg(zzabm zzabmVar, ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateDownloadingWithOverrideRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzabg(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzabg) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzahx builder = zzahz.zza();
            j.g(builder, "builder");
            String name = reportSystemUpdateDownloadingWithOverrideRequest.getName();
            j.f(name, "getName(...)");
            builder.zza(name);
            SystemUpdate.SystemUpdateState.OverrideReason reason = reportSystemUpdateDownloadingWithOverrideRequest.getReason();
            j.f(reason, "getReason(...)");
            zzafx value = zzabm.zze(zzabmVar, reason);
            j.g(value, "value");
            builder.zzb(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzm((zzahz) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        zzaic zzaicVar = (zzaic) obj;
        j.g(zzaicVar, "<this>");
        Object objConvert = zzaca.zza.reverse().convert(zzaicVar);
        if (objConvert == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        ReportSystemUpdateDownloadingWithOverrideResponse reportSystemUpdateDownloadingWithOverrideResponseBuild = ReportSystemUpdateDownloadingWithOverrideResponse.builder().build();
        j.f(reportSystemUpdateDownloadingWithOverrideResponseBuild, "convertReportSystemUpdat…WithOverrideResponse(...)");
        return reportSystemUpdateDownloadingWithOverrideResponseBuild;
    }
}
