package com.google.android.gms.internal.amapi;

import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.channels.h;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.channels.n;
import sf.a;

/* JADX INFO: loaded from: classes.dex */
public final class zzbuf {
    private final a zza;
    private final h zzb;

    public zzbuf(a isReallyReady) {
        j.g(isReallyReady, "isReallyReady");
        this.zza = isReallyReady;
        this.zzb = n.a(-1, null, 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zza(c cVar) {
        zzbue zzbueVar;
        if (cVar instanceof zzbue) {
            zzbueVar = (zzbue) cVar;
            int i9 = zzbueVar.zzc;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                zzbueVar.zzc = i9 - Integer.MIN_VALUE;
            } else {
                zzbueVar = new zzbue(this, cVar);
            }
        } else {
            zzbueVar = new zzbue(this, cVar);
        }
        Object obj = zzbueVar.zza;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = zzbueVar.zzc;
        if (i10 != 0 && i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d.b(obj);
        while (!((Boolean) this.zza.mo43invoke()).booleanValue()) {
            h hVar = this.zzb;
            zzbueVar.zzc = 1;
            if (hVar.e(zzbueVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return kotlin.n.f10928a;
    }

    public final void zzb() throws Throwable {
        Object objU = this.zzb.u(kotlin.n.f10928a);
        if (objU instanceof k) {
            Throwable thA = l.a(objU);
            if (thA != null) {
                throw thA;
            }
            throw new AssertionError("Should be impossible; a CONFLATED channel should never return false on offer");
        }
    }
}
