package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.Ra;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", i = {1, 2, 3}, l = {178, 180, 182, 183, 185}, m = "invokeSuspend", n = {"$this$transformLatest", "$this$transformLatest", "$this$transformLatest"}, s = {"L$0", "L$0", "L$0"})
final class StartedWhileSubscribed$command$1 extends SuspendLambda implements Function3<Ra, Integer, Continuation<? super Unit>, Object> {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartedWhileSubscribed$command$1(o oVar, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oVar;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Ra ra, Integer num, Continuation<? super Unit> continuation) {
        int iIntValue = num.intValue();
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this.this$0, continuation);
        startedWhileSubscribed$command$1.L$0 = ra;
        startedWhileSubscribed$command$1.I$0 = iIntValue;
        return startedWhileSubscribed$command$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0077 A[PHI: r1
      0x0077: PHI (r1v4 com.oplus.systemui.plugins.r8.Ra) = (r1v3 com.oplus.systemui.plugins.r8.Ra), (r1v9 com.oplus.systemui.plugins.r8.Ra) binds: [B:25:0x0074, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r1.a(r8, r7) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
    
        if (r1.a(r8, r7) == r0) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L3c
            if (r1 == r6) goto L38
            if (r1 == r5) goto L30
            if (r1 == r4) goto L28
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            goto L38
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L20:
            java.lang.Object r1 = r7.L$0
            com.oplus.systemui.plugins.r8.Ra r1 = (com.oplus.systemui.plugins.r8.Ra) r1
            kotlin.b.b(r8)
            goto L8c
        L28:
            java.lang.Object r1 = r7.L$0
            com.oplus.systemui.plugins.r8.Ra r1 = (com.oplus.systemui.plugins.r8.Ra) r1
            kotlin.b.b(r8)
            goto L77
        L30:
            java.lang.Object r1 = r7.L$0
            com.oplus.systemui.plugins.r8.Ra r1 = (com.oplus.systemui.plugins.r8.Ra) r1
            kotlin.b.b(r8)
            goto L65
        L38:
            kotlin.b.b(r8)
            goto L9a
        L3c:
            kotlin.b.b(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            com.oplus.systemui.plugins.r8.Ra r1 = (com.oplus.systemui.plugins.r8.Ra) r1
            int r8 = r7.I$0
            if (r8 <= 0) goto L53
            kotlinx.coroutines.flow.SharingCommand r8 = kotlinx.coroutines.flow.SharingCommand.b
            r7.label = r6
            java.lang.Object r7 = r1.a(r8, r7)
            if (r7 != r0) goto L9a
            goto L99
        L53:
            kotlinx.coroutines.flow.o r8 = r7.this$0
            r8.getClass()
            r7.L$0 = r1
            r7.label = r5
            r5 = 0
            java.lang.Object r8 = com.oplus.systemui.plugins.r8.G8.a(r5, r7)
            if (r8 != r0) goto L65
            goto L99
        L65:
            kotlinx.coroutines.flow.o r8 = r7.this$0
            r8.getClass()
            kotlinx.coroutines.flow.SharingCommand r8 = kotlinx.coroutines.flow.SharingCommand.c
            r7.L$0 = r1
            r7.label = r4
            java.lang.Object r8 = r1.a(r8, r7)
            if (r8 != r0) goto L77
            goto L99
        L77:
            kotlinx.coroutines.flow.o r8 = r7.this$0
            r8.getClass()
            r7.L$0 = r1
            r7.label = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r8 = com.oplus.systemui.plugins.r8.G8.a(r3, r7)
            if (r8 != r0) goto L8c
            goto L99
        L8c:
            kotlinx.coroutines.flow.SharingCommand r8 = kotlinx.coroutines.flow.SharingCommand.d
            r3 = 0
            r7.L$0 = r3
            r7.label = r2
            java.lang.Object r7 = r1.a(r8, r7)
            if (r7 != r0) goto L9a
        L99:
            return r0
        L9a:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StartedWhileSubscribed$command$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
