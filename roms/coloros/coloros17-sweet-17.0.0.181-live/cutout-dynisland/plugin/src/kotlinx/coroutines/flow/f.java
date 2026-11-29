package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Ra {
    public final /* synthetic */ Ref.BooleanRef b;
    public final /* synthetic */ Ra c;
    public final /* synthetic */ Function2 d;

    public f(Ref.BooleanRef booleanRef, Ra ra, Function2 function2) {
        this.b = booleanRef;
        this.c = ra;
        this.d = function2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r6.c.a(r7, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        if (r6.c.a(r7, r0) == r1) goto L32;
     */
    @Override // com.oplus.systemui.plugins.r8.Ra
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            if (r0 == 0) goto L13
            r0 = r8
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L45
            if (r2 == r5) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.b.b(r8)
            goto L89
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r7 = r0.L$1
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.flow.f r6 = (kotlinx.coroutines.flow.f) r6
            kotlin.b.b(r8)
            goto L6d
        L41:
            kotlin.b.b(r8)
            goto L59
        L45:
            kotlin.b.b(r8)
            kotlin.jvm.internal.Ref$BooleanRef r8 = r6.b
            boolean r8 = r8.element
            if (r8 == 0) goto L5c
            r0.label = r5
            com.oplus.systemui.plugins.r8.Ra r6 = r6.c
            java.lang.Object r6 = r6.a(r7, r0)
            if (r6 != r1) goto L59
            goto L88
        L59:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L5c:
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            kotlin.jvm.functions.Function2 r8 = r6.d
            kotlinx.coroutines.flow.StartedWhileSubscribed$command$2 r8 = (kotlinx.coroutines.flow.StartedWhileSubscribed$command$2) r8
            java.lang.Object r8 = r8.invoke(r7, r0)
            if (r8 != r1) goto L6d
            goto L88
        L6d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L8c
            kotlin.jvm.internal.Ref$BooleanRef r8 = r6.b
            r8.element = r5
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.label = r3
            com.oplus.systemui.plugins.r8.Ra r6 = r6.c
            java.lang.Object r6 = r6.a(r7, r0)
            if (r6 != r1) goto L89
        L88:
            return r1
        L89:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L8c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.f.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
