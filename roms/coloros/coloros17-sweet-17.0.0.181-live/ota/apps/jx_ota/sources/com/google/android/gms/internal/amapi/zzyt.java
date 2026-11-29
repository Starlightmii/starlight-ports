package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzyt extends zzbtn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzyt(zzavn channel, zzavm callOptions) {
        super(channel, callOptions);
        j.g(channel, "channel");
        j.g(callOptions, "callOptions");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zza(zzzf zzzfVar, zzazu zzazuVar, c cVar) {
        zzys zzysVar;
        if (cVar instanceof zzys) {
            zzysVar = (zzys) cVar;
            int i9 = zzysVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzysVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzysVar = new zzys(this, cVar);
            }
        } else {
            zzysVar = new zzys(this, cVar);
        }
        zzys zzysVar2 = zzysVar;
        Object objZza = zzysVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzysVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzb = zzyo.zzb();
            j.f(zzazzVarZzb, "getOnEnvironmentEventMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzysVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzb, zzzfVar, zzavmVarZzo, zzazuVar, zzysVar2);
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
