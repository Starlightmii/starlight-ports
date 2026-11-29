package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes.dex */
public final class zzxq implements g {
    final /* synthetic */ g zza;

    public zzxq(g gVar) {
        this.zza = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, c cVar) {
        zzxp zzxpVar;
        if (cVar instanceof zzxp) {
            zzxpVar = (zzxp) cVar;
            int i9 = zzxpVar.zzb;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzxpVar.zzb = i9 - Integer.MIN_VALUE;
            } else {
                zzxpVar = new zzxp(this, cVar);
            }
        } else {
            zzxpVar = new zzxp(this, cVar);
        }
        Object obj2 = zzxpVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzxpVar.zzb;
        if (i10 == 0) {
            d.b(obj2);
            g gVar = this.zza;
            if (zzxz.zze.contains((zzyg) obj)) {
                zzxpVar.zzb = 1;
                if (gVar.emit(obj, zzxpVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
