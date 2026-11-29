package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPSectionViewModel$blockModelFlow$1", f = "MPSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPSectionViewModel$blockModelFlow$1 extends SuspendLambda implements Function4<Boolean, com.oplus.systemui.plugins.shared.data.media.model.k, com.oplus.systemui.plugins.shared.data.model.h, Continuation<? super com.oplus.systemui.plugins.shared.data.media.model.k>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Boolean bool, com.oplus.systemui.plugins.shared.data.media.model.k kVar, com.oplus.systemui.plugins.shared.data.model.h hVar, Continuation<? super com.oplus.systemui.plugins.shared.data.media.model.k> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        MPSectionViewModel$blockModelFlow$1 mPSectionViewModel$blockModelFlow$1 = new MPSectionViewModel$blockModelFlow$1(4, continuation);
        mPSectionViewModel$blockModelFlow$1.Z$0 = zBooleanValue;
        mPSectionViewModel$blockModelFlow$1.L$0 = kVar;
        mPSectionViewModel$blockModelFlow$1.L$1 = hVar;
        return mPSectionViewModel$blockModelFlow$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        boolean z = this.Z$0;
        com.oplus.systemui.plugins.shared.data.media.model.k kVar = (com.oplus.systemui.plugins.shared.data.media.model.k) this.L$0;
        com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) this.L$1;
        if (z || hVar.f) {
            return null;
        }
        return kVar;
    }
}
