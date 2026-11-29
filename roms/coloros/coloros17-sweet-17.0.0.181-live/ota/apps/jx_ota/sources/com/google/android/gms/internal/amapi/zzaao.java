package com.google.android.gms.internal.amapi;

import com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesRequest;
import com.google.android.managementapi.oemsystemupdate.model.ListSystemUpdatesResponse;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdateView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.p;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d;
import kotlin.jvm.internal.j;
import kotlin.n;
import sf.b;

/* JADX INFO: loaded from: classes.dex */
final class zzaao extends SuspendLambda implements b {
    int zza;
    final /* synthetic */ zzabm zzb;
    final /* synthetic */ ListSystemUpdatesRequest zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaao(zzabm zzabmVar, ListSystemUpdatesRequest listSystemUpdatesRequest, c cVar) {
        super(1, cVar);
        this.zzb = zzabmVar;
        this.zzc = listSystemUpdatesRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c create(c cVar) {
        return new zzaao(this.zzb, this.zzc, cVar);
    }

    @Override // sf.b
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzaao) create((c) obj)).invokeSuspend(n.f10928a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.zza;
        d.b(obj);
        if (i9 == 0) {
            zzabm zzabmVar = this.zzb;
            ListSystemUpdatesRequest listSystemUpdatesRequest = this.zzc;
            zzaeq zzaeqVar = zzabmVar.zzd;
            zzafj builder = zzafl.zza();
            j.g(builder, "builder");
            zzair zzairVarZza = zzaiq.zza(zzaip.zza());
            SystemUpdateView view = listSystemUpdatesRequest.getView();
            j.f(view, "getView(...)");
            zzairVarZza.zzb(zzabm.zzc(zzabmVar, view));
            zzaip value = zzairVarZza.zza();
            j.g(value, "value");
            builder.zza(value);
            zzarm zzarmVarZzA = builder.zzA();
            j.f(zzarmVarZzA, "build(...)");
            this.zza = 1;
            obj = zzaeqVar.zzd((zzafl) zzarmVarZzA, new zzazu(), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        ListSystemUpdatesResponse.Builder builder2 = ListSystemUpdatesResponse.builder();
        List listZzc = ((zzafo) obj).zzc();
        j.f(listZzc, "getSystemUpdatesList(...)");
        List<zzaik> list = listZzc;
        zzabm zzabmVar2 = this.zzb;
        ArrayList arrayList = new ArrayList(p.u0(list));
        for (zzaik zzaikVar : list) {
            j.d(zzaikVar);
            arrayList.add(zzabm.zza(zzabmVar2, zzaikVar));
        }
        builder2.setSystemUpdates(arrayList);
        return builder2.build();
    }
}
