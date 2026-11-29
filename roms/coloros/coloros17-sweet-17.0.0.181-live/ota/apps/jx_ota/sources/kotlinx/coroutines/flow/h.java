package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.internal.b f11079a = new com.google.gson.internal.b("NO_VALUE", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.b f11080b = new com.google.gson.internal.b("NONE", 2);
    public static final com.google.gson.internal.b c = new com.google.gson.internal.b("PENDING", 2);

    public static final void a(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static f b(f fVar) {
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        return fVar instanceof kotlinx.coroutines.flow.internal.o ? kotlinx.coroutines.flow.internal.b.b((kotlinx.coroutines.flow.internal.o) fVar, null, 0, bufferOverflow, 1) : new kotlinx.coroutines.flow.internal.g(fVar, 0, bufferOverflow, 2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0034, B:24:0x005d, B:28:0x0072, B:30:0x007a, B:20:0x0052, B:23:0x0059), top: B:44:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.channels.i, kotlinx.coroutines.channels.r] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.channels.u] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, kotlinx.coroutines.channels.u] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008c -> B:14:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(kotlinx.coroutines.flow.g r6, kotlinx.coroutines.channels.r r7, boolean r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__ChannelsKt$emitAllImpl$1
            if (r0 == 0) goto L13
            r0 = r9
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
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L56
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            boolean r8 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            kotlinx.coroutines.channels.d r6 = (kotlinx.coroutines.channels.d) r6
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.channels.u r7 = (kotlinx.coroutines.channels.u) r7
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.g r2 = (kotlinx.coroutines.flow.g) r2
            kotlin.d.b(r9)     // Catch: java.lang.Throwable -> L3a
        L37:
            r9 = r6
            r6 = r2
            goto L5d
        L3a:
            r6 = move-exception
            goto L98
        L3c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L44:
            boolean r8 = r0.Z$0
            java.lang.Object r6 = r0.L$2
            kotlinx.coroutines.channels.d r6 = (kotlinx.coroutines.channels.d) r6
            java.lang.Object r7 = r0.L$1
            kotlinx.coroutines.channels.u r7 = (kotlinx.coroutines.channels.u) r7
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.g r2 = (kotlinx.coroutines.flow.g) r2
            kotlin.d.b(r9)     // Catch: java.lang.Throwable -> L3a
            goto L72
        L56:
            kotlin.d.b(r9)
            kotlinx.coroutines.channels.d r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3a
        L5d:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L3a
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L3a
            r0.L$2 = r9     // Catch: java.lang.Throwable -> L3a
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L3a
            r0.label = r4     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r2 = r9.a(r0)     // Catch: java.lang.Throwable -> L3a
            if (r2 != r1) goto L6e
            return r1
        L6e:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L72:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3a
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3a
            if (r9 == 0) goto L8f
            java.lang.Object r9 = r6.c()     // Catch: java.lang.Throwable -> L3a
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L3a
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L3a
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L3a
            r0.Z$0 = r8     // Catch: java.lang.Throwable -> L3a
            r0.label = r3     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L3a
            if (r9 != r1) goto L37
            return r1
        L8f:
            if (r8 == 0) goto L95
            r6 = 0
            r7.b(r6)
        L95:
            kotlin.n r6 = kotlin.n.f10928a
            return r6
        L98:
            throw r6     // Catch: java.lang.Throwable -> L99
        L99:
            r9 = move-exception
            if (r8 == 0) goto L9f
            kotlinx.coroutines.channels.n.e(r7, r6)
        L9f:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.h.c(kotlinx.coroutines.flow.g, kotlinx.coroutines.channels.r, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.google.gson.internal.b] */
    public static final Object d(f fVar, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e3;
        g gVar;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) continuationImpl;
            int i9 = flowKt__ReduceKt$first$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$first$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$first$1.label;
        ?? r6 = kotlinx.coroutines.flow.internal.b.f11092b;
        if (i10 == 0) {
            kotlin.d.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = r6;
            g u0Var = new u0(ref$ObjectRef2);
            try {
                flowKt__ReduceKt$first$1.L$0 = ref$ObjectRef2;
                flowKt__ReduceKt$first$1.L$1 = u0Var;
                flowKt__ReduceKt$first$1.label = 1;
                if (fVar.collect(u0Var, flowKt__ReduceKt$first$1) != obj2) {
                    ref$ObjectRef = ref$ObjectRef2;
                    obj2 = ref$ObjectRef.element;
                    if (obj2 == r6) {
                        throw new NoSuchElementException("Expected at least one element");
                    }
                }
            } catch (AbortFlowException e10) {
                ref$ObjectRef = ref$ObjectRef2;
                e3 = e10;
                gVar = u0Var;
                if (e3.owner != gVar) {
                    throw e3;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = (u0) flowKt__ReduceKt$first$1.L$1;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$1.L$0;
            try {
                kotlin.d.b(obj);
            } catch (AbortFlowException e11) {
                e3 = e11;
                if (e3.owner != gVar) {
                    throw e3;
                }
            }
            obj2 = ref$ObjectRef.element;
            if (obj2 == r6) {
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x0073, please report this as an issue */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.google.gson.internal.b] */
    public static final Object e(kotlinx.coroutines.flow.internal.w wVar, sf.c cVar, ContinuationImpl continuationImpl) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        sf.c cVar2;
        Ref$ObjectRef ref$ObjectRef;
        AbortFlowException e3;
        v0 v0Var;
        if (continuationImpl instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) continuationImpl;
            int i9 = flowKt__ReduceKt$first$3.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(continuationImpl);
        }
        Object obj = flowKt__ReduceKt$first$3.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$first$3.label;
        ?? r6 = kotlinx.coroutines.flow.internal.b.f11092b;
        if (i10 == 0) {
            kotlin.d.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = r6;
            v0 v0Var2 = new v0(cVar, ref$ObjectRef2);
            try {
                flowKt__ReduceKt$first$3.L$0 = cVar;
                flowKt__ReduceKt$first$3.L$1 = ref$ObjectRef2;
                flowKt__ReduceKt$first$3.L$2 = v0Var2;
                flowKt__ReduceKt$first$3.label = 1;
                wVar.getClass();
                if (h2.k(wVar, v0Var2, flowKt__ReduceKt$first$3) != obj2) {
                    cVar2 = cVar;
                    ref$ObjectRef = ref$ObjectRef2;
                    obj2 = ref$ObjectRef.element;
                    if (obj2 == r6) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate " + cVar2);
                    }
                }
            } catch (AbortFlowException e10) {
                cVar2 = cVar;
                ref$ObjectRef = ref$ObjectRef2;
                e3 = e10;
                v0Var = v0Var2;
                if (e3.owner != v0Var) {
                    throw e3;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v0Var = (v0) flowKt__ReduceKt$first$3.L$2;
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$first$3.L$1;
            cVar2 = (sf.c) flowKt__ReduceKt$first$3.L$0;
            try {
                kotlin.d.b(obj);
            } catch (AbortFlowException e11) {
                e3 = e11;
                if (e3.owner != v0Var) {
                    throw e3;
                }
            }
            obj2 = ref$ObjectRef.element;
            if (obj2 == r6) {
                throw new NoSuchElementException("Expected at least one element matching the predicate " + cVar2);
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, com.google.gson.internal.b] */
    public static final Object f(f fVar, kotlin.coroutines.c cVar) {
        FlowKt__ReduceKt$single$1 flowKt__ReduceKt$single$1;
        Ref$ObjectRef ref$ObjectRef;
        if (cVar instanceof FlowKt__ReduceKt$single$1) {
            flowKt__ReduceKt$single$1 = (FlowKt__ReduceKt$single$1) cVar;
            int i9 = flowKt__ReduceKt$single$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$single$1.label = i9 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(cVar);
            }
        } else {
            flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(cVar);
        }
        Object obj = flowKt__ReduceKt$single$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = flowKt__ReduceKt$single$1.label;
        ?? r6 = kotlinx.coroutines.flow.internal.b.f11092b;
        if (i10 == 0) {
            kotlin.d.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = r6;
            g a1Var = new a1(ref$ObjectRef2);
            flowKt__ReduceKt$single$1.L$0 = ref$ObjectRef2;
            flowKt__ReduceKt$single$1.label = 1;
            if (fVar.collect(a1Var, flowKt__ReduceKt$single$1) != obj2) {
                ref$ObjectRef = ref$ObjectRef2;
            }
            return obj2;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$single$1.L$0;
        kotlin.d.b(obj);
        obj2 = ref$ObjectRef.element;
        if (obj2 == r6) {
            throw new NoSuchElementException("Flow is empty");
        }
        return obj2;
    }
}
