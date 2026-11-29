package com.google.android.gms.internal.amapi;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.i;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public class zzyr extends zzbtm {
    /* JADX WARN: Multi-variable type inference failed */
    public zzyr() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Object zza(zzzf zzzfVar, c cVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzavh
    public final zzbbq zzb() {
        zzbbo zzbboVarZza = zzbbq.zza(zzyo.zzc());
        i iVarZzg = zzg();
        zzazz zzazzVarZza = zzyo.zza();
        j.f(zzazzVarZza, "getEnvironmentUpdatedMethod(...)");
        zzbboVarZza.zza(zzbur.zza(iVarZzg, zzazzVarZza, new zzyp(this)));
        i iVarZzg2 = zzg();
        zzazz zzazzVarZzb = zzyo.zzb();
        j.f(zzazzVarZzb, "getOnEnvironmentEventMethod(...)");
        zzbboVarZza.zza(zzbur.zza(iVarZzg2, zzazzVarZzb, new zzyq(this)));
        zzbbq zzbbqVarZzb = zzbboVarZza.zzb();
        j.f(zzbbqVarZzb, "build(...)");
        return zzbbqVarZzb;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zzyr(i iVar, int i9, f fVar) {
        EmptyCoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        j.g(coroutineContext, "coroutineContext");
        super(coroutineContext);
    }
}
