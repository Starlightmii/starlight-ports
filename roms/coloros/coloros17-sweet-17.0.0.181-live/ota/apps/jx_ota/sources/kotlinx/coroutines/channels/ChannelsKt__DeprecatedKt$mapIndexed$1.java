package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lkotlinx/coroutines/channels/s;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/channels/s;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", l = {374, 375, 375}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$mapIndexed$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ u $this_mapIndexed;
    final /* synthetic */ sf.d $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$mapIndexed$1(u uVar, sf.d dVar, kotlin.coroutines.c<? super ChannelsKt__DeprecatedKt$mapIndexed$1> cVar) {
        super(2, cVar);
        this.$this_mapIndexed = uVar;
        this.$transform = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$1 = new ChannelsKt__DeprecatedKt$mapIndexed$1(this.$this_mapIndexed, this.$transform, cVar);
        channelsKt__DeprecatedKt$mapIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$mapIndexed$1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0065 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x0071  */
    /* JADX WARN: Code duplicated, block: B:21:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a9 -> B:13:0x0057). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 1
            r3 = 3
            r4 = 2
            if (r1 == 0) goto L46
            if (r1 == r2) goto L38
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$1
            kotlinx.coroutines.channels.d r5 = (kotlinx.coroutines.channels.d) r5
            java.lang.Object r6 = r11.L$0
            kotlinx.coroutines.channels.s r6 = (kotlinx.coroutines.channels.s) r6
            kotlin.d.b(r12)
            r12 = r6
            goto L57
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L26:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$2
            kotlinx.coroutines.channels.s r5 = (kotlinx.coroutines.channels.s) r5
            java.lang.Object r6 = r11.L$1
            kotlinx.coroutines.channels.d r6 = (kotlinx.coroutines.channels.d) r6
            java.lang.Object r7 = r11.L$0
            kotlinx.coroutines.channels.s r7 = (kotlinx.coroutines.channels.s) r7
            kotlin.d.b(r12)
            goto L93
        L38:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$1
            kotlinx.coroutines.channels.d r5 = (kotlinx.coroutines.channels.d) r5
            java.lang.Object r6 = r11.L$0
            kotlinx.coroutines.channels.s r6 = (kotlinx.coroutines.channels.s) r6
            kotlin.d.b(r12)
            goto L69
        L46:
            kotlin.d.b(r12)
            java.lang.Object r12 = r11.L$0
            kotlinx.coroutines.channels.s r12 = (kotlinx.coroutines.channels.s) r12
            kotlinx.coroutines.channels.u r1 = r11.$this_mapIndexed
            kotlinx.coroutines.channels.d r1 = r1.iterator()
            r5 = 0
            r10 = r5
            r5 = r1
            r1 = r10
        L57:
            r11.L$0 = r12
            r11.L$1 = r5
            r11.I$0 = r1
            r11.label = r2
            java.lang.Object r6 = r5.a(r11)
            if (r6 != r0) goto L66
            return r0
        L66:
            r10 = r6
            r6 = r12
            r12 = r10
        L69:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lac
            java.lang.Object r12 = r5.c()
            sf.d r7 = r11.$transform
            int r8 = r1 + 1
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r1)
            r11.L$0 = r6
            r11.L$1 = r5
            r11.L$2 = r6
            r11.I$0 = r8
            r11.label = r4
            java.lang.Object r12 = r7.invoke(r9, r12, r11)
            if (r12 != r0) goto L8f
            return r0
        L8f:
            r7 = r6
            r1 = r8
            r6 = r5
            r5 = r7
        L93:
            r11.L$0 = r7
            r11.L$1 = r6
            r8 = 0
            r11.L$2 = r8
            r11.I$0 = r1
            r11.label = r3
            kotlinx.coroutines.channels.i r5 = (kotlinx.coroutines.channels.i) r5
            kotlinx.coroutines.channels.e r5 = r5.d
            java.lang.Object r12 = r5.v(r12, r11)
            if (r12 != r0) goto La9
            return r0
        La9:
            r5 = r6
            r12 = r7
            goto L57
        Lac:
            kotlin.n r11 = kotlin.n.f10928a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // sf.c
    public final Object invoke(s sVar, kotlin.coroutines.c<? super kotlin.n> cVar) {
        return ((ChannelsKt__DeprecatedKt$mapIndexed$1) create(sVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
