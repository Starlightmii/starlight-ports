package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class zzwd extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;
    final /* synthetic */ zzwe zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzwd(zzwe zzweVar, c cVar) {
        super(cVar);
        this.zzc = zzweVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        return this.zzc.emit(null, this);
    }
}
