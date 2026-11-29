package kotlinx.coroutines;

import com.oplus.drs.statistics.DataTypeConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/sequences/l;", "Lkotlinx/coroutines/w0;", "Lkotlin/n;", "<anonymous>", "(Lkotlin/sequences/l;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", l = {DataTypeConstants.PAGE_VISIT, DataTypeConstants.SPECIAL_APP_START}, m = "invokeSuspend")
final class JobSupport$children$1 extends RestrictedSuspendLambda implements sf.c {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ c1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(c1 c1Var, kotlin.coroutines.c<? super JobSupport$children$1> cVar) {
        super(2, cVar);
        this.this$0 = c1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.this$0, cVar);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0085 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0070 -> B:27:0x0086). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0083 -> B:27:0x0086). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r6.L$2
            kotlinx.coroutines.internal.h r1 = (kotlinx.coroutines.internal.h) r1
            java.lang.Object r3 = r6.L$1
            kotlinx.coroutines.f1 r3 = (kotlinx.coroutines.f1) r3
            java.lang.Object r4 = r6.L$0
            kotlin.sequences.l r4 = (kotlin.sequences.l) r4
            kotlin.d.b(r7)
            goto L86
        L1c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L24:
            kotlin.d.b(r7)
            goto L8b
        L28:
            kotlin.d.b(r7)
            java.lang.Object r7 = r6.L$0
            kotlin.sequences.l r7 = (kotlin.sequences.l) r7
            kotlinx.coroutines.c1 r1 = r6.this$0
            r1.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.coroutines.c1.f11004a
            java.lang.Object r1 = r4.get(r1)
            boolean r4 = r1 instanceof kotlinx.coroutines.m
            if (r4 == 0) goto L4b
            kotlinx.coroutines.m r1 = (kotlinx.coroutines.m) r1
            kotlinx.coroutines.c1 r1 = r1.f11189e
            r6.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = r7.c(r1, r6)
            if (r6 != r0) goto L8b
            return r0
        L4b:
            boolean r3 = r1 instanceof kotlinx.coroutines.t0
            if (r3 == 0) goto L8b
            kotlinx.coroutines.t0 r1 = (kotlinx.coroutines.t0) r1
            kotlinx.coroutines.f1 r1 = r1.c()
            if (r1 == 0) goto L8b
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.internal.h.f11168a
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.j.e(r3, r4)
            kotlinx.coroutines.internal.h r3 = (kotlinx.coroutines.internal.h) r3
            r4 = r7
            r5 = r3
            r3 = r1
            r1 = r5
        L68:
            boolean r7 = r1.equals(r3)
            if (r7 != 0) goto L8b
            boolean r7 = r1 instanceof kotlinx.coroutines.m
            if (r7 == 0) goto L86
            r7 = r1
            kotlinx.coroutines.m r7 = (kotlinx.coroutines.m) r7
            r6.L$0 = r4
            r6.L$1 = r3
            r6.L$2 = r1
            r6.label = r2
            kotlinx.coroutines.c1 r7 = r7.f11189e
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = r4.c(r7, r6)
            if (r7 != r0) goto L86
            return r0
        L86:
            kotlinx.coroutines.internal.h r1 = r1.g()
            goto L68
        L8b:
            kotlin.n r6 = kotlin.n.f10928a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // sf.c
    public final Object invoke(kotlin.sequences.l lVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((JobSupport$children$1) create(lVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
