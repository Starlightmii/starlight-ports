package kotlinx.coroutines.flow;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f11070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f11071b;
    public final /* synthetic */ g c;

    public d(e eVar, Ref$ObjectRef ref$ObjectRef, g gVar) {
        this.f11070a = eVar;
        this.f11071b = ref$ObjectRef;
        this.c = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.flow.g
    public final Object emit(Object obj, kotlin.coroutines.c cVar) {
        DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
        if (cVar instanceof DistinctFlowImpl$collect$2$emit$1) {
            distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) cVar;
            int i9 = distinctFlowImpl$collect$2$emit$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                distinctFlowImpl$collect$2$emit$1.label = i9 - Integer.MIN_VALUE;
            } else {
                distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, cVar);
            }
        } else {
            distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, cVar);
        }
        Object obj2 = distinctFlowImpl$collect$2$emit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = distinctFlowImpl$collect$2$emit$1.label;
        kotlin.n nVar = kotlin.n.f10928a;
        if (i10 == 0) {
            kotlin.d.b(obj2);
            this.f11070a.getClass();
            Ref$ObjectRef ref$ObjectRef = this.f11071b;
            T t4 = ref$ObjectRef.element;
            if (t4 != kotlinx.coroutines.flow.internal.b.f11092b && kotlin.jvm.internal.j.b(t4, obj)) {
                return nVar;
            }
            ref$ObjectRef.element = obj;
            distinctFlowImpl$collect$2$emit$1.label = 1;
            if (this.c.emit(obj, distinctFlowImpl$collect$2$emit$1) == coroutineSingletons) {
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
