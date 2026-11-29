package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.s f11104a;

    public l(kotlinx.coroutines.channels.s sVar) {
        this.f11104a = sVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        CombineKt$zipImpl$1$1$second$1$1$emit$1 combineKt$zipImpl$1$1$second$1$1$emit$1;
        if (cVar instanceof CombineKt$zipImpl$1$1$second$1$1$emit$1) {
            combineKt$zipImpl$1$1$second$1$1$emit$1 = (CombineKt$zipImpl$1$1$second$1$1$emit$1) cVar;
            int i9 = combineKt$zipImpl$1$1$second$1$1$emit$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                combineKt$zipImpl$1$1$second$1$1$emit$1.label = i9 - Integer.MIN_VALUE;
            } else {
                combineKt$zipImpl$1$1$second$1$1$emit$1 = new CombineKt$zipImpl$1$1$second$1$1$emit$1(this, cVar);
            }
        } else {
            combineKt$zipImpl$1$1$second$1$1$emit$1 = new CombineKt$zipImpl$1$1$second$1$1$emit$1(this, cVar);
        }
        Object obj2 = combineKt$zipImpl$1$1$second$1$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = combineKt$zipImpl$1$1$second$1$1$emit$1.label;
        if (i10 == 0) {
            kotlin.d.b(obj2);
            kotlinx.coroutines.channels.r rVar = (kotlinx.coroutines.channels.r) this.f11104a;
            rVar.getClass();
            if (obj == null) {
                obj = b.f11092b;
            }
            combineKt$zipImpl$1$1$second$1$1$emit$1.label = 1;
            if (rVar.d.v(obj, combineKt$zipImpl$1$1$second$1$1$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj2);
        }
        return kotlin.n.f10928a;
    }
}
