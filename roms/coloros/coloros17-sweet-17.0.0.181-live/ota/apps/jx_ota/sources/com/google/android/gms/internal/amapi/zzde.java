package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzde extends zzbtn {
    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ zzde(zzavn channel, zzavm zzavmVar, int i9, f fVar) {
        zzavm DEFAULT = zzavm.zza;
        j.f(DEFAULT, "DEFAULT");
        j.g(channel, "channel");
        super(channel, DEFAULT);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zza(zzel zzelVar, zzazu zzazuVar, c cVar) {
        zzcy zzcyVar;
        if (cVar instanceof zzcy) {
            zzcyVar = (zzcy) cVar;
            int i9 = zzcyVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzcyVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzcyVar = new zzcy(this, cVar);
            }
        } else {
            zzcyVar = new zzcy(this, cVar);
        }
        zzcy zzcyVar2 = zzcyVar;
        Object objZza = zzcyVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzcyVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZza = zzcx.zza();
            j.f(zzazzVarZza, "getCancelAccountSetupAttemptMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzcyVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZza, zzelVar, zzavmVarZzo, zzazuVar, zzcyVar2);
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
    public final Object zzb(zzev zzevVar, zzazu zzazuVar, c cVar) {
        zzcz zzczVar;
        if (cVar instanceof zzcz) {
            zzczVar = (zzcz) cVar;
            int i9 = zzczVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzczVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzczVar = new zzcz(this, cVar);
            }
        } else {
            zzczVar = new zzcz(this, cVar);
        }
        zzcz zzczVar2 = zzczVar;
        Object objZza = zzczVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzczVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzb = zzcx.zzb();
            j.f(zzazzVarZzb, "getCompleteAuthenticationMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzczVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzb, zzevVar, zzavmVarZzo, zzazuVar, zzczVar2);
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
    public final Object zzd(zzfd zzfdVar, zzazu zzazuVar, c cVar) {
        zzda zzdaVar;
        if (cVar instanceof zzda) {
            zzdaVar = (zzda) cVar;
            int i9 = zzdaVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzdaVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzdaVar = new zzda(this, cVar);
            }
        } else {
            zzdaVar = new zzda(this, cVar);
        }
        zzda zzdaVar2 = zzdaVar;
        Object objZza = zzdaVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzdaVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzc = zzcx.zzc();
            j.f(zzazzVarZzc, "getCompleteLaForgeAccountSetupMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzdaVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzc, zzfdVar, zzavmVarZzo, zzazuVar, zzdaVar2);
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
    public final Object zzf(zzfj zzfjVar, zzazu zzazuVar, c cVar) {
        zzdb zzdbVar;
        if (cVar instanceof zzdb) {
            zzdbVar = (zzdb) cVar;
            int i9 = zzdbVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzdbVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzdbVar = new zzdb(this, cVar);
            }
        } else {
            zzdbVar = new zzdb(this, cVar);
        }
        zzdb zzdbVar2 = zzdbVar;
        Object objZza = zzdbVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzdbVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzd = zzcx.zzd();
            j.f(zzazzVarZzd, "getGetEnvironmentMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzdbVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzd, zzfjVar, zzavmVarZzo, zzazuVar, zzdbVar2);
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
    public final Object zzg(zzfl zzflVar, zzazu zzazuVar, c cVar) {
        zzdc zzdcVar;
        if (cVar instanceof zzdc) {
            zzdcVar = (zzdc) cVar;
            int i9 = zzdcVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzdcVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzdcVar = new zzdc(this, cVar);
            }
        } else {
            zzdcVar = new zzdc(this, cVar);
        }
        zzdc zzdcVar2 = zzdcVar;
        Object objZza = zzdcVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzdcVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZze = zzcx.zze();
            j.f(zzazzVarZze, "getListAccountSetupAttemptsMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzdcVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZze, zzflVar, zzavmVarZzo, zzazuVar, zzdcVar2);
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
    public final Object zzh(zzfp zzfpVar, zzazu zzazuVar, c cVar) {
        zzdd zzddVar;
        if (cVar instanceof zzdd) {
            zzddVar = (zzdd) cVar;
            int i9 = zzddVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzddVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzddVar = new zzdd(this, cVar);
            }
        } else {
            zzddVar = new zzdd(this, cVar);
        }
        zzdd zzddVar2 = zzddVar;
        Object objZza = zzddVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzddVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzf = zzcx.zzf();
            j.f(zzazzVarZzf, "getStartAccountSetupMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzddVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzf, zzfpVar, zzavmVarZzo, zzazuVar, zzddVar2);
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
