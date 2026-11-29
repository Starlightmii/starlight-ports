package com.google.android.gms.internal.amapi;

import android.content.IntentFilter;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.channels.s;
import r.f;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzwb extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzwk zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzwb(zzwk zzwkVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzwkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        zzwb zzwbVar = new zzwb(this.zzb, cVar);
        zzwbVar.zzc = obj;
        return zzwbVar;
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzwb) create((s) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzwa zzwaVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (this.zza == 0) {
                d.b(obj);
                zzwaVar = new zzwa((s) this.zzc);
                f.a(this.zzb.zzd, zzwaVar, new IntentFilter("com.google.android.finsky.installapi.ACTION_INSTALL_STATUS"), null, null, 2);
                this.zzc = zzwaVar;
                this.zza = 1;
                if (a0.b(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                zzwaVar = (zzwa) this.zzc;
                d.b(obj);
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            this.zzb.zzd.unregisterReceiver(zzwaVar);
            throw th;
        }
    }
}
