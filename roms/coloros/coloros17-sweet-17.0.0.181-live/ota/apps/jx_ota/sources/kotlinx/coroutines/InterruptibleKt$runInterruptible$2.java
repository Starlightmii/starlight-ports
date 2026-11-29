package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/y;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", l = {}, m = "invokeSuspend")
final class InterruptibleKt$runInterruptible$2 extends SuspendLambda implements sf.c {
    final /* synthetic */ sf.a $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterruptibleKt$runInterruptible$2(sf.a aVar, kotlin.coroutines.c<? super InterruptibleKt$runInterruptible$2> cVar) {
        super(2, cVar);
        this.$block = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        InterruptibleKt$runInterruptible$2 interruptibleKt$runInterruptible$2 = new InterruptibleKt$runInterruptible$2(this.$block, cVar);
        interruptibleKt$runInterruptible$2.L$0 = obj;
        return interruptibleKt$runInterruptible$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i9;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.d.b(obj);
        kotlin.coroutines.i f1799b = ((y) this.L$0).getF1799b();
        sf.a aVar = this.$block;
        try {
            o1 o1Var = new o1();
            o1Var.f11198f = a0.n(a0.k(f1799b), o1Var);
            do {
                atomicIntegerFieldUpdater = o1.f11196g;
                i9 = atomicIntegerFieldUpdater.get(o1Var);
                if (i9 != 0) {
                    if (i9 == 2 || i9 == 3) {
                        break;
                        break;
                    }
                    o1.m(i9);
                    throw null;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(o1Var, i9, 0));
            try {
                return aVar.mo43invoke();
            } finally {
                o1Var.l();
            }
        } catch (InterruptedException e3) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e3);
        }
    }

    @Override // sf.c
    public final Object invoke(y yVar, kotlin.coroutines.c<Object> cVar) {
        return ((InterruptibleKt$runInterruptible$2) create(yVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
