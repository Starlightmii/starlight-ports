package com.oplus.systemui.plugins.shared.template.section.media;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPMultiCardSectionViewModel$isUserInputEnable$1", f = "MPMultiCardSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPMultiCardSectionViewModel$isUserInputEnable$1 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        MPMultiCardSectionViewModel$isUserInputEnable$1 mPMultiCardSectionViewModel$isUserInputEnable$1 = new MPMultiCardSectionViewModel$isUserInputEnable$1(3, continuation);
        mPMultiCardSectionViewModel$isUserInputEnable$1.Z$0 = zBooleanValue;
        mPMultiCardSectionViewModel$isUserInputEnable$1.Z$1 = zBooleanValue2;
        return mPMultiCardSectionViewModel$isUserInputEnable$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        return Boxing.boxBoolean(!this.Z$0 && this.Z$1);
    }
}
