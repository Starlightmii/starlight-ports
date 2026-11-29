package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.A8;
import com.oplus.systemui.plugins.r8.AbstractC0170f6;
import com.oplus.systemui.plugins.r8.AbstractC0302k;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.C0042ah;
import com.oplus.systemui.plugins.r8.C0059b6;
import com.oplus.systemui.plugins.r8.C0234he;
import com.oplus.systemui.plugins.r8.C0294jj;
import com.oplus.systemui.plugins.r8.C0667x1;
import com.oplus.systemui.plugins.r8.Cm;
import com.oplus.systemui.plugins.r8.InterfaceC0087c6;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Lm;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.Rm;
import com.oplus.systemui.plugins.r8.Sl;
import com.oplus.systemui.plugins.r8.Ta;
import com.oplus.systemui.plugins.r8.Tl;
import com.oplus.systemui.plugins.r8.fr;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final Object a(Qa qa, Function2 function2, Continuation continuation) {
        int i = Ta.a;
        Object objL = g(qa, new FlowKt__MergeKt$mapLatest$1(function2, null)).v(EmptyCoroutineContext.INSTANCE, 0, BufferOverflow.b).l(C0042ah.b, continuation);
        if (objL != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objL = Unit.a;
        }
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.a;
    }

    public static final Qa b(k kVar) {
        return new kotlinx.coroutines.flow.internal.f(new FlowKt__DelayKt$debounceInternal$1(new Function1<Object, Long>() { // from class: kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2
            final /* synthetic */ long $timeoutMillis = 100;

            @Override // kotlin.jvm.functions.Function1
            public final Long invoke(Object obj) {
                return Long.valueOf(this.$timeoutMillis);
            }
        }, kVar, null));
    }

    public static final Qa c(Qa qa) {
        Function1 function1 = e.a;
        return qa instanceof Lm ? qa : e.a(qa, e.a, e.b);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:13:0x0037, B:24:0x0060, B:28:0x0075, B:30:0x007d, B:20:0x0055, B:23:0x005c), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r2.a(r10, r0) == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.oplus.systemui.plugins.r8.c6, com.oplus.systemui.plugins.r8.nj] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.oplus.systemui.plugins.r8.nj] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.oplus.systemui.plugins.r8.nj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008f -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(com.oplus.systemui.plugins.r8.Ra r7, com.oplus.systemui.plugins.r8.InterfaceC0087c6 r8, boolean r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L13
            r0 = r10
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = (kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1 r0 = new kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L59
            if (r2 == r5) goto L47
            if (r2 != r4) goto L3f
            boolean r9 = r0.Z$0
            java.lang.Object r7 = r0.L$2
            com.oplus.systemui.plugins.r8.p3 r7 = (com.oplus.systemui.plugins.r8.C0446p3) r7
            java.lang.Object r8 = r0.L$1
            com.oplus.systemui.plugins.r8.nj r8 = (com.oplus.systemui.plugins.r8.InterfaceC0406nj) r8
            java.lang.Object r2 = r0.L$0
            com.oplus.systemui.plugins.r8.Ra r2 = (com.oplus.systemui.plugins.r8.Ra) r2
            kotlin.b.b(r10)     // Catch: java.lang.Throwable -> L3d
        L3a:
            r10 = r7
            r7 = r2
            goto L60
        L3d:
            r7 = move-exception
            goto L9a
        L3f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L47:
            boolean r9 = r0.Z$0
            java.lang.Object r7 = r0.L$2
            com.oplus.systemui.plugins.r8.p3 r7 = (com.oplus.systemui.plugins.r8.C0446p3) r7
            java.lang.Object r8 = r0.L$1
            com.oplus.systemui.plugins.r8.nj r8 = (com.oplus.systemui.plugins.r8.InterfaceC0406nj) r8
            java.lang.Object r2 = r0.L$0
            com.oplus.systemui.plugins.r8.Ra r2 = (com.oplus.systemui.plugins.r8.Ra) r2
            kotlin.b.b(r10)     // Catch: java.lang.Throwable -> L3d
            goto L75
        L59:
            kotlin.b.b(r10)
            com.oplus.systemui.plugins.r8.p3 r10 = r8.iterator()     // Catch: java.lang.Throwable -> L3d
        L60:
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L3d
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L3d
            r0.L$2 = r10     // Catch: java.lang.Throwable -> L3d
            r0.Z$0 = r9     // Catch: java.lang.Throwable -> L3d
            r0.label = r5     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r2 = r10.b(r0)     // Catch: java.lang.Throwable -> L3d
            if (r2 != r1) goto L71
            goto L91
        L71:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L75:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L3d
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L3d
            if (r10 == 0) goto L92
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L3d
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L3d
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L3d
            r0.L$2 = r7     // Catch: java.lang.Throwable -> L3d
            r0.Z$0 = r9     // Catch: java.lang.Throwable -> L3d
            r0.label = r4     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L3d
            if (r10 != r1) goto L3a
        L91:
            return r1
        L92:
            if (r9 == 0) goto L97
            r8.b(r3)
        L97:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L9a:
            throw r7     // Catch: java.lang.Throwable -> L9b
        L9b:
            r10 = move-exception
            if (r9 == 0) goto Lb4
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto La5
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        La5:
            if (r3 != 0) goto Lb1
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        Lb1:
            r8.b(r3)
        Lb4:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.c.d(com.oplus.systemui.plugins.r8.Ra, com.oplus.systemui.plugins.r8.c6, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.oplus.systemui.plugins.r8.i0] */
    public static final Object e(Rm rm, Function2 function2, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        Function2 function3;
        Ref.ObjectRef objectRef;
        AbortFlowException e;
        g gVar;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) continuationImpl;
            int i = flowKt__ReduceKt$first$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$first$3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = flowKt__ReduceKt$first$3.label;
        ?? r3 = fr.p;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = r3;
            g gVar2 = new g(function2, objectRef2);
            try {
                flowKt__ReduceKt$first$3.L$0 = function2;
                flowKt__ReduceKt$first$3.L$1 = objectRef2;
                flowKt__ReduceKt$first$3.L$2 = gVar2;
                flowKt__ReduceKt$first$3.label = 1;
                rm.getClass();
                if (l.h(rm, gVar2, flowKt__ReduceKt$first$3) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function3 = function2;
                objectRef = objectRef2;
            } catch (AbortFlowException e2) {
                function3 = function2;
                objectRef = objectRef2;
                e = e2;
                gVar = gVar2;
                if (e.b != gVar) {
                    throw e;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = (g) flowKt__ReduceKt$first$3.L$2;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$first$3.L$1;
            function3 = (Function2) flowKt__ReduceKt$first$3.L$0;
            try {
                kotlin.b.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                if (e.b != gVar) {
                    throw e;
                }
            }
        }
        T t = objectRef.element;
        if (t != r3) {
            return t;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + function3);
    }

    public static final C0294jj f(Qa qa, InterfaceC0172f8 interfaceC0172f8, Tl tl, Object obj) {
        C0667x1 c0667x1;
        AbstractC0170f6 abstractC0170f6;
        Qa qaB;
        int i = 22;
        InterfaceC0087c6.a.getClass();
        C0059b6 c0059b6 = C0059b6.a;
        if (!(qa instanceof AbstractC0170f6) || (qaB = (abstractC0170f6 = (AbstractC0170f6) qa).b()) == null) {
            c0667x1 = new C0667x1(i, qa, EmptyCoroutineContext.INSTANCE);
        } else {
            if (abstractC0170f6.c != -3) {
            }
            c0667x1 = new C0667x1(i, qaB, abstractC0170f6.b);
        }
        p pVarA = AbstractC0423o8.a(obj);
        CoroutineStart coroutineStart = Intrinsics.areEqual(tl, Sl.a) ? CoroutineStart.b : CoroutineStart.e;
        FlowKt__ShareKt$launchSharing$1 flowKt__ShareKt$launchSharing$1 = new FlowKt__ShareKt$launchSharing$1(tl, (Qa) c0667x1.c, pVarA, obj, null);
        CoroutineContext coroutineContextA = kotlinx.coroutines.b.a(interfaceC0172f8.d(), (CoroutineContext) c0667x1.d, true);
        A8 a8 = R8.b;
        if (coroutineContextA != a8 && coroutineContextA.get(ContinuationInterceptor.Key) == null) {
            coroutineContextA = coroutineContextA.plus(a8);
        }
        AbstractC0302k c0234he = coroutineStart == CoroutineStart.c ? new C0234he(coroutineContextA, flowKt__ShareKt$launchSharing$1) : new Cm(coroutineContextA, true);
        c0234he.R(coroutineStart, c0234he, flowKt__ShareKt$launchSharing$1);
        return new C0294jj(pVarA);
    }

    public static final kotlinx.coroutines.flow.internal.c g(Qa qa, Function3 function3) {
        int i = Ta.a;
        return new kotlinx.coroutines.flow.internal.c(function3, qa, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.b);
    }
}
