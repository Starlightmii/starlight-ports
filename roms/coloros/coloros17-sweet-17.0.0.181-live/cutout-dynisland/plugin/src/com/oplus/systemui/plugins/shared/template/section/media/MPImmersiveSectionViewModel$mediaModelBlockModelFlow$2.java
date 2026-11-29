package com.oplus.systemui.plugins.shared.template.section.media;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPImmersiveSectionViewModel$mediaModelBlockModelFlow$2", f = "MPImmersiveSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPImmersiveSectionViewModel$mediaModelBlockModelFlow$2 extends SuspendLambda implements Function3<C0896h, C0896h, Continuation<? super C0896h>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(C0896h c0896h, C0896h c0896h2, Continuation<? super C0896h> continuation) {
        MPImmersiveSectionViewModel$mediaModelBlockModelFlow$2 mPImmersiveSectionViewModel$mediaModelBlockModelFlow$2 = new MPImmersiveSectionViewModel$mediaModelBlockModelFlow$2(3, continuation);
        mPImmersiveSectionViewModel$mediaModelBlockModelFlow$2.L$0 = c0896h;
        mPImmersiveSectionViewModel$mediaModelBlockModelFlow$2.L$1 = c0896h2;
        return mPImmersiveSectionViewModel$mediaModelBlockModelFlow$2.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        C0896h c0896h = (C0896h) this.L$0;
        C0896h c0896h2 = (C0896h) this.L$1;
        boolean z = true;
        boolean z2 = c0896h == null || !Intrinsics.areEqual(c0896h2.a, c0896h.a);
        if (c0896h != null && c0896h2.b == c0896h.b) {
            z = false;
        }
        boolean z3 = c0896h2.c;
        if (!z3 || z2 || z) {
            return c0896h2;
        }
        List pkgList = c0896h2.a;
        Intrinsics.checkNotNullParameter(pkgList, "pkgList");
        return new C0896h(pkgList, c0896h2.b, z3, null);
    }
}
