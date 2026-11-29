package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ReportSystemUpdateDownloadedRequest;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzabb extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ReportSystemUpdateDownloadedRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzabb(zzabm zzabmVar, ReportSystemUpdateDownloadedRequest reportSystemUpdateDownloadedRequest, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzabmVar;
        this.zzc = reportSystemUpdateDownloadedRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzabb(this.zzb, this.zzc, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzabb) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ReportSystemUpdateDownloadedRequest reportSystemUpdateDownloadedRequest = this.zzc;
            this.zza = 1;
            obj = zzabmVar.reportSystemUpdateDownloaded(reportSystemUpdateDownloadedRequest, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return obj;
    }
}
