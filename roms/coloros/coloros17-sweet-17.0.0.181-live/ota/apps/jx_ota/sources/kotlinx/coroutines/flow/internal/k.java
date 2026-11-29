package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements kotlinx.coroutines.flow.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.i f11100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11101b;
    public final /* synthetic */ kotlinx.coroutines.channels.u c;
    public final /* synthetic */ kotlinx.coroutines.flow.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf.d f11102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.o f11103f;

    public k(kotlin.coroutines.i iVar, Object obj, kotlinx.coroutines.channels.u uVar, kotlinx.coroutines.flow.g gVar, sf.d dVar, kotlinx.coroutines.o oVar) {
        this.f11100a = iVar;
        this.f11101b = obj;
        this.c = uVar;
        this.d = gVar;
        this.f11102e = dVar;
        this.f11103f = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        CombineKt$zipImpl$1$1$2$1$emit$1 combineKt$zipImpl$1$1$2$1$emit$1;
        if (cVar instanceof CombineKt$zipImpl$1$1$2$1$emit$1) {
            combineKt$zipImpl$1$1$2$1$emit$1 = (CombineKt$zipImpl$1$1$2$1$emit$1) cVar;
            int i9 = combineKt$zipImpl$1$1$2$1$emit$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                combineKt$zipImpl$1$1$2$1$emit$1.label = i9 - Integer.MIN_VALUE;
            } else {
                combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, cVar);
            }
        } else {
            combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, cVar);
        }
        Object obj2 = combineKt$zipImpl$1$1$2$1$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = combineKt$zipImpl$1$1$2$1$emit$1.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i10 == 0) {
            kotlin.d.b(obj2);
            CombineKt$zipImpl$1$1$2$1$1 combineKt$zipImpl$1$1$2$1$1 = new CombineKt$zipImpl$1$1$2$1$1(this.c, this.d, this.f11102e, obj, this.f11103f, null);
            combineKt$zipImpl$1$1$2$1$emit$1.label = 1;
            if (b.c(this.f11100a, nVar, this.f11101b, combineKt$zipImpl$1$1$2$1$1, combineKt$zipImpl$1$1$2$1$emit$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj2);
        }
        return nVar;
    }
}
