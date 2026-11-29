package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/y;", "Lkotlinx/coroutines/flow/g;", "downStream", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/y;Lkotlinx/coroutines/flow/g;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", f = "Delay.kt", l = {413}, m = "invokeSuspend")
final class FlowKt__DelayKt$timeoutInternal$1 extends SuspendLambda implements sf.d {
    final /* synthetic */ f $this_timeoutInternal;
    final /* synthetic */ long $timeout;
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1(long j2, f fVar, kotlin.coroutines.c<? super FlowKt__DelayKt$timeoutInternal$1> cVar) {
        super(3, cVar);
        this.$timeout = j2;
        this.$this_timeoutInternal = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009b -> B:32:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:31:0x009d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 != r3) goto L19
            long r4 = r10.J$0
            java.lang.Object r1 = r10.L$1
            kotlinx.coroutines.channels.u r1 = (kotlinx.coroutines.channels.u) r1
            java.lang.Object r6 = r10.L$0
            kotlinx.coroutines.flow.g r6 = (kotlinx.coroutines.flow.g) r6
            kotlin.d.b(r11)
            goto L9e
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L21:
            kotlin.d.b(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.y r11 = (kotlinx.coroutines.y) r11
            java.lang.Object r1 = r10.L$1
            kotlinx.coroutines.flow.g r1 = (kotlinx.coroutines.flow.g) r1
            long r4 = r10.$timeout
            int r6 = kotlin.time.b.c
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r9 = 0
            if (r8 < 0) goto L43
            int r4 = (int) r4
            r4 = r4 & r3
            if (r4 != 0) goto L3c
            goto L43
        L3c:
            int r5 = (int) r6
            r5 = r5 & r3
            int r4 = r4 - r5
            if (r8 >= 0) goto L4c
            int r4 = -r4
            goto L4c
        L43:
            if (r8 >= 0) goto L47
            r4 = -1
            goto L4c
        L47:
            if (r8 != 0) goto L4b
            r4 = r9
            goto L4c
        L4b:
            r4 = r3
        L4c:
            if (r4 <= 0) goto La9
            kotlinx.coroutines.flow.f r4 = r10.$this_timeoutInternal
            kotlinx.coroutines.flow.f r4 = kotlinx.coroutines.flow.h.b(r4)
            boolean r5 = r4 instanceof kotlinx.coroutines.flow.internal.d
            if (r5 == 0) goto L5c
            r5 = r4
            kotlinx.coroutines.flow.internal.d r5 = (kotlinx.coroutines.flow.internal.d) r5
            goto L5d
        L5c:
            r5 = r2
        L5d:
            if (r5 != 0) goto L66
            kotlinx.coroutines.flow.internal.g r5 = new kotlinx.coroutines.flow.internal.g
            r6 = 14
            r5.<init>(r4, r9, r2, r6)
        L66:
            kotlinx.coroutines.channels.r r11 = r5.f(r11)
            long r4 = r10.$timeout
            r6 = r1
            r1 = r11
        L6e:
            kotlinx.coroutines.selects.e r11 = new kotlinx.coroutines.selects.e
            kotlin.coroutines.i r7 = r10.getContext()
            r11.<init>(r7)
            cb.a r7 = r1.m()
            kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1 r8 = new kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1
            r8.<init>(r6, r2)
            r11.j(r7, r8)
            kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2 r7 = new kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2
            r7.<init>(r4, r2)
            long r8 = kotlinx.coroutines.a0.u(r4)
            kotlinx.coroutines.selects.b.a(r11, r8, r7)
            r10.L$0 = r6
            r10.L$1 = r1
            r10.J$0 = r4
            r10.label = r3
            java.lang.Object r11 = r11.g(r10)
            if (r11 != r0) goto L9e
            return r0
        L9e:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L6e
            kotlin.n r10 = kotlin.n.f10928a
            return r10
        La9:
            kotlinx.coroutines.TimeoutCancellationException r10 = new kotlinx.coroutines.TimeoutCancellationException
            java.lang.String r11 = "Timed out immediately"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // sf.d
    public final Object invoke(kotlinx.coroutines.y yVar, g gVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        FlowKt__DelayKt$timeoutInternal$1 flowKt__DelayKt$timeoutInternal$1 = new FlowKt__DelayKt$timeoutInternal$1(this.$timeout, this.$this_timeoutInternal, cVar);
        flowKt__DelayKt$timeoutInternal$1.L$0 = yVar;
        flowKt__DelayKt$timeoutInternal$1.L$1 = gVar;
        return flowKt__DelayKt$timeoutInternal$1.invokeSuspend(kotlin.n.f10928a);
    }
}
