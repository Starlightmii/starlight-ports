package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.n;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes.dex */
final class zzbua implements g {
    final /* synthetic */ Ref$BooleanRef zza;
    final /* synthetic */ g zzb;
    final /* synthetic */ String zzc = "request";
    final /* synthetic */ Object zzd;

    public zzbua(Ref$BooleanRef ref$BooleanRef, g gVar, String str, Object obj) {
        this.zza = ref$BooleanRef;
        this.zzb = gVar;
        this.zzd = obj;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, c cVar) throws zzbcg {
        Ref$BooleanRef ref$BooleanRef = this.zza;
        if (!ref$BooleanRef.element) {
            ref$BooleanRef.element = true;
            Object objEmit = this.zzb.emit(obj, cVar);
            return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : n.f10928a;
        }
        String str = this.zzc;
        Object obj2 = this.zzd;
        throw new zzbcg(zzbcf.zzi.zzh("Expected one " + str + " for " + obj2 + " but received two"), null);
    }
}
