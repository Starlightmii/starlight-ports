package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPSectionViewModel$canUpdateLyric$1", f = "MPSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPSectionViewModel$canUpdateLyric$1 extends SuspendLambda implements Function4<com.oplus.systemui.plugins.shared.data.model.h, Boolean, Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(com.oplus.systemui.plugins.shared.data.model.h hVar, Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        MPSectionViewModel$canUpdateLyric$1 mPSectionViewModel$canUpdateLyric$1 = new MPSectionViewModel$canUpdateLyric$1(4, continuation);
        mPSectionViewModel$canUpdateLyric$1.L$0 = hVar;
        mPSectionViewModel$canUpdateLyric$1.Z$0 = zBooleanValue;
        mPSectionViewModel$canUpdateLyric$1.Z$1 = zBooleanValue2;
        return mPSectionViewModel$canUpdateLyric$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        com.oplus.systemui.plugins.shared.data.model.h hVar = (com.oplus.systemui.plugins.shared.data.model.h) this.L$0;
        boolean z2 = this.Z$0;
        boolean z3 = this.Z$1;
        if (!z2 || z3) {
            z = false;
        } else {
            z = hVar.x ? hVar.v : true;
        }
        return Boxing.boxBoolean(z);
    }
}
