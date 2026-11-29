package com.google.android.gms.internal.amapi;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.i;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public class zzaih extends zzbtm {
    /* JADX WARN: Multi-variable type inference failed */
    public zzaih() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public Object zza(zzaew zzaewVar, c cVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.amapi.zzavh
    public final zzbbq zzb() {
        zzbbo zzbboVarZza = zzbbq.zza(zzaid.zzd());
        i iVarZzg = zzg();
        zzazz zzazzVarZzc = zzaid.zzc();
        j.f(zzazzVarZzc, "getNotifySystemUpdatesChangedMethod(...)");
        zzbboVarZza.zza(zzbur.zza(iVarZzg, zzazzVarZzc, new zzaie(this)));
        i iVarZzg2 = zzg();
        zzazz zzazzVarZzb = zzaid.zzb();
        j.f(zzazzVarZzb, "getListPendingSystemUpdatesMethod(...)");
        zzbboVarZza.zza(zzbur.zza(iVarZzg2, zzazzVarZzb, new zzaif(this)));
        i iVarZzg3 = zzg();
        zzazz zzazzVarZza = zzaid.zza();
        j.f(zzazzVarZza, "getGetUpdateControlStateMethod(...)");
        zzbboVarZza.zza(zzbur.zza(iVarZzg3, zzazzVarZza, new zzaig(this)));
        zzbbq zzbbqVarZzb = zzbboVarZza.zzb();
        j.f(zzbbqVarZzb, "build(...)");
        return zzbbqVarZzb;
    }

    public Object zzc(zzaff zzaffVar, c cVar) {
        throw null;
    }

    public Object zzd(zzafr zzafrVar, c cVar) {
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zzaih(i iVar, int i9, f fVar) {
        EmptyCoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        j.g(coroutineContext, "coroutineContext");
        super(coroutineContext);
    }
}
