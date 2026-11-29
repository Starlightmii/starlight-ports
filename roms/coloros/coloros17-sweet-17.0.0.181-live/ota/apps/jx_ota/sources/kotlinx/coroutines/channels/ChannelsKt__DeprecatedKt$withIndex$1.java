package kotlinx.coroutines.channels;

import com.heytap.msp.okipc.Constants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"E", "Lkotlinx/coroutines/channels/s;", "Lkotlin/collections/w;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/channels/s;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", f = "Deprecated.kt", l = {400, Constants.STATUS_ERROR_BUNDLE}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$withIndex$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ u $this_withIndex;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$withIndex$1(u uVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.$this_withIndex = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ChannelsKt__DeprecatedKt$withIndex$1 channelsKt__DeprecatedKt$withIndex$1 = new ChannelsKt__DeprecatedKt$withIndex$1(this.$this_withIndex, cVar);
        channelsKt__DeprecatedKt$withIndex$1.L$0 = obj;
        return channelsKt__DeprecatedKt$withIndex$1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0051  */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007e -> B:11:0x0042). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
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
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L34
            if (r1 == r2) goto L26
            if (r1 != r3) goto L1e
            int r1 = r10.I$0
            java.lang.Object r4 = r10.L$1
            kotlinx.coroutines.channels.d r4 = (kotlinx.coroutines.channels.d) r4
            java.lang.Object r5 = r10.L$0
            kotlinx.coroutines.channels.s r5 = (kotlinx.coroutines.channels.s) r5
            kotlin.d.b(r11)
            r11 = r5
            r8 = r4
            r4 = r1
            r1 = r8
            goto L42
        L1e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L26:
            int r1 = r10.I$0
            java.lang.Object r4 = r10.L$1
            kotlinx.coroutines.channels.d r4 = (kotlinx.coroutines.channels.d) r4
            java.lang.Object r5 = r10.L$0
            kotlinx.coroutines.channels.s r5 = (kotlinx.coroutines.channels.s) r5
            kotlin.d.b(r11)
            goto L57
        L34:
            kotlin.d.b(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.channels.s r11 = (kotlinx.coroutines.channels.s) r11
            kotlinx.coroutines.channels.u r1 = r10.$this_withIndex
            kotlinx.coroutines.channels.d r1 = r1.iterator()
            r4 = 0
        L42:
            r10.L$0 = r11
            r10.L$1 = r1
            r10.I$0 = r4
            r10.label = r2
            java.lang.Object r5 = r1.a(r10)
            if (r5 != r0) goto L51
            return r0
        L51:
            r8 = r5
            r5 = r11
            r11 = r8
            r9 = r4
            r4 = r1
            r1 = r9
        L57:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L82
            java.lang.Object r11 = r4.c()
            kotlin.collections.w r6 = new kotlin.collections.w
            int r7 = r1 + 1
            r6.<init>(r1, r11)
            r10.L$0 = r5
            r10.L$1 = r4
            r10.I$0 = r7
            r10.label = r3
            r11 = r5
            kotlinx.coroutines.channels.i r11 = (kotlinx.coroutines.channels.i) r11
            kotlinx.coroutines.channels.e r11 = r11.d
            java.lang.Object r11 = r11.v(r6, r10)
            if (r11 != r0) goto L7e
            return r0
        L7e:
            r1 = r4
            r11 = r5
            r4 = r7
            goto L42
        L82:
            kotlin.n r10 = kotlin.n.f10928a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // sf.c
    public final Object invoke(s sVar, kotlin.coroutines.c cVar) {
        return ((ChannelsKt__DeprecatedKt$withIndex$1) create(sVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
