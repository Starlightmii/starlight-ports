package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
final class zzaan extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzabm zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaan(zzabm zzabmVar, c cVar) {
        super(cVar);
        this.zzb = zzabmVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.listSystemUpdates(null, this);
    }
}
