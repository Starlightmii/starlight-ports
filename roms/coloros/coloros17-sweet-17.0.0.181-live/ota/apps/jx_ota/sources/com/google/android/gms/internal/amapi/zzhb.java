package com.google.android.gms.internal.amapi;

import a8.e;
import com.google.common.util.concurrent.d0;
import f5.d;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class zzhb implements zzgw {
    private final zzjj zza;
    private final d zzb;
    private final zzavb zzc;

    public zzhb(zzjj client, d request, zzavb flowData) {
        j.g(client, "client");
        j.g(request, "request");
        j.g(flowData, "flowData");
        this.zza = client;
        this.zzc = flowData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.amapi.zzgw
    public final Object zza(c cVar) throws Throwable {
        zzha zzhaVar;
        if (cVar instanceof zzha) {
            zzhaVar = (zzha) cVar;
            int i9 = zzhaVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzhaVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzhaVar = new zzha(this, cVar);
            }
        } else {
            zzhaVar = new zzha(this, cVar);
        }
        Object objE = zzhaVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzhaVar.zzc;
        if (i10 == 0) {
            kotlin.d.b(objE);
            zzavb zzavbVar = this.zzc;
            j.g(null, "<this>");
            zzjb zzjbVarZza = zzhc.zza(null);
            j.d(zzjbVarZza);
            Object objConvert = zzhr.zza.convert(zzjbVarZza);
            j.d(objConvert);
            zzjn zzjnVarZza = zzjm.zza((zzkh) ((zzks) objConvert).zzat());
            if (zzavbVar != null) {
                zzjnVarZza.zzb(zzavbVar);
            }
            d0 d0VarZza = this.zza.zza(zzjnVarZza.zza());
            j.f(d0VarZza, "issueCommand(...)");
            zzhaVar.zzc = 1;
            objE = e.e(d0VarZza, zzhaVar);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(objE);
        }
        j.f(objE, "await(...)");
        return objE;
    }
}
