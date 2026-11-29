package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class zzbuo extends ContinuationImpl {
    /* synthetic */ Object zza;
    int zzb;
    Object zzc;
    final /* synthetic */ zzbup zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbuo(zzbup zzbupVar, c cVar) {
        super(cVar);
        this.zzd = zzbupVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.zza = obj;
        this.zzb |= Integer.MIN_VALUE;
        return this.zzd.emit(null, this);
    }
}
