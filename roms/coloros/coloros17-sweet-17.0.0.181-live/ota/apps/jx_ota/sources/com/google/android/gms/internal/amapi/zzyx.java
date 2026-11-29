package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzyx extends zzbtn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzyx(zzavn channel, zzavm callOptions) {
        super(channel, callOptions);
        j.g(channel, "channel");
        j.g(callOptions, "callOptions");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zza(zzzn zzznVar, zzazu zzazuVar, c cVar) {
        zzyv zzyvVar;
        if (cVar instanceof zzyv) {
            zzyvVar = (zzyv) cVar;
            int i9 = zzyvVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzyvVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzyvVar = new zzyv(this, cVar);
            }
        } else {
            zzyvVar = new zzyv(this, cVar);
        }
        zzyv zzyvVar2 = zzyvVar;
        Object objZza = zzyvVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzyvVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZza = zzyu.zza();
            j.f(zzazzVarZza, "getGetEnvironmentMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzyvVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZza, zzznVar, zzavmVarZzo, zzazuVar, zzyvVar2);
            if (objZza == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.b(objZza);
        }
        j.f(objZza, "unaryRpc(...)");
        return objZza;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zzb(zzzp zzzpVar, zzazu zzazuVar, c cVar) {
        zzyw zzywVar;
        if (cVar instanceof zzyw) {
            zzywVar = (zzyw) cVar;
            int i9 = zzywVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzywVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzywVar = new zzyw(this, cVar);
            }
        } else {
            zzywVar = new zzyw(this, cVar);
        }
        zzyw zzywVar2 = zzywVar;
        Object objZza = zzywVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzywVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzb = zzyu.zzb();
            j.f(zzazzVarZzb, "getPrepareEnvironmentMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzywVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzb, zzzpVar, zzavmVarZzo, zzazuVar, zzywVar2);
            if (objZza == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.b(objZza);
        }
        j.f(objZza, "unaryRpc(...)");
        return objZza;
    }
}
