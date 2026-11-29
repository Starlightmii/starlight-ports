package kotlinx.coroutines.flow;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", l = {152}, m = "catchImpl")
final class FlowKt__ErrorsKt$catchImpl$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ErrorsKt$catchImpl$1(kotlin.coroutines.c<? super FlowKt__ErrorsKt$catchImpl$1> cVar) {
        super(cVar);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [int, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CancellationException cancellationExceptionQ;
        this.result = obj;
        ?? r0 = (this.label | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.label = r0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Throwable th = null;
        try {
            if (r0 == 0) {
                kotlin.d.b(obj);
                this.L$0 = new Ref$ObjectRef();
                this.label = 1;
                throw null;
            }
            if (r0 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.d.b(obj);
            return th;
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = (Throwable) r0.element;
            if (th3 != null && th3.equals(th)) {
                throw th;
            }
            kotlinx.coroutines.w0 w0Var = (kotlinx.coroutines.w0) getContext().get(kotlinx.coroutines.v.f11258b);
            if (w0Var != null && w0Var.isCancelled() && (cancellationExceptionQ = w0Var.q()) != null && cancellationExceptionQ.equals(th)) {
                throw th;
            }
            if (th3 != null) {
                if (th instanceof CancellationException) {
                    hg.c.a(th3, th);
                    throw th3;
                }
                hg.c.a(th, th3);
                throw th;
            }
        }
    }
}
