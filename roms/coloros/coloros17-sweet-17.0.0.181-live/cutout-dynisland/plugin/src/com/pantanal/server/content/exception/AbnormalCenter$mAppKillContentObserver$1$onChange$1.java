package com.pantanal.server.content.exception;

import android.net.Uri;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.pantanal.server.content.exception.AbnormalCenter$mAppKillContentObserver$1$onChange$1", f = "AbnormalCenter.kt", i = {1}, l = {35, 38}, m = "invokeSuspend", n = {"serviceIds"}, s = {"L$0"})
final class AbnormalCenter$mAppKillContentObserver$1$onChange$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Uri $uri;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbnormalCenter$mAppKillContentObserver$1$onChange$1(Uri uri, Continuation continuation) {
        super(2, continuation);
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AbnormalCenter$mAppKillContentObserver$1$onChange$1(this.$uri, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((AbnormalCenter$mAppKillContentObserver$1$onChange$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.b.b(r7)
            goto L4e
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            kotlin.b.b(r7)
            goto L38
        L23:
            kotlin.b.b(r7)
            com.oplus.systemui.plugins.r8.v8 r7 = com.oplus.systemui.plugins.r8.R8.c
            com.pantanal.server.content.exception.AbnormalCenter$mAppKillContentObserver$1$onChange$1$serviceIds$1 r1 = new com.pantanal.server.content.exception.AbnormalCenter$mAppKillContentObserver$1$onChange$1$serviceIds$1
            android.net.Uri r5 = r6.$uri
            r1.<init>(r5, r2)
            r6.label = r4
            java.lang.Object r7 = kotlinx.coroutines.a.f(r7, r1, r6)
            if (r7 != r0) goto L38
            goto L4d
        L38:
            java.util.List r7 = (java.util.List) r7
            com.oplus.systemui.plugins.r8.v8 r1 = com.oplus.systemui.plugins.r8.R8.c
            com.pantanal.server.content.exception.AbnormalCenter$mAppKillContentObserver$1$onChange$1$timestamp$1 r4 = new com.pantanal.server.content.exception.AbnormalCenter$mAppKillContentObserver$1$onChange$1$timestamp$1
            android.net.Uri r5 = r6.$uri
            r4.<init>(r5, r2)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.a.f(r1, r4, r6)
            if (r7 != r0) goto L4e
        L4d:
            return r0
        L4e:
            java.lang.Number r7 = (java.lang.Number) r7
            r7.longValue()
            com.pantanal.server.content.exception.b r6 = com.pantanal.server.content.exception.b.c
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pantanal.server.content.exception.AbnormalCenter$mAppKillContentObserver$1$onChange$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
