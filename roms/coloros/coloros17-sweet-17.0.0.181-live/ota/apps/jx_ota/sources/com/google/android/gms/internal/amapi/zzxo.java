package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
final class zzxo extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzxz zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzxo(zzxz zzxzVar, c cVar) {
        super(cVar);
        this.zzb = zzxzVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        return this.zzb.zzi(this);
    }
}
