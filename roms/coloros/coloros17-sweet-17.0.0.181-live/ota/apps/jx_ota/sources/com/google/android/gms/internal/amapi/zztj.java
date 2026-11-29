package com.google.android.gms.internal.amapi;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.i;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public class zztj extends zzbtm {
    /* JADX WARN: Multi-variable type inference failed */
    public zztj() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Object zza(zztx zztxVar, c cVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzavh
    public final zzbbq zzb() {
        zzbbo zzbboVarZza = zzbbq.zza(zzth.zzb());
        i iVarZzg = zzg();
        zzazz zzazzVarZza = zzth.zza();
        j.f(zzazzVarZza, "getDpcMigrationAttemptChangedMethod(...)");
        zzbboVarZza.zza(zzbur.zza(iVarZzg, zzazzVarZza, new zzti(this)));
        zzbbq zzbbqVarZzb = zzbboVarZza.zzb();
        j.f(zzbbqVarZzb, "build(...)");
        return zzbbqVarZzb;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zztj(i iVar, int i9, f fVar) {
        EmptyCoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        j.g(coroutineContext, "coroutineContext");
        super(coroutineContext);
    }
}
