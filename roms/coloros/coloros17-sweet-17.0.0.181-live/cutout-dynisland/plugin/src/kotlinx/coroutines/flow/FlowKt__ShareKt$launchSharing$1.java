package kotlinx.coroutines.flow;

import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.r8.Kg;
import com.oplus.systemui.plugins.r8.Qa;
import com.oplus.systemui.plugins.r8.Tl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", i = {}, l = {214, 218, 219, 225}, m = "invokeSuspend", n = {}, s = {})
final class FlowKt__ShareKt$launchSharing$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $initialValue;
    final /* synthetic */ Kg $shared;
    final /* synthetic */ Tl $started;
    final /* synthetic */ Qa $upstream;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {
        /* synthetic */ int I$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
            return Boxing.boxBoolean(this.I$0 > 0);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2, reason: invalid class name */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass2 extends SuspendLambda implements Function2<SharingCommand, Continuation<? super Unit>, Object> {
        final /* synthetic */ Object $initialValue;
        final /* synthetic */ Kg $shared;
        final /* synthetic */ Qa $upstream;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Qa qa, Kg kg, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$upstream = qa;
            this.$shared = kg;
            this.$initialValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$upstream, this.$shared, this.$initialValue, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SharingCommand sharingCommand, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(sharingCommand, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.b.b(obj);
                int iOrdinal = ((SharingCommand) this.L$0).ordinal();
                if (iOrdinal == 0) {
                    Qa qa = this.$upstream;
                    Kg kg = this.$shared;
                    this.label = 1;
                    if (qa.l(kg, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (iOrdinal == 2) {
                    Object obj2 = this.$initialValue;
                    if (obj2 == AbstractC0324kl.s) {
                        this.$shared.n();
                    } else {
                        this.$shared.o(obj2);
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ShareKt$launchSharing$1(Tl tl, Qa qa, Kg kg, Object obj, Continuation continuation) {
        super(2, continuation);
        this.$started = tl;
        this.$upstream = qa;
        this.$shared = kg;
        this.$initialValue = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FlowKt__ShareKt$launchSharing$1(this.$started, this.$upstream, this.$shared, this.$initialValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((FlowKt__ShareKt$launchSharing$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (r8.l(r1, r7) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r8.l(r1, r7) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if (kotlinx.coroutines.flow.c.a(r8, r1, r7) == r0) goto L28;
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
            r2 = 4
            r3 = 3
            r4 = 1
            r5 = 2
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r5) goto L1d
            if (r1 == r3) goto L21
            if (r1 != r2) goto L15
            goto L21
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1d:
            kotlin.b.b(r8)
            goto L56
        L21:
            kotlin.b.b(r8)
            goto L87
        L25:
            kotlin.b.b(r8)
            com.oplus.systemui.plugins.r8.Tl r8 = r7.$started
            com.oplus.systemui.plugins.r8.z8 r1 = com.oplus.systemui.plugins.r8.Sl.a
            if (r8 != r1) goto L3b
            com.oplus.systemui.plugins.r8.Qa r8 = r7.$upstream
            com.oplus.systemui.plugins.r8.Kg r1 = r7.$shared
            r7.label = r4
            java.lang.Object r7 = r8.l(r1, r7)
            if (r7 != r0) goto L87
            goto L86
        L3b:
            kotlinx.coroutines.flow.n r1 = com.oplus.systemui.plugins.r8.Sl.b
            r4 = 0
            if (r8 != r1) goto L63
            com.oplus.systemui.plugins.r8.Kg r8 = r7.$shared
            com.oplus.systemui.plugins.r8.A r8 = (com.oplus.systemui.plugins.r8.A) r8
            com.oplus.systemui.plugins.r8.Rm r8 = r8.f()
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1 r1 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1
            r1.<init>(r5, r4)
            r7.label = r5
            java.lang.Object r8 = kotlinx.coroutines.flow.c.e(r8, r1, r7)
            if (r8 != r0) goto L56
            goto L86
        L56:
            com.oplus.systemui.plugins.r8.Qa r8 = r7.$upstream
            com.oplus.systemui.plugins.r8.Kg r1 = r7.$shared
            r7.label = r3
            java.lang.Object r7 = r8.l(r1, r7)
            if (r7 != r0) goto L87
            goto L86
        L63:
            com.oplus.systemui.plugins.r8.Kg r1 = r7.$shared
            com.oplus.systemui.plugins.r8.A r1 = (com.oplus.systemui.plugins.r8.A) r1
            com.oplus.systemui.plugins.r8.Rm r1 = r1.f()
            com.oplus.systemui.plugins.r8.Qa r8 = r8.c(r1)
            com.oplus.systemui.plugins.r8.Qa r8 = kotlinx.coroutines.flow.c.c(r8)
            kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2 r1 = new kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2
            com.oplus.systemui.plugins.r8.Qa r3 = r7.$upstream
            com.oplus.systemui.plugins.r8.Kg r5 = r7.$shared
            java.lang.Object r6 = r7.$initialValue
            r1.<init>(r3, r5, r6, r4)
            r7.label = r2
            java.lang.Object r7 = kotlinx.coroutines.flow.c.a(r8, r1, r7)
            if (r7 != r0) goto L87
        L86:
            return r0
        L87:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
