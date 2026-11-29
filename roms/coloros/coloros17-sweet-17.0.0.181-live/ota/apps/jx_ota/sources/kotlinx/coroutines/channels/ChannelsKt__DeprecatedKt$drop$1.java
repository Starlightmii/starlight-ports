package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/s;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/channels/s;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1", f = "Deprecated.kt", l = {194, 199, 200}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$drop$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ int $n;
    final /* synthetic */ u $this_drop;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$drop$1(int i9, u uVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.$n = i9;
        this.$this_drop = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ChannelsKt__DeprecatedKt$drop$1 channelsKt__DeprecatedKt$drop$1 = new ChannelsKt__DeprecatedKt$drop$1(this.$n, this.$this_drop, cVar);
        channelsKt__DeprecatedKt$drop$1.L$0 = obj;
        return channelsKt__DeprecatedKt$drop$1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005e -> B:20:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a2 -> B:8:0x001a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L3e
            if (r1 == r4) goto L30
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r8.L$1
            kotlinx.coroutines.channels.d r1 = (kotlinx.coroutines.channels.d) r1
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.channels.s r4 = (kotlinx.coroutines.channels.s) r4
            kotlin.d.b(r9)
        L1a:
            r9 = r4
            goto L77
        L1c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L24:
            java.lang.Object r1 = r8.L$1
            kotlinx.coroutines.channels.d r1 = (kotlinx.coroutines.channels.d) r1
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.channels.s r4 = (kotlinx.coroutines.channels.s) r4
            kotlin.d.b(r9)
            goto L87
        L30:
            int r1 = r8.I$0
            java.lang.Object r5 = r8.L$1
            kotlinx.coroutines.channels.d r5 = (kotlinx.coroutines.channels.d) r5
            java.lang.Object r6 = r8.L$0
            kotlinx.coroutines.channels.s r6 = (kotlinx.coroutines.channels.s) r6
            kotlin.d.b(r9)
            goto L61
        L3e:
            kotlin.d.b(r9)
            java.lang.Object r9 = r8.L$0
            kotlinx.coroutines.channels.s r9 = (kotlinx.coroutines.channels.s) r9
            int r1 = r8.$n
            if (r1 < 0) goto La8
            if (r1 <= 0) goto L71
            kotlinx.coroutines.channels.u r5 = r8.$this_drop
            kotlinx.coroutines.channels.d r5 = r5.iterator()
            r6 = r9
        L52:
            r8.L$0 = r6
            r8.L$1 = r5
            r8.I$0 = r1
            r8.label = r4
            java.lang.Object r9 = r5.a(r8)
            if (r9 != r0) goto L61
            return r0
        L61:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L70
            r5.c()
            int r1 = r1 + (-1)
            if (r1 != 0) goto L52
        L70:
            r9 = r6
        L71:
            kotlinx.coroutines.channels.u r1 = r8.$this_drop
            kotlinx.coroutines.channels.d r1 = r1.iterator()
        L77:
            r8.L$0 = r9
            r8.L$1 = r1
            r8.label = r3
            java.lang.Object r4 = r1.a(r8)
            if (r4 != r0) goto L84
            return r0
        L84:
            r7 = r4
            r4 = r9
            r9 = r7
        L87:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La5
            java.lang.Object r9 = r1.c()
            r8.L$0 = r4
            r8.L$1 = r1
            r8.label = r2
            r5 = r4
            kotlinx.coroutines.channels.i r5 = (kotlinx.coroutines.channels.i) r5
            kotlinx.coroutines.channels.e r5 = r5.d
            java.lang.Object r9 = r5.v(r9, r8)
            if (r9 != r0) goto L1a
            return r0
        La5:
            kotlin.n r8 = kotlin.n.f10928a
            return r8
        La8:
            java.lang.String r8 = "Requested element count "
            java.lang.String r9 = " is less than zero."
            java.lang.String r8 = androidx.view.e.h(r1, r8, r9)
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // sf.c
    public final Object invoke(s sVar, kotlin.coroutines.c cVar) {
        return ((ChannelsKt__DeprecatedKt$drop$1) create(sVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
