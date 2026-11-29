package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
final class zzvq extends ContinuationImpl {
    Object zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzvy zzd;
    int zze;
    zzaje zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzvq(zzvy zzvyVar, c cVar) {
        super(cVar);
        this.zzd = zzvyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        return this.zzd.zzo(null, null, null, null, this);
    }
}
