package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
final class zzgt extends ContinuationImpl {
    Object zza;
    Object zzb;
    int zzc;
    /* synthetic */ Object zzd;
    final /* synthetic */ zzgv zze;
    int zzf;
    zzaje zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgt(zzgv zzgvVar, c cVar) {
        super(cVar);
        this.zze = zzgvVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zzd = obj;
        this.zzf |= Integer.MIN_VALUE;
        return this.zze.zzd(null, null, this);
    }
}
