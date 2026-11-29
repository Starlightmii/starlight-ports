package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/s;", "Lkotlin/n;", "<anonymous>", "(Lkotlinx/coroutines/channels/s;)V"}, k = 3, mv = {2, 0, 0})
@nf.c(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1", f = "Deprecated.kt", l = {284, 285}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$take$1 extends SuspendLambda implements sf.c {
    final /* synthetic */ int $n;
    final /* synthetic */ u $this_take;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$take$1(int i9, u uVar, kotlin.coroutines.c cVar) {
        super(2, cVar);
        this.$n = i9;
        this.$this_take = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<kotlin.n> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ChannelsKt__DeprecatedKt$take$1 channelsKt__DeprecatedKt$take$1 = new ChannelsKt__DeprecatedKt$take$1(this.$n, this.$this_take, cVar);
        channelsKt__DeprecatedKt$take$1.L$0 = obj;
        return channelsKt__DeprecatedKt$take$1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        if (r1 == 0) goto L27;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0076 -> B:7:0x001b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            kotlin.n r2 = kotlin.n.f10928a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L33
            if (r1 == r4) goto L25
            if (r1 != r3) goto L1d
            int r1 = r9.I$0
            java.lang.Object r5 = r9.L$1
            kotlinx.coroutines.channels.d r5 = (kotlinx.coroutines.channels.d) r5
            java.lang.Object r6 = r9.L$0
            kotlinx.coroutines.channels.s r6 = (kotlinx.coroutines.channels.s) r6
            kotlin.d.b(r10)
        L1b:
            r10 = r6
            goto L79
        L1d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L25:
            int r1 = r9.I$0
            java.lang.Object r5 = r9.L$1
            kotlinx.coroutines.channels.d r5 = (kotlinx.coroutines.channels.d) r5
            java.lang.Object r6 = r9.L$0
            kotlinx.coroutines.channels.s r6 = (kotlinx.coroutines.channels.s) r6
            kotlin.d.b(r10)
            goto L59
        L33:
            kotlin.d.b(r10)
            java.lang.Object r10 = r9.L$0
            kotlinx.coroutines.channels.s r10 = (kotlinx.coroutines.channels.s) r10
            int r1 = r9.$n
            if (r1 != 0) goto L3f
            return r2
        L3f:
            if (r1 < 0) goto L7e
            kotlinx.coroutines.channels.u r5 = r9.$this_take
            kotlinx.coroutines.channels.d r5 = r5.iterator()
        L47:
            r9.L$0 = r10
            r9.L$1 = r5
            r9.I$0 = r1
            r9.label = r4
            java.lang.Object r6 = r5.a(r9)
            if (r6 != r0) goto L56
            return r0
        L56:
            r8 = r6
            r6 = r10
            r10 = r8
        L59:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L7d
            java.lang.Object r10 = r5.c()
            r9.L$0 = r6
            r9.L$1 = r5
            r9.I$0 = r1
            r9.label = r3
            r7 = r6
            kotlinx.coroutines.channels.i r7 = (kotlinx.coroutines.channels.i) r7
            kotlinx.coroutines.channels.e r7 = r7.d
            java.lang.Object r10 = r7.v(r10, r9)
            if (r10 != r0) goto L1b
            return r0
        L79:
            int r1 = r1 + (-1)
            if (r1 != 0) goto L47
        L7d:
            return r2
        L7e:
            java.lang.String r9 = "Requested element count "
            java.lang.String r10 = " is less than zero."
            java.lang.String r9 = androidx.view.e.h(r1, r9, r10)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$take$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // sf.c
    public final Object invoke(s sVar, kotlin.coroutines.c cVar) {
        return ((ChannelsKt__DeprecatedKt$take$1) create(sVar, cVar)).invokeSuspend(kotlin.n.f10928a);
    }
}
