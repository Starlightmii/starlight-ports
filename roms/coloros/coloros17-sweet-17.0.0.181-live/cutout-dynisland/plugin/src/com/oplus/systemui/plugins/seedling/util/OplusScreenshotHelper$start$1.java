package com.oplus.systemui.plugins.seedling.util;

import android.content.Context;
import com.oplus.systemui.plugins.r8.InterfaceC0172f8;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.o;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import pantanal.annotaions.EntranceTypeKt;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.seedling.util.OplusScreenshotHelper$start$1", f = "OplusScreenshotHelper.kt", i = {4, 4}, l = {102, 105, 105, EntranceTypeKt.ENTRANCE_HOST_ID_CALENDAR, 116, 121}, m = "invokeSuspend", n = {"bitmap", "shouldRecycle"}, s = {"L$0", "I$0"})
final class OplusScreenshotHelper$start$1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
    final /* synthetic */ i $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ long $delayInMilli;
    final /* synthetic */ String $from;
    final /* synthetic */ boolean $oneHandedMode;
    final /* synthetic */ boolean $shouldExclude;
    int I$0;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.util.OplusScreenshotHelper$start$1$1, reason: invalid class name */
    @DebugMetadata(c = "com.oplus.systemui.plugins.seedling.util.OplusScreenshotHelper$start$1$1", f = "OplusScreenshotHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC0172f8, Continuation<? super Unit>, Object> {
        final /* synthetic */ i $callback;
        final /* synthetic */ float $lightness;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i iVar, float f, Continuation continuation) {
            super(2, continuation);
            this.$callback = iVar;
            this.$lightness = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$callback, this.$lightness, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.b.b(obj);
            i iVar = this.$callback;
            float f = this.$lightness;
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.l lVar = (com.oplus.systemui.plugins.seedling.card.ui.viewmodel.l) iVar;
            lVar.getClass();
            boolean z = ((double) f) < 0.13d;
            o oVar = lVar.a;
            oVar.m = z;
            com.oplus.systemui.plugins.common.util.o.t("CapsuleCard", "CardRootViewModel", "ScreenshotsCallback onCaptureLightness: " + f + ", " + z);
            oVar.c.o(oVar.m);
            oVar.d.m(oVar.m);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusScreenshotHelper$start$1(long j, Context context, String str, boolean z, boolean z2, i iVar, Continuation continuation) {
        super(2, continuation);
        this.$delayInMilli = j;
        this.$context = context;
        this.$from = str;
        this.$shouldExclude = z;
        this.$oneHandedMode = z2;
        this.$callback = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusScreenshotHelper$start$1(this.$delayInMilli, this.$context, this.$from, this.$shouldExclude, this.$oneHandedMode, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC0172f8 interfaceC0172f8, Continuation<? super Unit> continuation) {
        return ((OplusScreenshotHelper$start$1) create(interfaceC0172f8, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079 A[PHI: r0
      0x0079: PHI (r0v7 java.lang.Object) = (r0v6 java.lang.Object), (r0v11 java.lang.Object) binds: [B:18:0x0075, B:10:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091 A[PHI: r0
      0x0091: PHI (r0v12 java.lang.Object) = (r0v10 java.lang.Object), (r0v17 java.lang.Object) binds: [B:23:0x008d, B:9:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6 A[DONT_INVERT, PHI: r0
      0x00a6: PHI (r0v18 kotlin.Pair) = (r0v8 kotlin.Pair), (r0v13 kotlin.Pair), (r0v26 kotlin.Pair) binds: [B:21:0x007b, B:26:0x0093, B:30:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c  */
    /* JADX WARN: Code duplicated, block: B:54:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0139  */
    /* JADX WARN: Code duplicated, block: B:57:0x013d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0146  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        if (r0 == r6) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0116, code lost:
    
        if (r2 == r6) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0182, code lost:
    
        if (kotlinx.coroutines.a.f(r0, r1, r16) == r6) goto L64;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.seedling.util.OplusScreenshotHelper$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
