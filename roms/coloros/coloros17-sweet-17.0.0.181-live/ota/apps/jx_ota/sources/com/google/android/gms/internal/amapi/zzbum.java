package com.google.android.gms.internal.amapi;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.sync.e;

/* JADX INFO: loaded from: classes.dex */
final class zzbum implements g {
    final /* synthetic */ AtomicBoolean zza;
    final /* synthetic */ a zzb;
    final /* synthetic */ zzbuf zzc;
    final /* synthetic */ zzbbj zzd;

    public zzbum(AtomicBoolean atomicBoolean, a aVar, zzbuf zzbufVar, zzbbj zzbbjVar) {
        this.zza = atomicBoolean;
        this.zzb = aVar;
        this.zzc = zzbufVar;
        this.zzd = zzbbjVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009f A[PHI: r8
      0x009f: PHI (r8v5 java.lang.Object) = (r8v2 java.lang.Object), (r8v12 java.lang.Object) binds: [B:30:0x009d, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, c cVar) {
        zzbul zzbulVar;
        Object obj2;
        zzbbj zzbbjVar;
        a aVar;
        zzbuf zzbufVar;
        zzbbj zzbbjVar2;
        e eVar;
        Object obj3;
        a aVar2;
        if (cVar instanceof zzbul) {
            zzbulVar = (zzbul) cVar;
            int i9 = zzbulVar.zzf;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzbulVar.zzf = i9 - Integer.MIN_VALUE;
            } else {
                zzbulVar = new zzbul(this, cVar);
            }
        } else {
            zzbulVar = new zzbul(this, cVar);
        }
        Object obj4 = zzbulVar.zzd;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzbulVar.zzf;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    zzbbjVar = (zzbbj) zzbulVar.zzc;
                    aVar = (a) zzbulVar.zzb;
                    obj2 = zzbulVar.zza;
                    d.b(obj4);
                } else {
                    if (i10 == 2) {
                        obj = zzbulVar.zza;
                        d.b(obj4);
                        a aVar3 = this.zzb;
                        zzbbjVar2 = this.zzd;
                        zzbulVar.zza = obj;
                        zzbulVar.zzb = aVar3;
                        zzbulVar.zzc = zzbbjVar2;
                        zzbulVar.zzf = 3;
                        eVar = (e) aVar3;
                        if (eVar.c(zzbulVar) != coroutineSingletons) {
                            obj3 = obj;
                            aVar2 = eVar;
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    zzbbjVar2 = (zzbbj) zzbulVar.zzc;
                    aVar2 = (a) zzbulVar.zzb;
                    obj3 = zzbulVar.zza;
                    d.b(obj4);
                }
                try {
                    zzbbjVar2.zzf(obj3);
                    return n.f10928a;
                } finally {
                    ((e) aVar2).d(null);
                }
            }
            d.b(obj4);
            if (this.zza.compareAndSet(false, true)) {
                a aVar4 = this.zzb;
                zzbbj zzbbjVar3 = this.zzd;
                zzbulVar.zza = obj;
                zzbulVar.zzb = aVar4;
                zzbulVar.zzc = zzbbjVar3;
                zzbulVar.zzf = 1;
                e eVar2 = (e) aVar4;
                if (eVar2.c(zzbulVar) != coroutineSingletons) {
                    obj2 = obj;
                    zzbbjVar = zzbbjVar3;
                    aVar = eVar2;
                }
            } else {
                zzbufVar = this.zzc;
                zzbulVar.zza = obj;
                zzbulVar.zzb = null;
                zzbulVar.zzc = null;
                zzbulVar.zzf = 2;
                if (zzbufVar.zza(zzbulVar) != coroutineSingletons) {
                    a aVar5 = this.zzb;
                    zzbbjVar2 = this.zzd;
                    zzbulVar.zza = obj;
                    zzbulVar.zzb = aVar5;
                    zzbulVar.zzc = zzbbjVar2;
                    zzbulVar.zzf = 3;
                    eVar = (e) aVar5;
                    if (eVar.c(zzbulVar) != coroutineSingletons) {
                        obj3 = obj;
                        aVar2 = eVar;
                        zzbbjVar2.zzf(obj3);
                        return n.f10928a;
                    }
                }
            }
            return coroutineSingletons;
            zzbbjVar.zze(new zzazu());
            ((e) aVar).d(null);
            obj = obj2;
            zzbufVar = this.zzc;
            zzbulVar.zza = obj;
            zzbulVar.zzb = null;
            zzbulVar.zzc = null;
            zzbulVar.zzf = 2;
            if (zzbufVar.zza(zzbulVar) != coroutineSingletons) {
                a aVar6 = this.zzb;
                zzbbjVar2 = this.zzd;
                zzbulVar.zza = obj;
                zzbulVar.zzb = aVar6;
                zzbulVar.zzc = zzbbjVar2;
                zzbulVar.zzf = 3;
                eVar = (e) aVar6;
                if (eVar.c(zzbulVar) != coroutineSingletons) {
                    obj3 = obj;
                    aVar2 = eVar;
                    zzbbjVar2.zzf(obj3);
                    return n.f10928a;
                }
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            ((e) aVar).d(null);
            throw th;
        }
    }
}
