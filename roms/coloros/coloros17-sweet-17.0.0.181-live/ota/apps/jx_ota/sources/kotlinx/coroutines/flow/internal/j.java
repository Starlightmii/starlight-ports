package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.h f11098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11099b;

    public j(kotlinx.coroutines.channels.h hVar, int i9) {
        this.f11098a = hVar;
        this.f11099b = i9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        CombineKt$combineInternal$2$1$1$emit$1 combineKt$combineInternal$2$1$1$emit$1;
        Object obj2;
        if (cVar instanceof CombineKt$combineInternal$2$1$1$emit$1) {
            combineKt$combineInternal$2$1$1$emit$1 = (CombineKt$combineInternal$2$1$1$emit$1) cVar;
            int i9 = combineKt$combineInternal$2$1$1$emit$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                combineKt$combineInternal$2$1$1$emit$1.label = i9 - Integer.MIN_VALUE;
            } else {
                combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, cVar);
            }
        } else {
            combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, cVar);
        }
        Object obj3 = combineKt$combineInternal$2$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = combineKt$combineInternal$2$1$1$emit$1.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.d.b(obj3);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj3);
            }
        }
        kotlin.d.b(obj3);
        kotlin.collections.w wVar = new kotlin.collections.w(this.f11099b, obj);
        combineKt$combineInternal$2$1$1$emit$1.label = 1;
        if (this.f11098a.v(wVar, combineKt$combineInternal$2$1$1$emit$1) == coroutineSingletons) {
            return coroutineSingletons;
        }
        combineKt$combineInternal$2$1$1$emit$1.label = 2;
        kotlin.coroutines.i context = combineKt$combineInternal$2$1$1$emit$1.getContext();
        a0.g(context);
        kotlin.coroutines.c cVarA = v6.a.A(combineKt$combineInternal$2$1$1$emit$1);
        kotlinx.coroutines.internal.e eVar = cVarA instanceof kotlinx.coroutines.internal.e ? (kotlinx.coroutines.internal.e) cVarA : null;
        if (eVar == null) {
            obj2 = nVar;
        } else {
            kotlinx.coroutines.u uVar = eVar.d;
            if (uVar.k(context)) {
                eVar.f11161f = nVar;
                eVar.c = 1;
                uVar.j(context, eVar);
            } else {
                kotlin.coroutines.i iVarPlus = context.plus(new u1(u1.f11256b));
                eVar.f11161f = nVar;
                eVar.c = 1;
                uVar.j(iVarPlus, eVar);
            }
            obj2 = coroutineSingletons;
        }
        if (obj2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
            obj2 = nVar;
        }
        return obj2 == coroutineSingletons ? coroutineSingletons : nVar;
    }
}
