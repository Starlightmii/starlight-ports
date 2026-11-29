package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/n;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", l = {126, 129, 129}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1$2$1$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ kotlinx.coroutines.o $collectJob;
    final /* synthetic */ kotlinx.coroutines.channels.u $second;
    final /* synthetic */ kotlinx.coroutines.flow.g $this_unsafeFlow;
    final /* synthetic */ sf.d $transform;
    final /* synthetic */ Object $value;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1$2$1$1(kotlinx.coroutines.channels.u uVar, kotlinx.coroutines.flow.g gVar, sf.d dVar, Object obj, kotlinx.coroutines.o oVar, kotlin.coroutines.c<? super CombineKt$zipImpl$1$1$2$1$1> cVar) {
        super(2, cVar);
        this.$second = uVar;
        this.$this_unsafeFlow = gVar;
        this.$transform = dVar;
        this.$value = obj;
        this.$collectJob = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CombineKt$zipImpl$1$1$2$1$1(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, this.$collectJob, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objN;
        kotlinx.coroutines.flow.g gVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i9 = this.label;
        if (i9 != 0) {
            if (i9 == 1) {
                kotlin.d.b(obj);
                objN = ((kotlinx.coroutines.channels.l) obj).f11049a;
            } else if (i9 == 2) {
                gVar = (kotlinx.coroutines.flow.g) this.L$0;
                kotlin.d.b(obj);
                this.L$0 = null;
                this.label = 3;
                if (gVar.emit(obj, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i9 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.d.b(obj);
            }
            return kotlin.n.f10928a;
        }
        kotlin.d.b(obj);
        kotlinx.coroutines.channels.u uVar = this.$second;
        this.label = 1;
        objN = uVar.n(this);
        if (objN == coroutineSingletons) {
            return coroutineSingletons;
        }
        kotlinx.coroutines.o oVar = this.$collectJob;
        if (objN instanceof kotlinx.coroutines.channels.k) {
            Throwable thA = kotlinx.coroutines.channels.l.a(objN);
            if (thA == null) {
                throw new AbortFlowException(oVar);
            }
            throw thA;
        }
        gVar = this.$this_unsafeFlow;
        sf.d dVar = this.$transform;
        Object obj2 = this.$value;
        if (objN == b.f11092b) {
            objN = null;
        }
        this.L$0 = gVar;
        this.label = 2;
        obj = dVar.invoke(obj2, objN, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        this.L$0 = null;
        this.label = 3;
        if (gVar.emit(obj, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return kotlin.n.f10928a;
    }

    @Override // sf.c
    public final Object invoke(kotlin.n nVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((CombineKt$zipImpl$1$1$2$1$1) create(nVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
