package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {221, 426}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "timeoutMillis", "downstream", "values", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements Function3<InterfaceC0172f8, Ra, Continuation<? super Unit>, Object> {
    final /* synthetic */ Qa $this_debounceInternal;
    final /* synthetic */ Function1<Object, Long> $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1(Function1 function1, Qa qa, Continuation continuation) {
        super(3, continuation);
        this.$timeoutMillisSelector = function1;
        this.$this_debounceInternal = qa;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Ra ra, Continuation<? super Unit> continuation) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, continuation);
        flowKt__DelayKt$debounceInternal$1.L$0 = interfaceC0172f8;
        flowKt__DelayKt$debounceInternal$1.L$1 = ra;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0095  */
    /* JADX WARN: Code duplicated, block: B:22:0x009b  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8 A[PHI: r2 r7 r8 r9
      0x00c8: PHI (r2v8 kotlin.jvm.internal.Ref$LongRef) = 
      (r2v10 kotlin.jvm.internal.Ref$LongRef)
      (r2v13 kotlin.jvm.internal.Ref$LongRef)
      (r2v13 kotlin.jvm.internal.Ref$LongRef)
     binds: [B:32:0x00c6, B:19:0x0093, B:25:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r7v2 kotlin.jvm.internal.Ref$ObjectRef) = 
      (r7v12 kotlin.jvm.internal.Ref$ObjectRef)
      (r7v13 kotlin.jvm.internal.Ref$ObjectRef)
      (r7v13 kotlin.jvm.internal.Ref$ObjectRef)
     binds: [B:32:0x00c6, B:19:0x0093, B:25:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r8v2 ??) = (r8v12 ??), (r8v13 ??), (r8v14 ??) binds: [B:32:0x00c6, B:19:0x0093, B:25:0x00ae] A[DONT_GENERATE, DONT_INLINE]
      0x00c8: PHI (r9v5 com.oplus.systemui.plugins.r8.Ra) = 
      (r9v6 com.oplus.systemui.plugins.r8.Ra)
      (r9v7 com.oplus.systemui.plugins.r8.Ra)
      (r9v7 com.oplus.systemui.plugins.r8.Ra)
     binds: [B:32:0x00c6, B:19:0x0093, B:25:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:41:0x0128  */
    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.oplus.systemui.plugins.r8.nj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
