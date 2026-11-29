package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
@nf.c(c = "kotlinx.coroutines.sync.SemaphoreKt", f = "Semaphore.kt", l = {81}, m = "withPermit")
final class SemaphoreKt$withPermit$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public SemaphoreKt$withPermit$1(kotlin.coroutines.c<? super SemaphoreKt$withPermit$1> cVar) {
        super(cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        throw null;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            r3.result = r4
            int r4 = r3.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r4 | r0
            r3.label = r4
            int r1 = kotlinx.coroutines.sync.i.f11247a
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.label = r4
            goto L19
        L13:
            kotlinx.coroutines.sync.SemaphoreKt$withPermit$1 r4 = new kotlinx.coroutines.sync.SemaphoreKt$withPermit$1
            r4.<init>(r3)
            r3 = r4
        L19:
            java.lang.Object r4 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r3.label
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L3e
            if (r0 != r2) goto L36
            java.lang.Object r0 = r3.L$1
            sf.a r0 = (sf.a) r0
            java.lang.Object r3 = r3.L$0
            androidx.view.e.y(r3)
            kotlin.d.b(r4)
            r0.mo43invoke()     // Catch: java.lang.Throwable -> L35
            throw r1
        L35:
            throw r1
        L36:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L3e:
            kotlin.d.b(r4)
            r3.L$0 = r1
            r3.L$1 = r1
            r3.label = r2
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.SemaphoreKt$withPermit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
