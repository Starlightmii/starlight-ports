package kotlinx.coroutines;

import com.oplus.systemui.plugins.r8.AbstractC0519rl;
import com.oplus.systemui.plugins.r8.C0261id;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {1, 1, 1}, l = {956, 958}, m = "invokeSuspend", n = {"$this$sequence", "this_$iv", "cur$iv"}, s = {"L$0", "L$1", "L$2"})
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2<AbstractC0519rl, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ C0261id this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(C0261id c0261id, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c0261id;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.this$0, continuation);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC0519rl abstractC0519rl, Continuation<? super Unit> continuation) {
        return ((JobSupport$children$1) create(abstractC0519rl, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1e
            java.lang.Object r1 = r5.L$2
            kotlinx.coroutines.internal.a r1 = (kotlinx.coroutines.internal.a) r1
            java.lang.Object r3 = r5.L$1
            com.oplus.systemui.plugins.r8.Ue r3 = (com.oplus.systemui.plugins.r8.Ue) r3
            java.lang.Object r4 = r5.L$0
            com.oplus.systemui.plugins.r8.rl r4 = (com.oplus.systemui.plugins.r8.AbstractC0519rl) r4
            kotlin.b.b(r6)
            goto L81
        L1e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L26:
            kotlin.b.b(r6)
            goto L86
        L2a:
            kotlin.b.b(r6)
            java.lang.Object r6 = r5.L$0
            com.oplus.systemui.plugins.r8.rl r6 = (com.oplus.systemui.plugins.r8.AbstractC0519rl) r6
            com.oplus.systemui.plugins.r8.id r1 = r5.this$0
            java.lang.Object r1 = r1.z()
            boolean r4 = r1 instanceof com.oplus.systemui.plugins.r8.C0504r6
            if (r4 == 0) goto L48
            com.oplus.systemui.plugins.r8.r6 r1 = (com.oplus.systemui.plugins.r8.C0504r6) r1
            com.oplus.systemui.plugins.r8.id r1 = r1.f
            r5.label = r3
            java.lang.Object r5 = r6.a(r1, r5)
            if (r5 != r0) goto L86
            goto L80
        L48:
            boolean r3 = r1 instanceof com.oplus.systemui.plugins.r8.Cc
            if (r3 == 0) goto L86
            com.oplus.systemui.plugins.r8.Cc r1 = (com.oplus.systemui.plugins.r8.Cc) r1
            com.oplus.systemui.plugins.r8.Yg r1 = r1.c()
            if (r1 == 0) goto L86
            java.lang.Object r3 = r1.f()
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            kotlinx.coroutines.internal.a r3 = (kotlinx.coroutines.internal.a) r3
            r4 = r3
            r3 = r1
            r1 = r4
            r4 = r6
        L63:
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r6 != 0) goto L86
            boolean r6 = r1 instanceof com.oplus.systemui.plugins.r8.C0504r6
            if (r6 == 0) goto L81
            r6 = r1
            com.oplus.systemui.plugins.r8.r6 r6 = (com.oplus.systemui.plugins.r8.C0504r6) r6
            com.oplus.systemui.plugins.r8.id r6 = r6.f
            r5.L$0 = r4
            r5.L$1 = r3
            r5.L$2 = r1
            r5.label = r2
            java.lang.Object r6 = r4.a(r6, r5)
            if (r6 != r0) goto L81
        L80:
            return r0
        L81:
            kotlinx.coroutines.internal.a r1 = r1.g()
            goto L63
        L86:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
