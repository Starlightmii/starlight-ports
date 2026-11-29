package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzaeq extends zzbtn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaeq(zzavn channel, zzavm callOptions) {
        super(channel, callOptions);
        j.g(channel, "channel");
        j.g(callOptions, "callOptions");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object zza(zzaet zzaetVar, zzazu zzazuVar, c cVar) {
        zzaec zzaecVar;
        if (cVar instanceof zzaec) {
            zzaecVar = (zzaec) cVar;
            int i9 = zzaecVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaecVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaecVar = new zzaec(this, cVar);
            }
        } else {
            zzaecVar = new zzaec(this, cVar);
        }
        zzaec zzaecVar2 = zzaecVar;
        Object objZza = zzaecVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaecVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZza = zzaeb.zza();
            j.f(zzazzVarZza, "getCreateSystemUpdateMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaecVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZza, zzaetVar, zzavmVarZzo, zzazuVar, zzaecVar2);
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
    public final Object zzb(zzaez zzaezVar, zzazu zzazuVar, c cVar) {
        zzaed zzaedVar;
        if (cVar instanceof zzaed) {
            zzaedVar = (zzaed) cVar;
            int i9 = zzaedVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaedVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaedVar = new zzaed(this, cVar);
            }
        } else {
            zzaedVar = new zzaed(this, cVar);
        }
        zzaed zzaedVar2 = zzaedVar;
        Object objZza = zzaedVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaedVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzb = zzaeb.zzb();
            j.f(zzazzVarZzb, "getGetSystemUpdateMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaedVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzb, zzaezVar, zzavmVarZzo, zzazuVar, zzaedVar2);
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
    public final Object zzc(zzafc zzafcVar, zzazu zzazuVar, c cVar) {
        zzaee zzaeeVar;
        if (cVar instanceof zzaee) {
            zzaeeVar = (zzaee) cVar;
            int i9 = zzaeeVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaeeVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaeeVar = new zzaee(this, cVar);
            }
        } else {
            zzaeeVar = new zzaee(this, cVar);
        }
        zzaee zzaeeVar2 = zzaeeVar;
        Object objZza = zzaeeVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaeeVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzc = zzaeb.zzc();
            j.f(zzazzVarZzc, "getGetUpdateControlStateMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaeeVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzc, zzafcVar, zzavmVarZzo, zzazuVar, zzaeeVar2);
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
    public final Object zzd(zzafl zzaflVar, zzazu zzazuVar, c cVar) {
        zzaef zzaefVar;
        if (cVar instanceof zzaef) {
            zzaefVar = (zzaef) cVar;
            int i9 = zzaefVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaefVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaefVar = new zzaef(this, cVar);
            }
        } else {
            zzaefVar = new zzaef(this, cVar);
        }
        zzaef zzaefVar2 = zzaefVar;
        Object objZza = zzaefVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaefVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzd = zzaeb.zzd();
            j.f(zzazzVarZzd, "getListSystemUpdatesMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaefVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzd, zzaflVar, zzavmVarZzo, zzazuVar, zzaefVar2);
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
    public final Object zze(zzagd zzagdVar, zzazu zzazuVar, c cVar) {
        zzaeg zzaegVar;
        if (cVar instanceof zzaeg) {
            zzaegVar = (zzaeg) cVar;
            int i9 = zzaegVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaegVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaegVar = new zzaeg(this, cVar);
            }
        } else {
            zzaegVar = new zzaeg(this, cVar);
        }
        zzaeg zzaegVar2 = zzaegVar;
        Object objZza = zzaegVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaegVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZze = zzaeb.zze();
            j.f(zzazzVarZze, "getReportSystemUpdateAbortedMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaegVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZze, zzagdVar, zzavmVarZzo, zzazuVar, zzaegVar2);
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
    public final Object zzf(zzagj zzagjVar, zzazu zzazuVar, c cVar) {
        zzaeh zzaehVar;
        if (cVar instanceof zzaeh) {
            zzaehVar = (zzaeh) cVar;
            int i9 = zzaehVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaehVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaehVar = new zzaeh(this, cVar);
            }
        } else {
            zzaehVar = new zzaeh(this, cVar);
        }
        zzaeh zzaehVar2 = zzaehVar;
        Object objZza = zzaehVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaehVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzf = zzaeb.zzf();
            j.f(zzazzVarZzf, "getReportSystemUpdateAppliedMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaehVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzf, zzagjVar, zzavmVarZzo, zzazuVar, zzaehVar2);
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
    public final Object zzg(zzagp zzagpVar, zzazu zzazuVar, c cVar) {
        zzaei zzaeiVar;
        if (cVar instanceof zzaei) {
            zzaeiVar = (zzaei) cVar;
            int i9 = zzaeiVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaeiVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaeiVar = new zzaei(this, cVar);
            }
        } else {
            zzaeiVar = new zzaei(this, cVar);
        }
        zzaei zzaeiVar2 = zzaeiVar;
        Object objZza = zzaeiVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaeiVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzg = zzaeb.zzg();
            j.f(zzazzVarZzg, "getReportSystemUpdateApp…edWithOverrideMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaeiVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzg, zzagpVar, zzavmVarZzo, zzazuVar, zzaeiVar2);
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
    public final Object zzh(zzagv zzagvVar, zzazu zzazuVar, c cVar) {
        zzaej zzaejVar;
        if (cVar instanceof zzaej) {
            zzaejVar = (zzaej) cVar;
            int i9 = zzaejVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaejVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaejVar = new zzaej(this, cVar);
            }
        } else {
            zzaejVar = new zzaej(this, cVar);
        }
        zzaej zzaejVar2 = zzaejVar;
        Object objZza = zzaejVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaejVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzh = zzaeb.zzh();
            j.f(zzazzVarZzh, "getReportSystemUpdateApplyPreventedMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaejVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzh, zzagvVar, zzavmVarZzo, zzazuVar, zzaejVar2);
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
    public final Object zzi(zzahb zzahbVar, zzazu zzazuVar, c cVar) {
        zzaek zzaekVar;
        if (cVar instanceof zzaek) {
            zzaekVar = (zzaek) cVar;
            int i9 = zzaekVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaekVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaekVar = new zzaek(this, cVar);
            }
        } else {
            zzaekVar = new zzaek(this, cVar);
        }
        zzaek zzaekVar2 = zzaekVar;
        Object objZza = zzaekVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaekVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzi = zzaeb.zzi();
            j.f(zzazzVarZzi, "getReportSystemUpdateDownloadPreventedMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaekVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzi, zzahbVar, zzavmVarZzo, zzazuVar, zzaekVar2);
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
    public final Object zzj(zzahh zzahhVar, zzazu zzazuVar, c cVar) {
        zzael zzaelVar;
        if (cVar instanceof zzael) {
            zzaelVar = (zzael) cVar;
            int i9 = zzaelVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaelVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaelVar = new zzael(this, cVar);
            }
        } else {
            zzaelVar = new zzael(this, cVar);
        }
        zzael zzaelVar2 = zzaelVar;
        Object objZza = zzaelVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaelVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzj = zzaeb.zzj();
            j.f(zzazzVarZzj, "getReportSystemUpdateDownloadedMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaelVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzj, zzahhVar, zzavmVarZzo, zzazuVar, zzaelVar2);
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
    public final Object zzk(zzahn zzahnVar, zzazu zzazuVar, c cVar) {
        zzaem zzaemVar;
        if (cVar instanceof zzaem) {
            zzaemVar = (zzaem) cVar;
            int i9 = zzaemVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaemVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaemVar = new zzaem(this, cVar);
            }
        } else {
            zzaemVar = new zzaem(this, cVar);
        }
        zzaem zzaemVar2 = zzaemVar;
        Object objZza = zzaemVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaemVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzk = zzaeb.zzk();
            j.f(zzazzVarZzk, "getReportSystemUpdateDow…edWithOverrideMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaemVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzk, zzahnVar, zzavmVarZzo, zzazuVar, zzaemVar2);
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
    public final Object zzl(zzaht zzahtVar, zzazu zzazuVar, c cVar) {
        zzaen zzaenVar;
        if (cVar instanceof zzaen) {
            zzaenVar = (zzaen) cVar;
            int i9 = zzaenVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaenVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaenVar = new zzaen(this, cVar);
            }
        } else {
            zzaenVar = new zzaen(this, cVar);
        }
        zzaen zzaenVar2 = zzaenVar;
        Object objZza = zzaenVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaenVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzl = zzaeb.zzl();
            j.f(zzazzVarZzl, "getReportSystemUpdateDownloadingMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaenVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzl, zzahtVar, zzavmVarZzo, zzazuVar, zzaenVar2);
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
    public final Object zzm(zzahz zzahzVar, zzazu zzazuVar, c cVar) {
        zzaeo zzaeoVar;
        if (cVar instanceof zzaeo) {
            zzaeoVar = (zzaeo) cVar;
            int i9 = zzaeoVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaeoVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaeoVar = new zzaeo(this, cVar);
            }
        } else {
            zzaeoVar = new zzaeo(this, cVar);
        }
        zzaeo zzaeoVar2 = zzaeoVar;
        Object objZza = zzaeoVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaeoVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzm = zzaeb.zzm();
            j.f(zzazzVarZzm, "getReportSystemUpdateDow…ngWithOverrideMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaeoVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzm, zzahzVar, zzavmVarZzo, zzazuVar, zzaeoVar2);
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
    public final Object zzn(zzaiz zzaizVar, zzazu zzazuVar, c cVar) {
        zzaep zzaepVar;
        if (cVar instanceof zzaep) {
            zzaepVar = (zzaep) cVar;
            int i9 = zzaepVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzaepVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzaepVar = new zzaep(this, cVar);
            }
        } else {
            zzaepVar = new zzaep(this, cVar);
        }
        zzaep zzaepVar2 = zzaepVar;
        Object objZza = zzaepVar2.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzaepVar2.zzc;
        if (i10 == 0) {
            d.b(objZza);
            zzavn zzavnVarZzp = zzp();
            j.f(zzavnVarZzp, "getChannel(...)");
            zzazz zzazzVarZzn = zzaeb.zzn();
            j.f(zzazzVarZzn, "getUpdateUpdateControlStateMethod(...)");
            zzavm zzavmVarZzo = zzo();
            j.f(zzavmVarZzo, "getCallOptions(...)");
            zzaepVar2.zzc = 1;
            objZza = zzbtw.zza(zzavnVarZzp, zzazzVarZzn, zzaizVar, zzavmVarZzo, zzazuVar, zzaepVar2);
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
