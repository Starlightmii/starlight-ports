package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
final class zzvo extends ContinuationImpl {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzvy zzc;
    int zzd;
    zzaje zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvo(zzvy zzvyVar, c cVar) {
        super(cVar);
        this.zzc = zzvyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        return this.zzc.zzm(null, null, null, this);
    }
}
