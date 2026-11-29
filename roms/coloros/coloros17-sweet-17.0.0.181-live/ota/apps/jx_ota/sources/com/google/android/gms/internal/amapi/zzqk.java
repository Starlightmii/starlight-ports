package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzqk extends zzbtn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqk(zzavn channel, zzavm callOptions) {
        super(channel, callOptions);
        j.g(channel, "channel");
        j.g(callOptions, "callOptions");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zza(zzqz zzqzVar, zzazu zzazuVar, c cVar) {
        zzqj zzqjVar;
        if (cVar instanceof zzqj) {
            zzqjVar = (zzqj) cVar;
            int i9 = zzqjVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzqjVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzqjVar = new zzqj(this, cVar);
            }
        } else {
            zzqjVar = new zzqj(this, cVar);
        }
        zzqj zzqjVar2 = zzqjVar;
        Object objZza = zzqjVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzqjVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZza = zzqi.zza();
            j.f(zzazzVarZza, "getGetDeviceMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzqjVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZza, zzqzVar, zzavmVarZzo, zzazuVar, zzqjVar2);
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
