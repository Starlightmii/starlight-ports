package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes.dex */
public final class zzwe implements g {
    final /* synthetic */ g zza;

    public zzwe(g gVar) {
        this.zza = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, c cVar) {
        zzwd zzwdVar;
        if (cVar instanceof zzwd) {
            zzwdVar = (zzwd) cVar;
            int i9 = zzwdVar.zzb;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzwdVar.zzb = i9 - Integer.MIN_VALUE;
            } else {
                zzwdVar = new zzwd(this, cVar);
            }
        } else {
            zzwdVar = new zzwd(this, cVar);
        }
        Object obj2 = zzwdVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzwdVar.zzb;
        if (i10 == 0) {
            d.b(obj2);
            g gVar = this.zza;
            int iIntValue = ((Number) obj).intValue();
            Object obj3 = null;
            switch (iIntValue) {
                case -1:
                case 7:
                case 8:
                case 9:
                    obj3 = zzwp.zza;
                    break;
                case 0:
                case 1:
                case 4:
                case 11:
                case 12:
                    break;
                case 2:
                case 3:
                case 5:
                case 10:
                    obj3 = zzwn.zza;
                    break;
                case 6:
                    obj3 = zzwo.zza;
                    break;
                default:
                    zzwk.zzc.zzd("Unknown event: " + iIntValue);
                    break;
            }
            zzwdVar.zzb = 1;
            if (gVar.emit(obj3, zzwdVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.b(obj2);
        }
        return n.f10928a;
    }
}
