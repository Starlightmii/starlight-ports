package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/s;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/channels/s;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", l = {241, 242, 242}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filterIndexed$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ sf.d $predicate;
    final /* synthetic */ u $this_filterIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$filterIndexed$1(u uVar, sf.d dVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.$this_filterIndexed = uVar;
        this.$predicate = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ChannelsKt__DeprecatedKt$filterIndexed$1 channelsKt__DeprecatedKt$filterIndexed$1 = new ChannelsKt__DeprecatedKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, cVar);
        channelsKt__DeprecatedKt$filterIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filterIndexed$1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0069 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0072  */
    /* JADX WARN: Code duplicated, block: B:20:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0090  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 1
            r3 = 0
            r4 = 3
            r5 = 2
            if (r1 == 0) goto L47
            if (r1 == r2) goto L39
            if (r1 == r5) goto L26
            if (r1 != r4) goto L1e
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$1
            kotlinx.coroutines.channels.d r6 = (kotlinx.coroutines.channels.d) r6
            java.lang.Object r7 = r12.L$0
            kotlinx.coroutines.channels.s r7 = (kotlinx.coroutines.channels.s) r7
            kotlin.d.b(r13)
            goto L59
        L1e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L26:
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$2
            java.lang.Object r7 = r12.L$1
            kotlinx.coroutines.channels.d r7 = (kotlinx.coroutines.channels.d) r7
            java.lang.Object r8 = r12.L$0
            kotlinx.coroutines.channels.s r8 = (kotlinx.coroutines.channels.s) r8
            kotlin.d.b(r13)
            r11 = r7
            r7 = r6
            r6 = r11
            goto L94
        L39:
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$1
            kotlinx.coroutines.channels.d r6 = (kotlinx.coroutines.channels.d) r6
            java.lang.Object r7 = r12.L$0
            kotlinx.coroutines.channels.s r7 = (kotlinx.coroutines.channels.s) r7
            kotlin.d.b(r13)
            goto L6a
        L47:
            kotlin.d.b(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.channels.s r13 = (kotlinx.coroutines.channels.s) r13
            kotlinx.coroutines.channels.u r1 = r12.$this_filterIndexed
            kotlinx.coroutines.channels.d r1 = r1.iterator()
            r6 = 0
            r7 = r13
            r11 = r6
            r6 = r1
            r1 = r11
        L59:
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r3
            r12.I$0 = r1
            r12.label = r2
            java.lang.Object r13 = r6.a(r12)
            if (r13 != r0) goto L6a
            return r0
        L6a:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lb4
            java.lang.Object r13 = r6.c()
            sf.d r8 = r12.$predicate
            int r9 = r1 + 1
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r1)
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r13
            r12.I$0 = r9
            r12.label = r5
            java.lang.Object r1 = r8.invoke(r10, r13, r12)
            if (r1 != r0) goto L90
            return r0
        L90:
            r8 = r7
            r7 = r13
            r13 = r1
            r1 = r9
        L94:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto Lb2
            r12.L$0 = r8
            r12.L$1 = r6
            r12.L$2 = r3
            r12.I$0 = r1
            r12.label = r4
            r13 = r8
            kotlinx.coroutines.channels.i r13 = (kotlinx.coroutines.channels.i) r13
            kotlinx.coroutines.channels.e r13 = r13.d
            java.lang.Object r13 = r13.v(r7, r12)
            if (r13 != r0) goto Lb2
            return r0
        Lb2:
            r7 = r8
            goto L59
        Lb4:
            kotlin.n r12 = kotlin.n.f10928a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // sf.c
    public final Object invoke(s sVar, kotlin.coroutines.c cVar) {
        return ((ChannelsKt__DeprecatedKt$filterIndexed$1) create(sVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
