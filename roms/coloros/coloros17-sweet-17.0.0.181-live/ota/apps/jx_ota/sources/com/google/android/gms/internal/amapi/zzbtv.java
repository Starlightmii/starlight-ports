package com.google.android.gms.internal.amapi;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.n;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.flow.g;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbtv extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzavm zzb;
    final /* synthetic */ zzavn zzc;
    final /* synthetic */ zzazz zzd;
    final /* synthetic */ zzazu zze;
    final /* synthetic */ zzbtp zzf;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbtv(zzavm zzavmVar, zzavn zzavnVar, zzazz zzazzVar, zzazu zzazuVar, zzbtp zzbtpVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzavmVar;
        this.zzc = zzavnVar;
        this.zzd = zzazzVar;
        this.zze = zzazuVar;
        this.zzf = zzbtpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        zzbtv zzbtvVar = new zzbtv(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, cVar);
        zzbtvVar.zzg = obj;
        return zzbtvVar;
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbtv) create((g) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzbtu zzbtuVar = new zzbtu(this.zzb, this.zzc, this.zzd, this.zze, (g) this.zzg, this.zzf, null);
            this.zza = 1;
            if (a0.d(zzbtuVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return n.f10928a;
    }
}
