package com.oplus.systemui.plugins.shared.template.page.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.page.viewmodel.CapsulePageViewModel$blockPageInteractor$1", f = "CapsulePageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CapsulePageViewModel$blockPageInteractor$1 extends SuspendLambda implements Function3<Boolean, com.oplus.systemui.plugins.shared.data.model.b, Continuation<? super com.oplus.systemui.plugins.shared.data.model.b>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Boolean bool, com.oplus.systemui.plugins.shared.data.model.b bVar, Continuation<? super com.oplus.systemui.plugins.shared.data.model.b> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        CapsulePageViewModel$blockPageInteractor$1 capsulePageViewModel$blockPageInteractor$1 = new CapsulePageViewModel$blockPageInteractor$1(3, continuation);
        capsulePageViewModel$blockPageInteractor$1.Z$0 = zBooleanValue;
        capsulePageViewModel$blockPageInteractor$1.L$0 = bVar;
        return capsulePageViewModel$blockPageInteractor$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        boolean z = this.Z$0;
        com.oplus.systemui.plugins.shared.data.model.b bVar = (com.oplus.systemui.plugins.shared.data.model.b) this.L$0;
        if (z) {
            return null;
        }
        return bVar;
    }
}
