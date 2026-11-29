package com.oplus.systemui.plugins.shared.template.section.media;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPSectionViewModel$picList$1", f = "MPSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPSectionViewModel$picList$1 extends SuspendLambda implements Function3<com.oplus.systemui.plugins.shared.data.media.model.t, com.oplus.systemui.plugins.shared.data.model.h, Continuation<? super List<? extends com.oplus.systemui.plugins.shared.data.media.model.o>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(com.oplus.systemui.plugins.shared.data.media.model.t tVar, com.oplus.systemui.plugins.shared.data.model.h hVar, Continuation<? super List<? extends com.oplus.systemui.plugins.shared.data.media.model.o>> continuation) {
        MPSectionViewModel$picList$1 mPSectionViewModel$picList$1 = new MPSectionViewModel$picList$1(3, continuation);
        mPSectionViewModel$picList$1.L$0 = tVar;
        mPSectionViewModel$picList$1.L$1 = hVar;
        return mPSectionViewModel$picList$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        com.oplus.systemui.plugins.shared.data.media.model.t tVar = (com.oplus.systemui.plugins.shared.data.media.model.t) this.L$0;
        if (((com.oplus.systemui.plugins.shared.data.model.h) this.L$1).x || tVar == null) {
            return null;
        }
        return tVar.o;
    }
}
