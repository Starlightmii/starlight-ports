package com.google.android.gms.internal.amapi;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.i;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public class zzgj extends zzbtm {
    /* JADX WARN: Multi-variable type inference failed */
    public zzgj() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Object zza(zzgl zzglVar, c cVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzavh
    public final zzbbq zzb() {
        zzbbo zzbboVarZza = zzbbq.zza(zzgh.zzb());
        i iVarZzg = zzg();
        zzazz zzazzVarZza = zzgh.zza();
        j.f(zzazzVarZza, "getAppRolesSetMethod(...)");
        zzbboVarZza.zza(zzbur.zza(iVarZzg, zzazzVarZza, new zzgi(this)));
        zzbbq zzbbqVarZzb = zzbboVarZza.zzb();
        j.f(zzbbqVarZzb, "build(...)");
        return zzbbqVarZzb;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zzgj(i iVar, int i9, f fVar) {
        EmptyCoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        j.g(coroutineContext, "coroutineContext");
        super(coroutineContext);
    }
}
