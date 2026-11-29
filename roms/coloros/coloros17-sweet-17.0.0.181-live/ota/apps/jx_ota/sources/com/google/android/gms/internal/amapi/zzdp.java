package com.google.android.gms.internal.amapi;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.i;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public class zzdp extends zzbtm {
    /* JADX WARN: Multi-variable type inference failed */
    public zzdp() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Object zza(zzeh zzehVar, c cVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzavh
    public final zzbbq zzb() {
        zzbbo zzbboVarZza = zzbbq.zza(zzdn.zzb());
        i iVarZzg = zzg();
        zzazz zzazzVarZza = zzdn.zza();
        j.f(zzazzVarZza, "getAccountSetupChangedMethod(...)");
        zzbboVarZza.zza(zzbur.zza(iVarZzg, zzazzVarZza, new zzdo(this)));
        zzbbq zzbbqVarZzb = zzbboVarZza.zzb();
        j.f(zzbbqVarZzb, "build(...)");
        return zzbbqVarZzb;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zzdp(i iVar, int i9, f fVar) {
        EmptyCoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        j.g(coroutineContext, "coroutineContext");
        super(coroutineContext);
    }
}
