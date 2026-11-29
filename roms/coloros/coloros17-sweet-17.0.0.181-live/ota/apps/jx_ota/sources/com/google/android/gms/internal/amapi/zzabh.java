package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadingWithOverrideRequest;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzabh extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateDownloadingWithOverrideRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzabh(zzabm zzabmVar, ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateDownloadingWithOverrideRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzabh(this.zzb, this.zzc, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzabh) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateDownloadingWithOverrideRequest reportSystemUpdateDownloadingWithOverrideRequest = this.zzc;
            this.zza = 1;
            obj = zzabmVar.reportSystemUpdateDownloadingWithOverride(reportSystemUpdateDownloadingWithOverrideRequest, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
