package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzto extends zzbtn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzto(zzavn channel, zzavm callOptions) {
        super(channel, callOptions);
        j.g(channel, "channel");
        j.g(callOptions, "callOptions");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zza(zzub zzubVar, zzazu zzazuVar, c cVar) {
        zztl zztlVar;
        if (cVar instanceof zztl) {
            zztlVar = (zztl) cVar;
            int i9 = zztlVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zztlVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zztlVar = new zztl(this, cVar);
            }
        } else {
            zztlVar = new zztl(this, cVar);
        }
        zztl zztlVar2 = zztlVar;
        Object objZza = zztlVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zztlVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZza = zztk.zza();
            j.f(zzazzVarZza, "getGetDpcMigrationAttemptMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zztlVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZza, zzubVar, zzavmVarZzo, zzazuVar, zztlVar2);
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
    public final Object zzb(zzuf zzufVar, zzazu zzazuVar, c cVar) {
        zztm zztmVar;
        if (cVar instanceof zztm) {
            zztmVar = (zztm) cVar;
            int i9 = zztmVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zztmVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zztmVar = new zztm(this, cVar);
            }
        } else {
            zztmVar = new zztm(this, cVar);
        }
        zztm zztmVar2 = zztmVar;
        Object objZza = zztmVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zztmVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzb = zztk.zzb();
            j.f(zzazzVarZzb, "getListDpcMigrationAttemptsMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zztmVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzb, zzufVar, zzavmVarZzo, zzazuVar, zztmVar2);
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
    public final Object zzc(zzuj zzujVar, zzazu zzazuVar, c cVar) {
        zztn zztnVar;
        if (cVar instanceof zztn) {
            zztnVar = (zztn) cVar;
            int i9 = zztnVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zztnVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zztnVar = new zztn(this, cVar);
            }
        } else {
            zztnVar = new zztn(this, cVar);
        }
        zztn zztnVar2 = zztnVar;
        Object objZza = zztnVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zztnVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzc = zztk.zzc();
            j.f(zzazzVarZzc, "getStartDpcMigrationMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zztnVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzc, zzujVar, zzavmVarZzo, zzazuVar, zztnVar2);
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
