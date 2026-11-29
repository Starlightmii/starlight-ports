package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.Ra;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPSectionViewModel$hasLyricFlow$3", f = "MPSectionViewModel.kt", i = {0}, l = {425, 426, 428}, m = "invokeSuspend", n = {"$this$transformLatest"}, s = {"L$0"})
final class MPSectionViewModel$hasLyricFlow$3 extends SuspendLambda implements Function3<Ra, List<? extends com.oplus.systemui.plugins.shared.data.media.model.r>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Ra ra, List<? extends com.oplus.systemui.plugins.shared.data.media.model.r> list, Continuation<? super Unit> continuation) {
        MPSectionViewModel$hasLyricFlow$3 mPSectionViewModel$hasLyricFlow$3 = new MPSectionViewModel$hasLyricFlow$3(3, continuation);
        mPSectionViewModel$hasLyricFlow$3.L$0 = ra;
        mPSectionViewModel$hasLyricFlow$3.L$1 = list;
        return mPSectionViewModel$hasLyricFlow$3.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r1.a(r8, r7) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r1.a(r8, r7) == r0) goto L27;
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
            r2 = 0
            r3 = 0
            r4 = 2
            r5 = 3
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r5) goto L14
            goto L1c
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1c:
            kotlin.b.b(r8)
            goto L6e
        L20:
            java.lang.Object r1 = r7.L$0
            com.oplus.systemui.plugins.r8.Ra r1 = (com.oplus.systemui.plugins.r8.Ra) r1
            kotlin.b.b(r8)
            goto L43
        L28:
            kotlin.b.b(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            com.oplus.systemui.plugins.r8.Ra r1 = (com.oplus.systemui.plugins.r8.Ra) r1
            java.lang.Object r8 = r7.L$1
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L52
            r7.L$0 = r1
            r7.label = r6
            r5 = 300(0x12c, double:1.48E-321)
            java.lang.Object r8 = com.oplus.systemui.plugins.r8.G8.a(r5, r7)
            if (r8 != r0) goto L43
            goto L6d
        L43:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r7.L$0 = r2
            r7.label = r4
            java.lang.Object r7 = r1.a(r8, r7)
            if (r7 != r0) goto L6e
            goto L6d
        L52:
            boolean r4 = r8.isEmpty()
            if (r4 != 0) goto L5f
            int r8 = r8.size()
            if (r8 <= r5) goto L5f
            r3 = r6
        L5f:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r7.L$0 = r2
            r7.label = r5
            java.lang.Object r7 = r1.a(r8, r7)
            if (r7 != r0) goto L6e
        L6d:
            return r0
        L6e:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.shared.template.section.media.MPSectionViewModel$hasLyricFlow$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
