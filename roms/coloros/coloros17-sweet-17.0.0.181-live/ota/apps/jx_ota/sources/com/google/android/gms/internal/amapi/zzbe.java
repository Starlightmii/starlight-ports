package com.google.android.gms.internal.amapi;

import android.content.ComponentName;
import androidx.view.result.ActivityResult;
import c5.a;
import c5.h;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import kotlinx.coroutines.y;
import sf.c;

/* JADX INFO: loaded from: classes.dex */
final class zzbe extends SuspendLambda implements c {
    int zza;
    final /* synthetic */ zzbi zzb;
    final /* synthetic */ ActivityResult zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbe(zzbi zzbiVar, ActivityResult activityResult, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.zzb = zzbiVar;
        this.zzc = activityResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c create(Object obj, kotlin.coroutines.c cVar) {
        return new zzbe(this.zzb, this.zzc, cVar);
    }

    @Override // sf.c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbe) create((y) obj, (kotlin.coroutines.c) obj2)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzbi zzbiVar = this.zzb;
            a aVar = zzbiVar.zzk;
            if (aVar == null) {
                j.n("accountSetupAttempt");
                throw null;
            }
            ComponentName componentName = ((h) aVar).f2738b;
            if (componentName == null) {
                componentName = null;
            }
            if (componentName == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i10 = zzajd.zza;
            zzazj zzazjVarZzc = zzajd.zzc(zzbiVar.zzb, componentName);
            zzavm DEFAULT = zzavm.zza;
            j.f(DEFAULT, "DEFAULT");
            zzdr zzdrVar = new zzdr(zzazjVarZzc, DEFAULT);
            int i11 = zzbj.zza;
            a aVar2 = zzbiVar.zzk;
            if (aVar2 == null) {
                j.n("accountSetupAttempt");
                throw null;
            }
            String str = ((h) aVar2).f2737a;
            j.f(str, "getName(...)");
            zzavb zzavbVarZza = zzbj.zza(str);
            zzaji zzajiVarZzb = zzavbVarZza != null ? zzbiVar.zzl.zzb(zzavbVarZza) : zzbiVar.zzl.zza(zzava.LAUNCH_AUTHENTICATION_ACTIVITY);
            ActivityResult activityResult = this.zzc;
            zzbm zzbmVar = zzbp.zza;
            a aVar3 = zzbiVar.zzk;
            if (aVar3 == null) {
                j.n("accountSetupAttempt");
                throw null;
            }
            zzde zzdeVar = zzbiVar.zzh;
            this.zza = 1;
            if (zzbmVar.zzb(activityResult, aVar3, zzdeVar, zzdrVar, zzajiVarZzb, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return n.f10928a;
    }
}
