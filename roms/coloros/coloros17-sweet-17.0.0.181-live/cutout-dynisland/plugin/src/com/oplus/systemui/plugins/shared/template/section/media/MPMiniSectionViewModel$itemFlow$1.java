package com.oplus.systemui.plugins.shared.template.section.media;

import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPMiniSectionViewModel$itemFlow$1", f = "MPMiniSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPMiniSectionViewModel$itemFlow$1 extends SuspendLambda implements Function3<com.oplus.systemui.plugins.shared.data.media.model.m, com.oplus.systemui.plugins.shared.data.model.h, Continuation<? super com.oplus.systemui.plugins.shared.data.media.model.x>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(com.oplus.systemui.plugins.shared.data.media.model.m mVar, com.oplus.systemui.plugins.shared.data.model.h hVar, Continuation<? super com.oplus.systemui.plugins.shared.data.media.model.x> continuation) {
        MPMiniSectionViewModel$itemFlow$1 mPMiniSectionViewModel$itemFlow$1 = new MPMiniSectionViewModel$itemFlow$1(3, continuation);
        mPMiniSectionViewModel$itemFlow$1.L$0 = mVar;
        mPMiniSectionViewModel$itemFlow$1.L$1 = hVar;
        return mPMiniSectionViewModel$itemFlow$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        com.oplus.systemui.plugins.shared.data.media.model.m mVar = (com.oplus.systemui.plugins.shared.data.media.model.m) this.L$0;
        com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) this.L$1;
        if (hVar.f || mVar == null || (arrayList = mVar.a) == null) {
            return null;
        }
        return (com.oplus.systemui.plugins.shared.data.media.model.x) L6.d0(arrayList, hVar.u);
    }
}
