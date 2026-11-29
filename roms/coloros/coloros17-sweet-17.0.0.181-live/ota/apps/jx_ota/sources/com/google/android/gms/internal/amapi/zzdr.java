package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzdr extends zzbtn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdr(zzavn channel, zzavm callOptions) {
        super(channel, callOptions);
        j.g(channel, "channel");
        j.g(callOptions, "callOptions");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zza(zzeh zzehVar, zzazu zzazuVar, c cVar) {
        zzdq zzdqVar;
        if (cVar instanceof zzdq) {
            zzdqVar = (zzdq) cVar;
            int i9 = zzdqVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzdqVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzdqVar = new zzdq(this, cVar);
            }
        } else {
            zzdqVar = new zzdq(this, cVar);
        }
        zzdq zzdqVar2 = zzdqVar;
        Object objZza = zzdqVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzdqVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZza = zzdn.zza();
            j.f(zzazzVarZza, "getAccountSetupChangedMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzdqVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZza, zzehVar, zzavmVarZzo, zzazuVar, zzdqVar2);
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
